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
package org.mybatis.generator.runtime.dynamicsql.java.elements;

import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.java.Interface;
import org.mybatis.generator.api.dom.java.Method;
import org.mybatis.generator.api.dom.java.Parameter;
import org.mybatis.generator.runtime.AbstractJavaInterfaceMethodGenerator;
import org.mybatis.generator.runtime.JavaMethodAndImports;
import org.mybatis.generator.runtime.JavaMethodParts;

public class BasicSelectOneMethodGenerator extends AbstractJavaInterfaceMethodGenerator {

    private final FullyQualifiedJavaType recordType;

    private final String resultMapId;

    private final FragmentGenerator fragmentGenerator;

    private final boolean reuseResultMap;

    private BasicSelectOneMethodGenerator(Builder builder) {
        super(builder);
        recordType = Objects.requireNonNull(builder.recordType);
        resultMapId = Objects.requireNonNull(builder.resultMapId);
        fragmentGenerator = Objects.requireNonNull(builder.fragmentGenerator);
        reuseResultMap = builder.reuseResultMap;
    }

    @Override
    public Optional<JavaMethodAndImports> generateMethodAndImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean callPlugins(Method method, Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends AbstractGeneratorBuilder<Builder> {

        @Nullable
        private FullyQualifiedJavaType recordType;

        @Nullable
        private String resultMapId;

        @Nullable
        private FragmentGenerator fragmentGenerator;

        private boolean reuseResultMap;

        public Builder withRecordType(FullyQualifiedJavaType recordType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withResultMapId(String resultMapId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withFragmentGenerator(FragmentGenerator fragmentGenerator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withReuseResultMap(boolean reuseResultMap) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BasicSelectOneMethodGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
