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
 * content key {@code KEY}, in {@code ContentKeys} or the version's {@code MinecraftKeys}. Renders a "Moved to content
 * keys" section linking each key, and marking a key a supported version lacks. In a run without the content sources
 * it renders nothing. Subtypes see these keys through {@link ContentTypeTaglet}.
 */
public final class ContentKeyTaglet implements Taglet {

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
        final ContentSupport support = ContentSupport.of(this.env);
        final Map<String, String> moved = new LinkedHashMap<>();
        for (final DocTree tag : tags) {
            final String[] parts = ((UnknownBlockTagTree) tag).getContent().stream().map(Object::toString)
                .collect(Collectors.joining()).trim().split(" +");
            if (parts.length >= 2 && support.keyHolder(parts[1]) != null) {
                moved.put(parts[0], parts[1]);
            }
        }
        if (moved.isEmpty()) {
            return "";
        }
        return "<dt>Moved to content keys:</dt><dd><ul>" + support.keyItems((TypeElement) element, moved) + "</ul>"
            + "Read them with <code>get(key)</code> or <code>require(key)</code> on the holder.</dd>";
    }
}
