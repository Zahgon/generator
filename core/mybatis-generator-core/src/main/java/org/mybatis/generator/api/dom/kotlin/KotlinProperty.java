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

import java.util.Objects;
import java.util.Optional;
import org.jspecify.annotations.Nullable;

public class KotlinProperty extends KotlinNamedItem {

    @Nullable
    private final String dataType;

    @Nullable
    private final String initializationString;

    private final Type type;

    public enum Type {

        //$NON-NLS-1$
        VAL("val"),
        //$NON-NLS-1$
        VAR("var");

        private final String value;

        Type(String value) {
            this.value = value;
        }

        public String getValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private KotlinProperty(Builder builder) {
        super(builder);
        dataType = builder.dataType;
        initializationString = builder.initializationString;
        type = Objects.requireNonNull(builder.type);
    }

    public Optional<String> getInitializationString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getDataType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <R> R accept(KotlinNamedItemVisitor<R> visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder newVal(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder newVar(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends AbstractBuilder<Builder> {

        @Nullable
        private String dataType;

        @Nullable
        private String initializationString;

        private final Type type;

        private Builder(Type type, String name) {
            super(name);
            this.type = type;
        }

        public Builder withInitializationString(String initializationString) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withDataType(String dataType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public KotlinProperty build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
