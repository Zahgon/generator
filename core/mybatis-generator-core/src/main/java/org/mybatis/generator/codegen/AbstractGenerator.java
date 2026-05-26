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

import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.CommentGenerator;
import org.mybatis.generator.api.Indenter;
import org.mybatis.generator.api.IntrospectedTable;
import org.mybatis.generator.api.ProgressCallback;
import org.mybatis.generator.config.Context;
import org.mybatis.generator.internal.PluginAggregator;

public abstract class AbstractGenerator {

    protected final Context context;

    protected final IntrospectedTable introspectedTable;

    protected final List<String> warnings;

    protected final ProgressCallback progressCallback;

    protected final CommentGenerator commentGenerator;

    protected final PluginAggregator pluginAggregator;

    protected final Indenter indenter;

    protected AbstractGenerator(AbstractGeneratorBuilder<?> builder) {
        this.context = Objects.requireNonNull(builder.context);
        this.introspectedTable = Objects.requireNonNull(builder.introspectedTable);
        this.warnings = Objects.requireNonNull(builder.warnings);
        this.progressCallback = Objects.requireNonNull(builder.progressCallback);
        this.commentGenerator = Objects.requireNonNull(builder.commentGenerator);
        this.pluginAggregator = Objects.requireNonNull(builder.pluginAggregator);
        this.indenter = Objects.requireNonNull(builder.indenter);
    }

    protected <T extends AbstractGeneratorBuilder<T>> T initializeSubBuilder(T builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract static class AbstractGeneratorBuilder<T extends AbstractGeneratorBuilder<T>> {

        @Nullable
        private Context context;

        @Nullable
        private IntrospectedTable introspectedTable;

        @Nullable
        private List<String> warnings;

        @Nullable
        private ProgressCallback progressCallback;

        @Nullable
        private CommentGenerator commentGenerator;

        @Nullable
        private PluginAggregator pluginAggregator;

        @Nullable
        private Indenter indenter;

        public T withContext(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T withIntrospectedTable(IntrospectedTable introspectedTable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T withWarnings(List<String> warnings) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T withProgressCallback(ProgressCallback progressCallback) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T withCommentGenerator(CommentGenerator commentGenerator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T withPluginAggregator(PluginAggregator pluginAggregator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T withIndenter(Indenter indenter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected abstract T getThis();
    }
}
