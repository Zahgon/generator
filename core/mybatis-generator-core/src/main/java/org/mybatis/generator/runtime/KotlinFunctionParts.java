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
package org.mybatis.generator.runtime;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.mybatis.generator.api.dom.kotlin.KotlinArg;

public class KotlinFunctionParts {

    private final List<String> annotations;

    private final List<String> codeLines;

    private final Set<String> imports;

    private final List<KotlinArg> arguments;

    private KotlinFunctionParts(Builder builder) {
        imports = builder.imports;
        codeLines = builder.codeLines;
        arguments = builder.arguments;
        annotations = builder.annotations;
    }

    public Set<String> getImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getCodeLines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<KotlinArg> getArguments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private final List<String> codeLines = new ArrayList<>();

        private final Set<String> imports = new HashSet<>();

        private final List<KotlinArg> arguments = new ArrayList<>();

        private final List<String> annotations = new ArrayList<>();

        public Builder withAnnotation(String annotation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withCodeLine(String codeLine) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withImport(String im) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withImports(Set<String> imports) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withArgument(KotlinArg argument) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public KotlinFunctionParts build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
