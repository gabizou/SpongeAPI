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
import com.sun.source.doctree.UnknownBlockTagTree;
import jdk.javadoc.doclet.Doclet;
import jdk.javadoc.doclet.DocletEnvironment;
import jdk.javadoc.doclet.Taglet;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.lang.model.element.Element;
import javax.lang.model.element.TypeElement;

/**
 * {@code @contentKey member() KEY} on a core type says that the member was removed from core and its data is the
 * content key {@code ContentKeys.KEY}. Renders a "Moved to content keys" section linking each key. In a run without
 * the content sources ({@code ContentKeys} not documented) it renders nothing.
 */
public final class ContentKeyTaglet implements Taglet {

    private static final String CONTENT_KEYS = "org.spongepowered.api.content.data.ContentKeys";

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
        return "contentKey";
    }

    @Override
    public String toString(final List<? extends DocTree> tags, final Element element) {
        final TypeElement keys = this.env.getElementUtils().getTypeElement(CONTENT_KEYS);
        if (keys == null || !this.env.isIncluded(keys)) {
            return "";
        }
        final String toRoot = "../".repeat(this.env.getElementUtils().getPackageOf(element).getQualifiedName()
            .toString().split("[.]").length);
        final String page = toRoot + CONTENT_KEYS.replace('.', '/') + ".html";
        final Map<String, String> moved = new LinkedHashMap<>();
        for (final DocTree tag : tags) {
            final String text = ((UnknownBlockTagTree) tag).getContent().stream().map(Object::toString)
                .collect(Collectors.joining()).trim();
            final String[] parts = text.split(" +");
            if (parts.length >= 2) {
                moved.put(parts[0], parts[1]);
            }
        }
        if (moved.isEmpty()) {
            return "";
        }
        final StringBuilder out = new StringBuilder("<dt>Moved to content keys:</dt><dd><ul>");
        moved.forEach((member, key) -> out.append("<li><code>").append(member).append("</code> is <code><a href=\"")
            .append(page).append('#').append(key).append("\">ContentKeys.").append(key).append("</a></code></li>"));
        return out.append("</ul>Read them with <code>get(ContentKeys.KEY)</code> or <code>require(ContentKeys.KEY)</code>"
            + " on the holder.</dd>").toString();
    }
}
