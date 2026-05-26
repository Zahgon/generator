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
package org.mybatis.generator.config;

import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.IndentType;
import org.mybatis.generator.api.Indenter;

public class IndentationConfiguration {

    @Nullable
    private final IndentType javaIndentType;

    @Nullable
    private final Integer javaIndentAmount;

    @Nullable
    private final IndentType xmlIndentType;

    @Nullable
    private final Integer xmlIndentAmount;

    private IndentationConfiguration(Builder builder) {
        javaIndentType = builder.javaIndentType;
        javaIndentAmount = builder.javaIndentAmount;
        xmlIndentType = builder.xmlIndentType;
        xmlIndentAmount = builder.xmlIndentAmount;
    }

    public Indenter getIndenter() {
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

        public Builder withJavaIndentType(IndentType javaIndentType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withJavaIndentAmount(Integer javaIndentAmount) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withXmlIndentType(IndentType xmlIndentType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withXmlIndentAmount(Integer xmlIndentAmount) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public IndentationConfiguration build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
