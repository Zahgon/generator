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
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.java.Parameter;

public class JavaMethodParts {

    private final List<String> annotations;

    private final List<String> bodyLines;

    private final Set<FullyQualifiedJavaType> imports;

    private final List<Parameter> parameters;

    private JavaMethodParts(Builder builder) {
        imports = builder.imports;
        bodyLines = builder.bodyLines;
        parameters = builder.parameters;
        annotations = builder.annotations;
    }

    public Set<FullyQualifiedJavaType> getImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getBodyLines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Parameter> getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private final List<String> bodyLines = new ArrayList<>();

        private final Set<FullyQualifiedJavaType> imports = new HashSet<>();

        private final List<Parameter> parameters = new ArrayList<>();

        private final List<String> annotations = new ArrayList<>();

        public Builder withAnnotation(String annotation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withAnnotations(List<String> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withBodyLine(String bodyLine) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withImport(FullyQualifiedJavaType importedType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withImports(Set<FullyQualifiedJavaType> imports) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withParameter(Parameter parameter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withJavaMethodParts(JavaMethodParts javaMethodParts) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public JavaMethodParts build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
