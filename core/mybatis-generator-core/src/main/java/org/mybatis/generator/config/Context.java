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
package org.mybatis.generator.config;

import static org.mybatis.generator.internal.util.StringUtility.isTrue;
import static org.mybatis.generator.internal.util.StringUtility.stringHasValue;
import static org.mybatis.generator.internal.util.messages.Messages.getString;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.KnownRuntime;

public class Context extends PropertyHolder {

    private final String id;

    @Nullable
    private final JDBCConnectionConfiguration jdbcConnectionConfiguration;

    @Nullable
    private final ConnectionFactoryConfiguration connectionFactoryConfiguration;

    @Nullable
    private final SqlMapGeneratorConfiguration sqlMapGeneratorConfiguration;

    @Nullable
    private final JavaTypeResolverConfiguration javaTypeResolverConfiguration;

    private final ModelGeneratorConfiguration modelGeneratorConfiguration;

    @Nullable
    private final ClientGeneratorConfiguration clientGeneratorConfiguration;

    private final List<TableConfiguration> tableConfigurations;

    private final ModelType defaultModelType;

    private final String beginningDelimiter;

    private final String endingDelimiter;

    @Nullable
    private final Boolean autoDelimitKeywords;

    @Nullable
    private final CommentGeneratorConfiguration commentGeneratorConfiguration;

    private final List<PluginConfiguration> pluginConfigurations;

    @Nullable
    private final String targetRuntime;

    @Nullable
    private final String introspectedColumnImpl;

    protected Context(Builder builder) {
        super(builder);
        //$NON-NLS-1$
        id = Objects.requireNonNull(builder.id, getString("ValidationError.16"));
        defaultModelType = Objects.requireNonNullElseGet(builder.defaultModelType, () -> calculateDefaultModelType(builder.targetRuntime));
        tableConfigurations = Collections.unmodifiableList(builder.tableConfigurations);
        pluginConfigurations = Collections.unmodifiableList(builder.pluginConfigurations);
        commentGeneratorConfiguration = builder.commentGeneratorConfiguration;
        jdbcConnectionConfiguration = builder.jdbcConnectionConfiguration;
        connectionFactoryConfiguration = builder.connectionFactoryConfiguration;
        sqlMapGeneratorConfiguration = builder.sqlMapGeneratorConfiguration;
        javaTypeResolverConfiguration = builder.javaTypeResolverConfiguration;
        introspectedColumnImpl = builder.introspectedColumnImpl;
        modelGeneratorConfiguration = Objects.requireNonNull(builder.modelGeneratorConfiguration, //$NON-NLS-1$
        getString("ValidationError.8", id));
        clientGeneratorConfiguration = builder.clientGeneratorConfiguration;
        targetRuntime = builder.targetRuntime;
        String property = getProperty(PropertyRegistry.CONTEXT_BEGINNING_DELIMITER);
        beginningDelimiter = property == null ? Defaults.DEFAULT_BEGINNING_DELIMITER : property;
        property = getProperty(PropertyRegistry.CONTEXT_ENDING_DELIMITER);
        endingDelimiter = property == null ? Defaults.DEFAULT_ENDING_DELIMITER : property;
        property = getProperty(PropertyRegistry.CONTEXT_AUTO_DELIMIT_KEYWORDS);
        autoDelimitKeywords = isTrue(property);
    }

    private ModelType calculateDefaultModelType(@Nullable String targetRuntime) {
        if (targetRuntime == null) {
            // MyBatis Dynamic SQL is the default runtime
            return ModelType.FLAT;
        } else {
            KnownRuntime knownRuntime = KnownRuntime.getByAlias(targetRuntime);
            if (knownRuntime.isDynamicSqlBased() || knownRuntime == KnownRuntime.MYBATIS3_SIMPLE) {
                return ModelType.FLAT;
            } else {
                return ModelType.CONDITIONAL;
            }
        }
    }

    public Optional<ClientGeneratorConfiguration> getClientGeneratorConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelGeneratorConfiguration getModelGeneratorConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<JavaTypeResolverConfiguration> getJavaTypeResolverConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<SqlMapGeneratorConfiguration> getSqlMapGeneratorConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method does a simple validate, it makes sure that all required fields have been filled in. It does not do
     * any more complex operations such as validating that database tables exist or validating that named columns exist
     *
     * @param errors
     *            the errors
     */
    public void validate(List<String> errors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelType getDefaultModelType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBeginningDelimiter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEndingDelimiter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<CommentGeneratorConfiguration> getCommentGeneratorConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getTargetRuntime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getIntrospectedColumnImpl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIntrospectionSteps() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Stream<PluginConfiguration> pluginConfigurations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TableConfiguration> tableConfigurations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean autoDelimitKeywords() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public ConnectionFactoryConfiguration getConnectionFactoryConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public JDBCConnectionConfiguration getJDBCConnectionConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends AbstractBuilder<Builder> {

        @Nullable
        private String id;

        @Nullable
        private ModelType defaultModelType;

        @Nullable
        private String targetRuntime;

        @Nullable
        private String introspectedColumnImpl;

        private final List<PluginConfiguration> pluginConfigurations = new ArrayList<>();

        private final ArrayList<TableConfiguration> tableConfigurations = new ArrayList<>();

        @Nullable
        private CommentGeneratorConfiguration commentGeneratorConfiguration;

        @Nullable
        private JDBCConnectionConfiguration jdbcConnectionConfiguration;

        @Nullable
        private ConnectionFactoryConfiguration connectionFactoryConfiguration;

        @Nullable
        private SqlMapGeneratorConfiguration sqlMapGeneratorConfiguration;

        @Nullable
        private JavaTypeResolverConfiguration javaTypeResolverConfiguration;

        @Nullable
        private ModelGeneratorConfiguration modelGeneratorConfiguration;

        @Nullable
        private ClientGeneratorConfiguration clientGeneratorConfiguration;

        @Override
        protected Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Context build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withId(String id) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withDefaultModelType(@Nullable ModelType defaultModelType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withTargetRuntime(@Nullable String targetRuntime) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withIntrospectedColumnImpl(@Nullable String introspectedColumnImpl) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withPluginConfiguration(PluginConfiguration pluginConfiguration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withTableConfiguration(TableConfiguration tableConfiguration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withCommentGeneratorConfiguration(CommentGeneratorConfiguration commentGeneratorConfiguration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withJdbcConnectionConfiguration(JDBCConnectionConfiguration jdbcConnectionConfiguration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withSqlMapGeneratorConfiguration(SqlMapGeneratorConfiguration sqlMapGeneratorConfiguration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withConnectionFactoryConfiguration(ConnectionFactoryConfiguration connectionFactoryConfiguration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withJavaTypeResolverConfiguration(JavaTypeResolverConfiguration javaTypeResolverConfiguration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withModelGeneratorConfiguration(ModelGeneratorConfiguration modelGeneratorConfiguration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withClientGeneratorConfiguration(ClientGeneratorConfiguration clientGeneratorConfiguration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
