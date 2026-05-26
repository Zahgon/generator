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

import static org.mybatis.generator.internal.util.messages.Messages.getString;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.CommentGenerator;
import org.mybatis.generator.api.Indenter;
import org.mybatis.generator.api.JavaFormatter;
import org.mybatis.generator.api.KnownRuntime;
import org.mybatis.generator.api.KotlinFormatter;
import org.mybatis.generator.api.Plugin;
import org.mybatis.generator.api.XmlFormatter;
import org.mybatis.generator.config.Context;
import org.mybatis.generator.config.Defaults;
import org.mybatis.generator.config.PropertyRegistry;
import org.mybatis.generator.internal.ObjectFactory;
import org.mybatis.generator.internal.PluginAggregator;

/**
 * This class holds common objects in a context that can be pre-calculated before code generation runs.
 */
public class CalculatedContextValues {

    private final Context context;

    private final JavaFormatter javaFormatter;

    private final KotlinFormatter kotlinFormatter;

    private final XmlFormatter xmlFormatter;

    private final CommentGenerator commentGenerator;

    @Nullable
    private final String javaFileEncoding;

    @Nullable
    private final String kotlinFileEncoding;

    private final PluginAggregator pluginAggregator;

    private final KnownRuntime knownRuntime;

    private final String runtimeBuilderClassName;

    private final Indenter indenter;

    protected CalculatedContextValues(Builder builder) {
        context = Objects.requireNonNull(builder.context);
        indenter = Objects.requireNonNull(builder.indenter);
        javaFormatter = ObjectFactory.createJavaFormatter(context, indenter);
        kotlinFormatter = ObjectFactory.createKotlinFormatter(context);
        xmlFormatter = ObjectFactory.createXmlFormatter(context, indenter);
        commentGenerator = ObjectFactory.createCommentGenerator(context, indenter);
        javaFileEncoding = context.getProperty(PropertyRegistry.CONTEXT_JAVA_FILE_ENCODING);
        kotlinFileEncoding = context.getProperty(PropertyRegistry.CONTEXT_KOTLIN_FILE_ENCODING);
        Objects.requireNonNull(builder.warnings);
        // this will either be the alias entered in the configuration, or the default if nothing was specified
        String builderAlias = context.getTargetRuntime().orElse(Defaults.DEFAULT_RUNTIME.getAlias());
        // this will either be a successful lookup by alias, or UNKNOWN
        knownRuntime = KnownRuntime.getByAlias(builderAlias);
        pluginAggregator = new PluginAggregator();
        context.pluginConfigurations().forEach(pluginConfiguration -> {
            Plugin plugin = ObjectFactory.createPlugin(context, pluginConfiguration, commentGenerator, knownRuntime, indenter);
            if (plugin.validate(builder.warnings)) {
                pluginAggregator.addPlugin(plugin);
            } else {
                builder.warnings.add(//$NON-NLS-1$
                getString(//$NON-NLS-1$
                "Warning.24", pluginConfiguration.getConfigurationType().orElse("Unknown Plugin Type"), //$NON-NLS-1$
                context.getId()));
            }
        });
        if (knownRuntime == KnownRuntime.UNKNOWN) {
            runtimeBuilderClassName = builderAlias;
        } else {
            runtimeBuilderClassName = knownRuntime.getBuilderClassName();
        }
    }

    public Context context() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JavaFormatter javaFormatter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KotlinFormatter kotlinFormatter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XmlFormatter xmlFormatter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommentGenerator commentGenerator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String javaFileEncoding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String kotlinFileEncoding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PluginAggregator pluginAggregator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KnownRuntime knownRuntime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String runtimeBuilderClassName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Indenter indenter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        @Nullable
        private Context context;

        @Nullable
        private List<String> warnings;

        @Nullable
        private Indenter indenter;

        public Builder withContext(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withWarnings(List<String> warnings) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withIndenter(Indenter indenter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CalculatedContextValues build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
