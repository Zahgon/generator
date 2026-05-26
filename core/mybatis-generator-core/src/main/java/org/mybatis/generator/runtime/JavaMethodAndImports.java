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

import static org.mybatis.generator.internal.util.messages.Messages.getString;
import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.java.Method;
import org.mybatis.generator.api.dom.java.Parameter;
import org.mybatis.generator.exception.InternalException;

public class JavaMethodAndImports {

    private final Method method;

    private final Set<FullyQualifiedJavaType> imports;

    private final Set<String> staticImports;

    private JavaMethodAndImports(Builder builder) {
        method = Objects.requireNonNull(builder.method);
        imports = builder.imports;
        staticImports = builder.staticImports;
    }

    public Method getMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<FullyQualifiedJavaType> getImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getStaticImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder withMethod(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        @Nullable
        private Method method;

        private final Set<FullyQualifiedJavaType> imports = new HashSet<>();

        private final Set<String> staticImports = new HashSet<>();

        public Builder withMethod(Method method) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withImport(FullyQualifiedJavaType importedType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withImports(Set<FullyQualifiedJavaType> imports) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withStaticImport(String staticImport) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withStaticImports(Set<String> staticImports) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withExtraMethodParts(JavaMethodParts javaMethodParts) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public JavaMethodAndImports build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Optional<JavaMethodAndImports> buildOptional() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
