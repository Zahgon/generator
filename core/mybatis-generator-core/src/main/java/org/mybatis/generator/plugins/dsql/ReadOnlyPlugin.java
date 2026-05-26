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
package org.mybatis.generator.plugins.dsql;

import java.util.List;
import java.util.Objects;
import java.util.Properties;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.CommentGenerator;
import org.mybatis.generator.api.CompositePlugin;
import org.mybatis.generator.api.Indenter;
import org.mybatis.generator.api.KnownRuntime;
import org.mybatis.generator.api.Plugin;
import org.mybatis.generator.config.Context;

/**
 * Disables delete, insert, delete, and update methods in the MyBatisDynamicSQLV2 runtime.
 *
 * @author Jeff Butler
 */
public class ReadOnlyPlugin extends CompositePlugin {

    @Nullable
    private Context context;

    private final Properties properties = new Properties();

    @Nullable
    private CommentGenerator commentGenerator;

    @Nullable
    private KnownRuntime knownRuntime;

    @Nullable
    private Indenter indenter;

    @Override
    public void setContext(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setProperties(Properties properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCommentGenerator(CommentGenerator commentGenerator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setKnownRuntime(KnownRuntime knownRuntime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setIndenter(Indenter indenter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean validate(List<String> warnings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Plugin initializePlugin(Plugin plugin) {
        plugin.setContext(Objects.requireNonNull(context));
        plugin.setProperties(properties);
        plugin.setKnownRuntime(Objects.requireNonNull(knownRuntime));
        plugin.setCommentGenerator(Objects.requireNonNull(commentGenerator));
        plugin.setIndenter(Objects.requireNonNull(indenter));
        return plugin;
    }
}
