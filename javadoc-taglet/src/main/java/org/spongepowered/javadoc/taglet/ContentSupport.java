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
import javax.lang.model.element.TypeElement;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.ElementFilter;

/**
 * What both content taglets know about the documented types: which Content* type extends which core type, the data
 * the build has about each supported Minecraft version, and the links between them.
 *
 * <p>System properties on the javadoc JVM (set by Gradle): {@code sponge.content.versions} (comma-separated),
 * {@code sponge.content.current}, {@code sponge.content.javadocUrl} ({@code {mc}} placeholder),
 * {@code sponge.content.coordinate} and {@code sponge.content.manifests}, a directory with one
 * {@code <version>.txt} per version listing that version's content types ({@code a.b.Type}) and key fields
 * ({@code ContentKeys#NAME}, {@code MinecraftKeys#NAME}). Without manifests every version is assumed to have
 * everything.</p>
 */
final class ContentSupport {

    static final String CONTENT_PACKAGE = "org.spongepowered.api.content.";
    private static final String[] KEY_HOLDERS = {CONTENT_PACKAGE + "data.ContentKeys", CONTENT_PACKAGE + "data.MinecraftKeys"};

    private static ContentSupport instance;
    private static DocletEnvironment instanceEnv;

    final DocletEnvironment env;
    final String current = System.getProperty("sponge.content.current", "");
    final String coordinate = System.getProperty("sponge.content.coordinate", "");
    final String javadocUrl = System.getProperty("sponge.content.javadocUrl", "");
    final List<String> otherVersions = List.of(System.getProperty("sponge.content.versions", "").split(",")).stream()
        .map(String::trim).filter(v -> !v.isEmpty() && !v.equals(this.current)).toList();
    private final String manifestDir = System.getProperty("sponge.content.manifests", "");
    private final Map<String, Set<String>> manifests = new HashMap<>();
    /** Core type's qualified name to the documented Content* type that directly extends it. */
    private final Map<String, TypeElement> companions = new HashMap<>();

    static synchronized ContentSupport of(final DocletEnvironment env) {
        if (instanceEnv != env) {
            instance = new ContentSupport(env);
            instanceEnv = env;
        }
        return instance;
    }

    private ContentSupport(final DocletEnvironment env) {
        this.env = env;
        for (final TypeElement type : ElementFilter.typesIn(env.getIncludedElements())) {
            if (!type.getSimpleName().toString().startsWith("Content")) {
                continue;
            }
            for (final TypeMirror parent : type.getInterfaces()) {
                final Element core = ((DeclaredType) parent).asElement();
                if (!core.getSimpleName().toString().startsWith("Content")) {
                    this.companions.putIfAbsent(((TypeElement) core).getQualifiedName().toString(), type);
                }
            }
        }
    }

    TypeElement companionOf(final TypeElement core) {
        return this.companions.get(core.getQualifiedName().toString());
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

    /** {@code @contentKey member() KEY} tags in the type's own doc comment whose key is documented, in order. */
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
                if (parts.length >= 2 && this.keyHolder(parts[1]) != null) { // none in a core-only run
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

    /** The "Other Minecraft versions" list for a companion: a link where that version has the type, a note where not. */
    String versionList(final TypeElement companion) {
        if (this.javadocUrl.isEmpty() || this.otherVersions.isEmpty()) {
            return "";
        }
        final String name = companion.getQualifiedName().toString();
        final StringBuilder out = new StringBuilder("<details><summary>Other Minecraft versions</summary><ul>");
        for (final String version : this.otherVersions) {
            if (this.versionHasType(version, name)) {
                out.append("<li><a href=\"").append(this.javadocUrl.replace("{mc}", version)).append(this.page(companion))
                    .append("\">Minecraft ").append(version).append("</a></li>");
            } else {
                out.append("<li>Minecraft ").append(version).append(": no <code>").append(companion.getSimpleName())
                    .append("</code></li>");
            }
        }
        return out.append("</ul></details>").toString();
    }

    /** One list item per moved member, each linking its key; a key some supported version lacks is marked. */
    String keyItems(final TypeElement from, final Map<String, String> moved) {
        final String root = this.toRoot(from);
        final StringBuilder out = new StringBuilder();
        moved.forEach((member, key) -> {
            final TypeElement holder = this.keyHolder(key);
            out.append("<li><code>").append(member).append("</code> is <code>");
            if (holder != null) {
                out.append("<a href=\"").append(root).append(this.page(holder)).append('#').append(key).append("\">")
                    .append(holder.getSimpleName()).append('.').append(key).append("</a>");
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
}
