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

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.lang.model.element.Element;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeElement;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.ElementFilter;

/**
 * {@code @contentType} on a core type renders what content adds to it. If a content companion extends the type
 * directly (found among the documented types, so the tag takes no argument), an "Available in content" section: the
 * companion, its members and how to reach it. If not, but a supertype has a companion or moved accessors to keys, an
 * "Inherited from content" section with those. Both end with the same page in the other supported Minecraft
 * versions' javadoc, only where that version has the type. In a run without the content sources nothing is found and
 * the tag renders nothing. See {@link ContentSupport} for the configuration.
 */
public final class ContentTypeTaglet implements Taglet {

    private DocletEnvironment env;

    @Override
    public void init(final DocletEnvironment env, final Doclet doclet) {
        this.env = env;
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
        final ContentSupport support = ContentSupport.of(this.env);
        final TypeElement type = (TypeElement) element;
        final TypeElement own = support.companionOf(type);
        if (own != null) {
            return "<dt>Available in content" + (support.current.isEmpty() ? "" : " (Minecraft " + support.current + ")")
                + ":</dt><dd>" + this.companion(support, type, own, null) + "</dd>";
        }
        final StringBuilder out = new StringBuilder();
        final Map<String, Map<String, String>> keys = new LinkedHashMap<>();
        for (final TypeElement sup : support.coreSupertypes(type)) {
            final TypeElement companion = support.companionOf(sup);
            if (companion != null && !out.toString().contains(">" + companion.getSimpleName() + "</a>")) {
                out.append(this.companion(support, type, companion, sup));
            }
            final Map<String, String> moved = support.keyTags(sup);
            if (!moved.isEmpty()) {
                keys.put(sup.getSimpleName().toString(), moved);
            }
        }
        keys.forEach((from, moved) -> out.append("<p>Moved to content keys, from <code>").append(from).append("</code>:<ul>")
            .append(support.keyItems(type, moved)).append("</ul></p>"));
        if (out.length() == 0) {
            return "";
        }
        return "<dt>Inherited from content" + (support.current.isEmpty() ? "" : " (Minecraft " + support.current + ")")
            + ":</dt><dd>" + out + "</dd>";
    }

    /** A companion's link, members, how to reach it (from {@code type}) and the other versions' pages. */
    private String companion(final ContentSupport support, final TypeElement type, final TypeElement companion,
            final TypeElement via) {
        final String toRoot = support.toRoot(type);
        final String page = toRoot + support.page(companion);
        final StringBuilder out = new StringBuilder("<code><a href=\"").append(page).append("\">")
            .append(companion.getSimpleName()).append("</a></code>");
        if (via != null) {
            out.append(" (through <code>").append(via.getSimpleName()).append("</code>)");
        }
        final List<ExecutableElement> methods = ElementFilter.methodsIn(companion.getEnclosedElements()).stream()
            .filter(m -> !m.getModifiers().contains(Modifier.PRIVATE)).toList();
        if (methods.isEmpty()) {
            // a companion that only takes over supertypes the core type no longer has
            out.append(", which adds ").append(companion.getInterfaces().stream()
                .filter(t -> !((TypeElement) ((DeclaredType) t).asElement()).getQualifiedName().equals(
                    via != null ? via.getQualifiedName() : type.getQualifiedName()))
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
        final String simple = type.getSimpleName().toString();
        final String variable = Character.toLowerCase(simple.charAt(0)) + simple.substring(1);
        final int typeParameters = companion.getTypeParameters().size();
        final String view = companion.getSimpleName()
            + (typeParameters == 0 ? "" : "<" + "?, ".repeat(typeParameters).replaceAll(", $", "") + ">");
        out.append("<p>Reach it with <code>").append(view).append(" content = ").append(variable).append(".content();</code>");
        if (!support.coordinate.isEmpty()) {
            out.append(" requires <code>").append(support.coordinate).append("</code>");
        }
        out.append(". Asking for a view the implementation doesn't provide throws <code>ClassCastException</code>.</p>");
        return out.append(support.versionList(companion)).toString();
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
