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
package org.mybatis.generator.codegen;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.AbstractRuntime;
import org.mybatis.generator.api.CommentGenerator;
import org.mybatis.generator.api.IntrospectedTable;
import org.mybatis.generator.api.ProgressCallback;
import org.mybatis.generator.config.Context;
import org.mybatis.generator.internal.ObjectFactory;
import org.mybatis.generator.internal.PluginAggregator;

public class GenerationEngine {

    private final CalculatedContextValues contextValues;

    private final ProgressCallback progressCallback;

    private final List<AbstractRuntime> runtimes;

    protected GenerationEngine(Builder builder) {
        contextValues = Objects.requireNonNull(builder.contextValues);
        progressCallback = Objects.requireNonNull(builder.progressCallback);
        Context context = contextValues.context();
        List<String> warnings = Objects.requireNonNull(builder.warnings);
        CommentGenerator commentGenerator = contextValues.commentGenerator();
        // initialize everything first before generating. This allows plugins to know about other
        // items in the configuration.
        runtimes = builder.introspectedTables.stream().map(introspectedTable -> {
            AbstractRuntime.AbstractRuntimeBuilder<?> runtimeBuilder = ObjectFactory.createInternalObject(contextValues.runtimeBuilderClassName());
            return runtimeBuilder.withIntrospectedTable(introspectedTable).withContext(context).withCommentGenerator(commentGenerator).withPluginAggregator(contextValues.pluginAggregator()).withProgressCallback(progressCallback).withWarnings(warnings).withIndenter(contextValues.indenter()).build();
        }).toList();
    }

    public int getGenerationSteps() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GenerationResults generate() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        @Nullable
        private CalculatedContextValues contextValues;

        @Nullable
        private ProgressCallback progressCallback;

        @Nullable
        private List<String> warnings;

        private final List<IntrospectedTable> introspectedTables = new ArrayList<>();

        public Builder withContextValues(CalculatedContextValues contextValues) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withProgressCallback(ProgressCallback progressCallback) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withWarnings(List<String> warnings) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withIntrospectedTables(List<IntrospectedTable> introspectedTables) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GenerationEngine build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
