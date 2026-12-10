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

import com.sun.source.doctree.DocTree;
import jdk.javadoc.doclet.Doclet;
import jdk.javadoc.doclet.DocletEnvironment;
import jdk.javadoc.doclet.Taglet;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.lang.model.element.Element;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.PackageElement;
import javax.lang.model.element.TypeElement;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.ElementFilter;

/**
 * {@code @contentType} on a core type renders an "Available in content" section: a link to the content companion
 * that extends the type (found among the documented types, so the tag takes no argument), its members, and the same
 * type in the javadoc of every other supported Minecraft version.
 *
 * <p>Configured with system properties on the javadoc JVM (Gradle {@code jFlags}):
 * {@code sponge.content.versions} (comma-separated, e.g. {@code 26.1,26.4}), {@code sponge.content.current} (the
 * version this run documents), {@code sponge.content.javadocUrl} (a URL with a {@code {mc}} placeholder)
 * and {@code sponge.content.coordinate} (the Maven coordinate of the content artifact). In a run
 * without the content sources (core alone) no companion is found and the tag renders nothing.</p>
 */
public final class ContentTypeTaglet implements Taglet {

    private final Map<String, TypeElement> companions = new HashMap<>();
    private DocletEnvironment env;

    @Override
    public void init(final DocletEnvironment env, final Doclet doclet) {
        this.env = env;
        // a content companion is a type named Content* that directly extends the core type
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

    @Override
    public Set<Location> getAllowedLocations() {
        return Set.of(Location.TYPE);
    }

    @Override
    public boolean isInlineTag() {
        return false;
    }

    @Override
    public String getName() {
        return "contentType";
    }

    @Override
    public String toString(final List<? extends DocTree> tags, final Element element) {
        final TypeElement companion = this.companions.get(((TypeElement) element).getQualifiedName().toString());
        if (companion == null) {
            return "";
        }
        final String toRoot = "../".repeat(this.packageOf(element).getQualifiedName().toString().split("\\.").length);
        final String page = this.packageOf(companion).getQualifiedName().toString().replace('.', '/') + "/"
            + companion.getSimpleName() + ".html";
        final String current = System.getProperty("sponge.content.current", "");
        final String simple = element.getSimpleName().toString();
        final String variable = Character.toLowerCase(simple.charAt(0)) + simple.substring(1);
        final int typeParameters = companion.getTypeParameters().size();
        final String view = companion.getSimpleName() + (typeParameters == 0 ? ""
            : "<" + "?, ".repeat(typeParameters).replaceAll(", $", "") + ">");
        final StringBuilder out = new StringBuilder("<dt>Available in content");
        if (!current.isEmpty()) {
            out.append(" (Minecraft ").append(current).append(')');
        }
        out.append(":</dt><dd><code><a href=\"").append(toRoot).append(page).append("\">")
            .append(companion.getSimpleName()).append("</a></code>");
        final List<ExecutableElement> methods = ElementFilter.methodsIn(companion.getEnclosedElements()).stream()
            .filter(m -> !m.getModifiers().contains(Modifier.PRIVATE))
            .toList();
        if (methods.isEmpty()) {
            // a companion that only takes over supertypes the core type no longer has
            out.append(", which adds ").append(companion.getInterfaces().stream()
                .filter(t -> !((DeclaredType) t).asElement().equals(element))
                .map(t -> "<code>" + ((DeclaredType) t).asElement().getSimpleName() + "</code>")
                .collect(Collectors.joining(", ")));
        } else {
            out.append(":<ul>");
            for (final ExecutableElement method : methods) {
                out.append("<li><code><a href=\"").append(toRoot).append(page).append('#').append(this.anchor(method))
                    .append("\">").append(method.getSimpleName()).append('(')
                    .append(method.getParameters().stream().map(p -> this.simple(p.asType())).collect(Collectors.joining(", ")))
                    .append(")</a></code></li>");
            }
            out.append("</ul>");
        }
        out.append("<p>Reach it with <code>").append(view).append(" content = ").append(variable)
            .append(".content();</code>");
        final String coordinate = System.getProperty("sponge.content.coordinate", "");
        if (!coordinate.isEmpty()) {
            out.append(" requires <code>").append(coordinate).append("</code>");
        }
        out.append(". Asking for a view the implementation doesn't provide throws <code>ClassCastException</code>.</p>");
        // the other versions' javadoc, as plain links: javadoc pages allow no inline script for a <select>
        final String url = System.getProperty("sponge.content.javadocUrl", "");
        final List<String> others = List.of(System.getProperty("sponge.content.versions", "").split(",")).stream()
            .map(String::trim).filter(v -> !v.isEmpty() && !v.equals(current)).toList();
        if (!url.isEmpty() && !others.isEmpty()) {
            out.append("<details><summary>Other Minecraft versions</summary><ul>");
            for (final String version : others) {
                out.append("<li><a href=\"").append(url.replace("{mc}", version)).append(page).append("\">Minecraft ")
                    .append(version).append("</a></li>");
            }
            out.append("</ul></details>");
        }
        return out.append("</dd>").toString();
    }

    private PackageElement packageOf(final Element element) {
        return this.env.getElementUtils().getPackageOf(element);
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
