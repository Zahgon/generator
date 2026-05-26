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
package org.mybatis.generator.api;

import java.util.Objects;
import java.util.Properties;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.config.Context;

/**
 * This class is a convenient base class for implementing plugins.
 *
 * <p>This adapter does not implement the <code>validate</code> method - all plugins
 * must perform validation.
 *
 * @author Jeff Butler
 */
public abstract class PluginAdapter implements Plugin {

    @Nullable
    protected Context context;

    protected final Properties properties = new Properties();

    @Nullable
    protected CommentGenerator commentGenerator;

    @Nullable
    protected KnownRuntime knownRuntime;

    @Nullable
    protected Indenter indenter;

    protected PluginAdapter() {
    }

    @Override
    public void setContext(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Context getContext() {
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

    protected CommentGenerator getCommentGenerator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setKnownRuntime(KnownRuntime knownRuntime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected KnownRuntime getKnownRuntime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setIndenter(Indenter indenter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Indenter getIndenter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
