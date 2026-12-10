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

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.lang.model.element.Element;
import javax.lang.model.element.TypeElement;

/**
 * {@code @contentInherited} (no argument) on a core type without a companion of its own renders what its supertypes'
 * {@code @contentType} and {@code @contentKey} tags contribute: "Inherited from content". Everything comes from the
 * supertypes' tags, so it works in core's own javadoc too, where it prints plain names.
 */
public final class ContentInheritedTaglet implements Taglet {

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
        return "contentInherited";
    }

    @Override
    public String toString(final List<? extends DocTree> tags, final Element element) {
        final ContentSupport support = ContentSupport.of(this.env);
        final TypeElement type = (TypeElement) element;
        final StringBuilder out = new StringBuilder();
        final Set<String> seen = new HashSet<>();
        for (final TypeElement sup : support.coreSupertypes(type)) {
            final String name = support.declaredCompanion(sup);
            if (name != null && seen.add(name)) {
                out.append(support.companionBlock(type, sup));
            }
            final Map<String, String> moved = support.keyTags(sup);
            if (!moved.isEmpty()) {
                out.append("<p>Moved to content keys, from <code>").append(sup.getSimpleName()).append("</code>:<ul>")
                    .append(support.keyItems(type, moved)).append("</ul></p>");
            }
        }
        if (out.length() == 0) {
            return "";
        }
        final String where = support.current.isEmpty() ? " (separate artifact)" : " (Minecraft " + support.current + ")";
        return "<dt>Inherited from content" + where + ":</dt><dd>" + out + "</dd>";
    }
}
