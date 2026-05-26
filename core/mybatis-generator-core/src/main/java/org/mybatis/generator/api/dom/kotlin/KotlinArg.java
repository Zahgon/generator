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
import java.util.Objects;
import java.util.Optional;
import org.jspecify.annotations.Nullable;

public class KotlinArg {

    private final String name;

    @Nullable
    private final String dataType;

    @Nullable
    private final String initializationString;

    private final List<String> annotations;

    private KotlinArg(Builder builder) {
        name = Objects.requireNonNull(builder.name);
        dataType = builder.dataType;
        initializationString = builder.initializationString;
        annotations = builder.annotations;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getInitializationString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getDataType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder newArg(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private final String name;

        @Nullable
        private String dataType;

        @Nullable
        private String initializationString;

        private final List<String> annotations = new ArrayList<>();

        private Builder(String name) {
            this.name = name;
        }

        public Builder withInitializationString(String initializationString) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withDataType(String dataType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withAnnotation(String annotation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public KotlinArg build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
