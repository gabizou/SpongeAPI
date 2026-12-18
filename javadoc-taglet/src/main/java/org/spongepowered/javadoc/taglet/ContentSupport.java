/*
 * This file is part of SpongeAPI, licensed under the MIT License (MIT).
 *
 * Copyright (c) SpongePowered <https://www.spongepowered.org>
 * Copyright (c) contributors
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 */
package org.spongepowered.javadoc.taglet;

import com.sun.source.doctree.DocCommentTree;
import com.sun.source.doctree.DocTree;
import com.sun.source.doctree.UnknownBlockTagTree;
import jdk.javadoc.doclet.DocletEnvironment;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeElement;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.ElementFilter;

/**
 * What the content taglets share. A core type names its content companion in its own javadoc,
 * {@code @contentType ContentEntity}; the companion lives in the content package that mirrors the core package
 * ({@code org.spongepowered.api.entity} to {@code org.spongepowered.api.content.entity}).
 *
 * <p>With the content sources in the run, the name is resolved among the documented types and must resolve, be
 * unique and extend the tagged type directly: otherwise rendering throws, which fails the javadoc run. Without them
 * (core's own javadoc) the name is printed as plain text, with links into the published javadoc of each version.</p>
 *
 * <p>System properties on the javadoc JVM (set by Gradle): {@code sponge.content.versions} (comma-separated, sorted),
 * {@code sponge.content.current} (empty in core's run), {@code sponge.content.javadocUrl} ({@code {mc}} placeholder),
 * {@code sponge.content.coordinate} and {@code sponge.content.manifests}, a directory with one {@code <version>.txt}
 * per version listing its content types ({@code a.b.Type}) and key fields ({@code ContentKeys#NAME}). Without
 * manifests every version is assumed to have everything.</p>
 */
final class ContentSupport {

    static final String API_PACKAGE = "org.spongepowered.api";
    static final String CONTENT_PACKAGE = API_PACKAGE + ".content.";
    private static final String[] KEY_HOLDERS = {CONTENT_PACKAGE + "data.ContentKeys", CONTENT_PACKAGE + "data.MinecraftKeys"};

    private static ContentSupport instance;
    private static DocletEnvironment instanceEnv;

    final DocletEnvironment env;
    final String current = System.getProperty("sponge.content.current", "");
    final String coordinate = System.getProperty("sponge.content.coordinate", "");
    final String javadocUrl = System.getProperty("sponge.content.javadocUrl", "");
    final List<String> versions = split(System.getProperty("sponge.content.versions", ""));
    /** The versions to cross-link: the others in a version's run, all of them in core's. */
    final List<String> otherVersions = this.versions.stream().filter(v -> !v.equals(this.current)).toList();
    private final String manifestDir = System.getProperty("sponge.content.manifests", "");
    /** {@code local} links built javadoc on disk (relative paths); anything else links the published javadoc. */
    private final String linkMode = System.getProperty("sponge.content.linkMode", "remote");
    /** Each version's local output directory, with a {@code {mc}} placeholder. */
    private final String localDocs = System.getProperty("sponge.content.localDocs", "");
    /** The versions whose local output the build produces; the others keep their published link. */
    private final List<String> localVersions = split(System.getProperty("sponge.content.localVersions", ""));
    /** This run's output directory, which relative links start from. */
    private final String outputDir = System.getProperty("sponge.content.outputDir", "");
    private final Map<String, Set<String>> manifests = new HashMap<>();
    private final Map<String, TypeElement> resolved = new HashMap<>();
    private Boolean present;

    static synchronized ContentSupport of(final DocletEnvironment env) {
        if (instanceEnv != env) {
            instance = new ContentSupport(env);
            instanceEnv = env;
        }
        return instance;
    }

    private ContentSupport(final DocletEnvironment env) {
        this.env = env;
    }

    private static List<String> split(final String value) {
        return List.of(value.split(",")).stream().map(String::trim).filter(v -> !v.isEmpty()).toList();
    }

