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

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.dom.java.Field;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;

public class JavaFieldAndImports {

    private final Field field;

    private final Set<FullyQualifiedJavaType> imports;

    private JavaFieldAndImports(Builder builder) {
        field = Objects.requireNonNull(builder.field);
        imports = builder.imports;
    }

    public Field getField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<FullyQualifiedJavaType> getImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder withField(Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        @Nullable
        private Field field;

        private final Set<FullyQualifiedJavaType> imports = new HashSet<>();

        public Builder withField(Field field) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withImports(Set<FullyQualifiedJavaType> imports) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public JavaFieldAndImports build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
