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
package org.mybatis.generator.runtime.dynamicsql.kotlin.elements;

import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.dom.kotlin.FullyQualifiedKotlinType;
import org.mybatis.generator.api.dom.kotlin.KotlinArg;
import org.mybatis.generator.api.dom.kotlin.KotlinFile;
import org.mybatis.generator.api.dom.kotlin.KotlinFunction;
import org.mybatis.generator.runtime.KotlinFunctionAndImports;

public class BasicSelectOneFunctionGenerator extends AbstractKotlinMapperFunctionGenerator {

    private final FullyQualifiedKotlinType recordType;

    private final String resultMapId;

    private final KotlinFragmentGenerator fragmentGenerator;

    private final boolean reuseResultMap;

    private BasicSelectOneFunctionGenerator(Builder builder) {
        super(builder);
        recordType = Objects.requireNonNull(builder.recordType);
        resultMapId = Objects.requireNonNull(builder.resultMapId);
        fragmentGenerator = Objects.requireNonNull(builder.fragmentGenerator);
        reuseResultMap = builder.reuseResultMap;
    }

    @Override
    public Optional<KotlinFunctionAndImports> generateFunctionAndImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean callPlugins(KotlinFunction kotlinFunction, KotlinFile kotlinFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends BaseBuilder<Builder> {

        @Nullable
        private FullyQualifiedKotlinType recordType;

        @Nullable
        private String resultMapId;

        @Nullable
        private KotlinFragmentGenerator fragmentGenerator;

        private boolean reuseResultMap;

        public Builder withRecordType(FullyQualifiedKotlinType recordType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withResultMapId(String resultMapId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withFragmentGenerator(KotlinFragmentGenerator fragmentGenerator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withReuseResultMap(boolean reuseResultMap) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BasicSelectOneFunctionGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
