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
package org.mybatis.generator.api.dom.kotlin;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.jspecify.annotations.Nullable;

public class KotlinFunction extends KotlinNamedItem {

    private final List<KotlinArg> arguments = new ArrayList<>();

    private final List<String> codeLines = new ArrayList<>();

    @Nullable
    private final String explicitReturnType;

    private final boolean isOneLineFunction;

    private KotlinFunction(Builder builder) {
        super(builder);
        arguments.addAll(builder.arguments);
        codeLines.addAll(builder.codeLines);
        explicitReturnType = builder.explicitReturnType;
        isOneLineFunction = builder.isOneLineFunction;
    }

    public void addArgument(KotlinArg argument) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<KotlinArg> getArguments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addCodeLines(List<String> codeLines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getCodeLines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getExplicitReturnType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOneLineFunction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <R> R accept(KotlinNamedItemVisitor<R> visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder newOneLineFunction(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder newMultiLineFunction(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends AbstractBuilder<Builder> {

        private final boolean isOneLineFunction;

        private final List<KotlinArg> arguments = new ArrayList<>();

        private final List<String> codeLines = new ArrayList<>();

        @Nullable
        private String explicitReturnType;

        private Builder(String name, boolean isOneLineFunction) {
            super(name);
            this.isOneLineFunction = isOneLineFunction;
        }

        public Builder withArgument(KotlinArg argument) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withCodeLine(String codeLine) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withCodeLines(List<String> codeLines) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withExplicitReturnType(String explicitReturnType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public KotlinFunction build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