    static String escape(final String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    /** Are the content sources part of this run? Core's own javadoc has none. */
    boolean contentPresent() {
        if (this.present == null) {
            this.present = ElementFilter.typesIn(this.env.getIncludedElements()).stream()
                .anyMatch(t -> t.getQualifiedName().toString().startsWith(CONTENT_PACKAGE));
        }
        return this.present;
    }

    /** The companion named by {@code @contentType} in {@code core}'s doc comment, or null if it has no such tag. */
    String declaredCompanion(final TypeElement core) {
        final DocCommentTree comment = this.env.getDocTrees().getDocCommentTree(core);
        if (comment == null) {
            return null;
        }
        for (final DocTree tag : comment.getBlockTags()) {
            if (tag instanceof UnknownBlockTagTree unknown && unknown.getTagName().equals("contentType")) {
                final String text = unknown.getContent().stream().map(Object::toString).collect(Collectors.joining()).trim();
                if (text.isEmpty() || text.contains(" ")) {
                    throw new IllegalStateException("@contentType on " + core.getQualifiedName()
                        + " takes the simple name of its content companion, for example '@contentType ContentEntity', not '" + text + "'");
                }
                return text;
            }
        }
        return null;
    }

    /** The content package that mirrors {@code core}'s package. */
    String contentPackage(final TypeElement core) {
        final String pkg = this.env.getElementUtils().getPackageOf(core).getQualifiedName().toString();
        return pkg.equals(API_PACKAGE) ? CONTENT_PACKAGE.substring(0, CONTENT_PACKAGE.length() - 1)
            : CONTENT_PACKAGE + pkg.substring(API_PACKAGE.length() + 1);
    }

    /** The documented companion {@code core} names. Throws unless it resolves, is unique and extends {@code core} directly. */
    TypeElement resolve(final TypeElement core) {
        final String name = this.declaredCompanion(core);
        if (name == null) {
            return null;
        }
        final TypeElement known = this.resolved.get(core.getQualifiedName().toString());
        if (known != null) {
            return known;
        }
        final String where = "@contentType " + name + " on " + core.getQualifiedName() + ": ";
        final List<TypeElement> found = ElementFilter.typesIn(this.env.getIncludedElements()).stream()
            .filter(t -> t.getQualifiedName().toString().startsWith(CONTENT_PACKAGE) && t.getSimpleName().contentEquals(name)
                && t.getEnclosingElement().getKind() == ElementKind.PACKAGE)
            .toList();
        if (found.isEmpty()) {
            throw new IllegalStateException(where + "no documented content type has that name");
        }
        if (found.size() > 1) {
            throw new IllegalStateException(where + "ambiguous, " + found.stream().map(t -> t.getQualifiedName().toString())
                .collect(Collectors.joining(", ")));
        }
        final TypeElement companion = found.get(0);
        if (companion.getInterfaces().stream().noneMatch(t -> ((DeclaredType) t).asElement().equals(core))) {
            throw new IllegalStateException(where + companion.getQualifiedName() + " does not directly extend " + core.getQualifiedName());
        }
        final String expected = this.contentPackage(core);
        final String actual = this.env.getElementUtils().getPackageOf(companion).getQualifiedName().toString();
        if (!actual.equals(expected)) {
            throw new IllegalStateException(where + companion.getQualifiedName() + " is not in " + expected
                + ", where core's own javadoc links the companion");
        }
        this.resolved.put(core.getQualifiedName().toString(), companion);
        return companion;
    }

    /** The documented interfaces {@code type} extends, nearest first, content types left out. */
    List<TypeElement> coreSupertypes(final TypeElement type) {
        final List<TypeElement> out = new ArrayList<>();
        final Set<String> seen = new HashSet<>();
        final List<TypeElement> queue = new ArrayList<>(List.of(type));
        for (int i = 0; i < queue.size(); i++) {
            for (final TypeMirror parent : queue.get(i).getInterfaces()) {
                final TypeElement sup = (TypeElement) ((DeclaredType) parent).asElement();
                if (seen.add(sup.getQualifiedName().toString()) && !sup.getQualifiedName().toString().startsWith(CONTENT_PACKAGE)) {
                    out.add(sup);
                    queue.add(sup);
                }
            }
        }
        return out;
    }

    /** {@code @contentKey member() KEY} tags in the type's own doc comment, in order. */
    Map<String, String> keyTags(final TypeElement type) {
        final Map<String, String> out = new LinkedHashMap<>();
        final DocCommentTree comment = this.env.getDocTrees().getDocCommentTree(type);
        if (comment == null) {
            return out;
        }
        for (final DocTree tag : comment.getBlockTags()) {
            if (tag instanceof UnknownBlockTagTree unknown && unknown.getTagName().equals("contentKey")) {
                final String[] parts = unknown.getContent().stream().map(Object::toString).collect(Collectors.joining())
                    .trim().split(" +");
                if (parts.length >= 2) {
                    out.put(parts[0], parts[1]);
                }
            }
        }
        return out;
    }

    String toRoot(final Element element) {
        return "../".repeat(this.env.getElementUtils().getPackageOf(element).getQualifiedName().toString().split("[.]").length);
    }

    String page(final TypeElement type) {
        return this.env.getElementUtils().getPackageOf(type).getQualifiedName().toString().replace('.', '/') + "/"
            + type.getSimpleName() + ".html";
    }

    /** The documented key holder that declares {@code key} (ContentKeys, else the version's MinecraftKeys), or null. */
    TypeElement keyHolder(final String key) {
        for (final String name : KEY_HOLDERS) {
            final TypeElement holder = this.env.getElementUtils().getTypeElement(name);
            if (holder != null && this.env.isIncluded(holder)
                && ElementFilter.fieldsIn(holder.getEnclosedElements()).stream().anyMatch(f -> f.getSimpleName().contentEquals(key))) {
                return holder;
            }
        }
        return null;
    }

    boolean versionHasType(final String version, final String qualifiedName) {
        return this.manifestDir.isEmpty() || this.manifest(version).contains(qualifiedName);
    }

    boolean versionHasKey(final String version, final String key) {
        return this.manifestDir.isEmpty() || this.manifest(version).contains("ContentKeys#" + key)
            || this.manifest(version).contains("MinecraftKeys#" + key);
    }

    private Set<String> manifest(final String version) {
        return this.manifests.computeIfAbsent(version, v -> {
            try {
                return new HashSet<>(Files.readAllLines(Path.of(this.manifestDir, v + ".txt")));
            } catch (final IOException e) {
                return Set.of();
            }
        });
    }

    /**
     * Where version {@code version}'s javadoc is, as seen from {@code from}'s page: its locally built output (a relative
     * path, so it works over file://) when {@code sponge.content.linkMode} is {@code local} and the version is one of
     * {@code sponge.content.localVersions}, else its published URL.
     */
    private String published(final Element from, final String version) {
        if (this.linkMode.equals("local") && this.localVersions.contains(version) && !this.outputDir.isEmpty()) {
            final String relative = Path.of(this.outputDir).toAbsolutePath().normalize()
                .relativize(Path.of(this.localDocs.replace("{mc}", version)).toAbsolutePath().normalize())
                .toString().replace('\\', '/');
            return this.toRoot(from) + relative + "/";
        }
        return this.javadocUrl.replace("{mc}", version);
    }

    /** A list of the type's page in other versions' published javadoc; a note where a version lacks it. */
    String versionList(final Element from, final String qualifiedName, final String label) {
        if (this.javadocUrl.isEmpty() || this.otherVersions.isEmpty()) {
            return "";
        }
        final String page = qualifiedName.replace('.', '/') + ".html";
        final String simple = qualifiedName.substring(qualifiedName.lastIndexOf('.') + 1);
        final StringBuilder out = new StringBuilder("<details><summary>").append(label).append("</summary><ul>");
        for (final String version : this.otherVersions) {
            if (this.versionHasType(version, qualifiedName)) {
                out.append("<li><a href=\"").append(this.published(from, version)).append(page).append("\">Minecraft ")
                    .append(version).append("</a></li>");
            } else {
                out.append("<li>Minecraft ").append(version).append(": no <code>").append(simple).append("</code></li>");
            }
        }
        return out.append("</ul></details>").toString();
    }

    /** What {@code owner}'s companion adds to {@code type}'s page: the companion, its members and how to reach it. */
    String companionBlock(final TypeElement type, final TypeElement owner) {
        final String name = this.declaredCompanion(owner);
        final boolean here = this.contentPresent();
        final TypeElement companion = here ? this.resolve(owner) : null;
        final String qualified = here ? companion.getQualifiedName().toString() : this.contentPackage(owner) + "." + name;
        final String page = this.toRoot(type) + qualified.replace('.', '/') + ".html";
        final StringBuilder out = new StringBuilder("<code>");
        out.append(here ? "<a href=\"" + page + "\">" + name + "</a>" : name).append("</code>");
        if (owner != type) {
            out.append(" (through <code>").append(owner.getSimpleName()).append("</code>)");
        }
        if (here) {
            final List<ExecutableElement> methods = ElementFilter.methodsIn(companion.getEnclosedElements()).stream()
                .filter(m -> !m.getModifiers().contains(Modifier.PRIVATE)).toList();
            if (methods.isEmpty()) {
                // a companion that only takes over supertypes the core type no longer has
                out.append(", which adds ").append(companion.getInterfaces().stream()
                    .filter(t -> !((DeclaredType) t).asElement().equals(owner))
                    .map(t -> "<code>" + ((DeclaredType) t).asElement().getSimpleName() + "</code>")
                    .collect(Collectors.joining(", ")));
            } else {
                out.append(":<ul>");
                for (final ExecutableElement method : methods) {
                    out.append("<li><code><a href=\"").append(page).append('#').append(this.anchor(method)).append("\">")
                        .append(method.getSimpleName()).append('(')
                        .append(method.getParameters().stream().map(p -> this.simple(p.asType())).collect(Collectors.joining(", ")))
                        .append(")</a></code></li>");
                }
                out.append("</ul>");
            }
        }
        final String simple = type.getSimpleName().toString();
        final String variable = Character.toLowerCase(simple.charAt(0)) + simple.substring(1);
        final int typeParameters = here ? companion.getTypeParameters().size() : 0;
        final String view = name + (typeParameters == 0 ? "" : "<" + "?, ".repeat(typeParameters).replaceAll(", $", "") + ">");
        out.append("<p>Reach it with <code>").append(escape(view)).append(" content = ").append(variable).append(".content();</code>");
        out.append(" (").append(here ? "requires" : "comes with").append(" <code>").append(escape(this.coordinate)).append("</code>)");
        out.append(". Asking for a view the implementation doesn't provide throws <code>ClassCastException</code>.</p>");
        return out.append(this.versionList(type, qualified, here ? "Other Minecraft versions" : "Published javadoc")).toString();
    }

    /** One list item per moved member, each naming its key as a link; a key some supported version lacks is marked. */
    String keyItems(final TypeElement from, final Map<String, String> moved) {
        final StringBuilder out = new StringBuilder();
        moved.forEach((member, key) -> {
            final TypeElement holder = this.keyHolder(key);
            out.append("<li><code>").append(member).append("</code> is <code>");
            if (holder != null) {
                out.append("<a href=\"").append(this.toRoot(from)).append(this.page(holder)).append('#').append(key).append("\">")
                    .append(holder.getSimpleName()).append('.').append(key).append("</a>");
            } else if (!this.javadocUrl.isEmpty() && !this.versions.isEmpty()) {
                final String latest = this.versions.get(this.versions.size() - 1);
                final boolean version = !this.manifestDir.isEmpty() && this.manifest(latest).contains("MinecraftKeys#" + key)
                    && !this.manifest(latest).contains("ContentKeys#" + key);
                final String name = version ? "MinecraftKeys" : "ContentKeys";
                out.append("<a href=\"").append(this.published(from, latest)).append(CONTENT_PACKAGE.replace('.', '/')).append("data/")
                    .append(name).append(".html#").append(key).append("\">").append(name).append('.').append(key).append("</a>");
            } else {
                out.append(key);
            }
            out.append("</code>");
            final List<String> missing = this.otherVersions.stream().filter(v -> !this.versionHasKey(v, key)).toList();
            if (!missing.isEmpty()) {
                out.append(" (not in Minecraft ").append(String.join(", ", missing)).append(')');
            }
            out.append("</li>");
        });
        return out.toString();
    }

    // the standard doclet's member anchor: name(erased.parameter.Types,...)
    private String anchor(final ExecutableElement method) {
        final List<String> types = method.getParameters().stream()
            .map(p -> this.env.getTypeUtils().erasure(p.asType()).toString())
            .collect(Collectors.toList());
        if (method.isVarArgs() && !types.isEmpty()) {
            final String last = types.remove(types.size() - 1);
            types.add(last.substring(0, last.length() - 2) + "...");
        }
        return method.getSimpleName() + "(" + String.join(",", types) + ")";
    }

    private String simple(final TypeMirror type) {
        final String erased = this.env.getTypeUtils().erasure(type).toString();
        return erased.substring(erased.lastIndexOf('.') + 1);
    }
}
