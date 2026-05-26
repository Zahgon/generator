/*
 *    Copyright 2006-2026 the original author or authors.
 *
 *    Licensed under the Apache License, Version 2.0 (the "License");
 *    you may not use this file except in compliance with the License.
 *    You may obtain a copy of the License at
 *
 *       https://www.apache.org/licenses/LICENSE-2.0
 *
 *    Unless required by applicable law or agreed to in writing, software
 *    distributed under the License is distributed on an "AS IS" BASIS,
 *    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *    See the License for the specific language governing permissions and
 *    limitations under the License.
 */
package org.mybatis.generator.api;

import java.util.Objects;
import org.jspecify.annotations.Nullable;

public class Indenter {

    // Kotlin indents are always four spaces per level (from the published Kotlin code conventions)
    //$NON-NLS-1$
    private static final String kotlinIndent = "    ";

    private final String javaIndent;

    private final String xmlIndent;

    private final IndentType javaIndentType;

    private final Integer javaIndentAmount;

    private final IndentType xmlIndentType;

    private final Integer xmlIndentAmount;

    private Indenter(Builder builder) {
        javaIndentType = Objects.requireNonNullElse(builder.javaIndentType, IndentType.SPACES);
        javaIndentAmount = Objects.requireNonNullElseGet(builder.javaIndentAmount, () -> switch(javaIndentType) {
            case SPACES ->
                4;
            case TABS ->
                1;
        });
        xmlIndentType = Objects.requireNonNullElse(builder.xmlIndentType, IndentType.SPACES);
        xmlIndentAmount = Objects.requireNonNullElseGet(builder.xmlIndentAmount, () -> switch(xmlIndentType) {
            case SPACES ->
                2;
            case TABS ->
                1;
        });
        javaIndent = calculateIndent(javaIndentType, javaIndentAmount);
        xmlIndent = calculateIndent(xmlIndentType, xmlIndentAmount);
    }

    private String calculateIndent(IndentType indentType, Integer amount) {
        return switch(indentType) {
            //$NON-NLS-1$
            case SPACES ->
                " ".repeat(amount);
            //$NON-NLS-1$
            case TABS ->
                "\t".repeat(amount);
        };
    }

    public IndentType javaIndentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer javaIndentAmount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String javaIndent(int indentLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String kotlinIndent(int indentLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String xmlIndent(int indentLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Indenter defaultIndenter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        @Nullable
        private IndentType javaIndentType;

        @Nullable
        private Integer javaIndentAmount;

        @Nullable
        private IndentType xmlIndentType;

        @Nullable
        private Integer xmlIndentAmount;

        public Builder withJavaIndentType(@Nullable IndentType javaIndentType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withJavaIndentAmount(@Nullable Integer javaIndentAmount) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withXmlIndentType(@Nullable IndentType xmlIndentType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withXmlIndentAmount(@Nullable Integer xmlIndentAmount) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Indenter build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
