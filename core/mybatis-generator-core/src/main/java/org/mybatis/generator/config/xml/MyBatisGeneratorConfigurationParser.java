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
package org.mybatis.generator.config.xml;

import static org.mybatis.generator.internal.util.StringUtility.isTrue;
import static org.mybatis.generator.internal.util.StringUtility.parseNullableBoolean;
import static org.mybatis.generator.internal.util.StringUtility.trimToNull;
import static org.mybatis.generator.internal.util.messages.Messages.getString;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Properties;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.IndentType;
import org.mybatis.generator.config.ClientGeneratorConfiguration;
import org.mybatis.generator.config.ColumnOverride;
import org.mybatis.generator.config.ColumnRenamingRule;
import org.mybatis.generator.config.CommentGeneratorConfiguration;
import org.mybatis.generator.config.Configuration;
import org.mybatis.generator.config.ConnectionFactoryConfiguration;
import org.mybatis.generator.config.Context;
import org.mybatis.generator.config.DomainObjectRenamingRule;
import org.mybatis.generator.config.GeneratedKey;
import org.mybatis.generator.config.IgnoredColumn;
import org.mybatis.generator.config.IgnoredColumnException;
import org.mybatis.generator.config.IgnoredColumnPattern;
import org.mybatis.generator.config.ImportSortStrategy;
import org.mybatis.generator.config.IndentationConfiguration;
import org.mybatis.generator.config.JDBCConnectionConfiguration;
import org.mybatis.generator.config.JavaMergeConfiguration;
import org.mybatis.generator.config.JavaTypeResolverConfiguration;
import org.mybatis.generator.config.MergeStrategy;
import org.mybatis.generator.config.ModelGeneratorConfiguration;
import org.mybatis.generator.config.ModelType;
import org.mybatis.generator.config.NullableProperties;
import org.mybatis.generator.config.PluginConfiguration;
import org.mybatis.generator.config.Property;
import org.mybatis.generator.config.SqlMapGeneratorConfiguration;
import org.mybatis.generator.config.TableConfiguration;
import org.mybatis.generator.exception.XMLParserException;
import org.mybatis.generator.internal.ObjectFactory;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 * This class parses configuration files into the new Configuration API.
 *
 * @author Jeff Butler
 */
public class MyBatisGeneratorConfigurationParser {

    private final Properties extraProperties;

    private final Properties configurationProperties;

    private final List<String> warnings;

    public MyBatisGeneratorConfigurationParser(@Nullable Properties extraProperties, List<String> warnings) {
        this.extraProperties = Objects.requireNonNullElseGet(extraProperties, Properties::new);
        configurationProperties = new Properties();
        this.warnings = warnings;
    }

    public Configuration parseConfiguration(Element rootNode) throws XMLParserException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void parsePropertiesElement(Node node) throws XMLParserException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void loadPropertiesFromResource(String resource) throws XMLParserException {
        try {
            URL resourceUrl = ObjectFactory.getResource(resource).orElseThrow(() -> new XMLParserException(getString("RuntimeError.15", resource)));
            InputStream inputStream = resourceUrl.openConnection().getInputStream();
            configurationProperties.load(inputStream);
            inputStream.close();
        } catch (IOException e) {
            //$NON-NLS-1$
            throw new XMLParserException(getString("RuntimeError.16", resource));
        }
    }

    private void loadPropertiesFromURL(String url) throws XMLParserException {
        try {
            URL resourceUrl = URI.create(url).toURL();
            InputStream inputStream = resourceUrl.openConnection().getInputStream();
            configurationProperties.load(inputStream);
            inputStream.close();
        } catch (IOException e) {
            //$NON-NLS-1$
            throw new XMLParserException(getString("RuntimeError.17", url));
        }
    }

    private Context parseContext(Node node) {
        NullableProperties attributes = parseAttributes(node);
        //$NON-NLS-1$
        String defaultModelType = attributes.getProperty("defaultModelType");
        //$NON-NLS-1$
        String targetRuntime = attributes.getProperty("targetRuntime");
        //$NON-NLS-1$
        String introspectedColumnImpl = attributes.getProperty("introspectedColumnImpl");
        //$NON-NLS-1$
        String id = attributes.getProperty("id");
        assert id != null;
        ModelType dmt = defaultModelType == null ? null : ModelType.getModelType(defaultModelType);
        Context.Builder builder = new Context.Builder().withId(id).withDefaultModelType(dmt).withIntrospectedColumnImpl(introspectedColumnImpl).withTargetRuntime(targetRuntime);
        NodeList nodeList = node.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); i++) {
            Node childNode = nodeList.item(i);
            if (childNode.getNodeType() != Node.ELEMENT_NODE) {
                continue;
            }
            switch(childNode.getNodeName()) {
                case //$NON-NLS-1$
                "property" ->
                    parseProperty(childNode).ifPresent(builder::withProperty);
                case //$NON-NLS-1$
                "plugin" ->
                    builder.withPluginConfiguration(parsePlugin(childNode));
                case //$NON-NLS-1$
                "commentGenerator" ->
                    builder.withCommentGeneratorConfiguration(parseCommentGenerator(childNode));
                case //$NON-NLS-1$
                "jdbcConnection" ->
                    builder.withJdbcConnectionConfiguration(parseJdbcConnection(childNode));
                case //$NON-NLS-1$
                "connectionFactory" ->
                    builder.withConnectionFactoryConfiguration(parseConnectionFactory(childNode));
                case //$NON-NLS-1$
                "modelGenerator" ->
                    builder.withModelGeneratorConfiguration(parseModelGenerator(childNode));
                case "javaModelGenerator" ->
                    {
                        //$NON-NLS-1$
                        //$NON-NLS-1$
                        warnings.add(getString("Warning.33"));
                        builder.withModelGeneratorConfiguration(parseModelGenerator(childNode));
                    }
                case //$NON-NLS-1$
                "javaTypeResolver" ->
                    builder.withJavaTypeResolverConfiguration(parseJavaTypeResolver(childNode));
                case //$NON-NLS-1$
                "sqlMapGenerator" ->
                    builder.withSqlMapGeneratorConfiguration(parseSqlMapGenerator(childNode));
                case //$NON-NLS-1$
                "clientGenerator" ->
                    builder.withClientGeneratorConfiguration(parseClientGenerator(childNode, id));
                case "javaClientGenerator" ->
                    {
                        //$NON-NLS-1$
                        //$NON-NLS-1$
                        warnings.add(getString("Warning.34"));
                        builder.withClientGeneratorConfiguration(parseClientGenerator(childNode, id));
                    }
                case //$NON-NLS-1$
                "table" ->
                    builder.withTableConfiguration(parseTable(childNode));
                default ->
                    {
                        // Ignore unrecognized elements
                    }
            }
        }
        return builder.build();
    }

    protected SqlMapGeneratorConfiguration parseSqlMapGenerator(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TableConfiguration parseTable(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ColumnOverride parseColumnOverride(Node node) {
        NullableProperties attributes = parseAttributes(node);
        //$NON-NLS-1$
        String column = attributes.getProperty("column");
        //$NON-NLS-1$
        String javaProperty = attributes.getProperty("property");
        //$NON-NLS-1$
        String javaType = attributes.getProperty("javaType");
        //$NON-NLS-1$
        String jdbcType = attributes.getProperty("jdbcType");
        //$NON-NLS-1$
        String typeHandler = attributes.getProperty("typeHandler");
        //$NON-NLS-1$
        String delimitedColumnName = attributes.getProperty("delimitedColumnName");
        //$NON-NLS-1$
        String isGeneratedAlways = attributes.getProperty("isGeneratedAlways");
        Properties properties = parseProperties(node.getChildNodes());
        return new ColumnOverride.Builder().withColumnName(column).withJavaProperty(javaProperty).withJavaType(javaType).withJdbcType(jdbcType).withTypeHandler(typeHandler).withColumnNameDelimited(parseNullableBoolean(delimitedColumnName)).withGeneratedAlways(isTrue(isGeneratedAlways)).withProperties(properties).build();
    }

    private GeneratedKey parseGeneratedKey(Node node) {
        NullableProperties attributes = parseAttributes(node);
        //$NON-NLS-1$
        String column = attributes.getProperty("column");
        //$NON-NLS-1$
        boolean identity = isTrue(attributes.getProperty("identity"));
        //$NON-NLS-1$
        String sqlStatement = attributes.getProperty("sqlStatement");
        return new GeneratedKey(column, sqlStatement, identity);
    }

    private IgnoredColumn parseIgnoreColumn(Node node) {
        NullableProperties attributes = parseAttributes(node);
        //$NON-NLS-1$
        String column = attributes.getProperty("column");
        //$NON-NLS-1$
        String delimitedColumnName = attributes.getProperty("delimitedColumnName");
        return new IgnoredColumn(column, isTrue(delimitedColumnName));
    }

    private IgnoredColumnPattern parseIgnoreColumnByRegex(Node node) {
        NullableProperties attributes = parseAttributes(node);
        //$NON-NLS-1$
        String pattern = attributes.getProperty("pattern");
        IgnoredColumnPattern.Builder builder = new IgnoredColumnPattern.Builder().withPattern(pattern);
        NodeList nodeList = node.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); i++) {
            Node childNode = nodeList.item(i);
            if (childNode.getNodeType() != Node.ELEMENT_NODE) {
                continue;
            }
            if ("except".equals(childNode.getNodeName())) {
                builder.addException(parseException(childNode));
            }
        }
        return builder.build();
    }

    private IgnoredColumnException parseException(Node node) {
        NullableProperties attributes = parseAttributes(node);
        //$NON-NLS-1$
        String column = attributes.getProperty("column");
        //$NON-NLS-1$
        String delimitedColumnName = attributes.getProperty("delimitedColumnName");
        return new IgnoredColumnException(column, isTrue(delimitedColumnName));
    }

    private DomainObjectRenamingRule parseDomainObjectRenamingRule(Node node) {
        NullableProperties attributes = parseAttributes(node);
        //$NON-NLS-1$
        String searchString = attributes.getProperty("searchString");
        //$NON-NLS-1$
        String replaceString = attributes.getProperty("replaceString");
        return new DomainObjectRenamingRule(searchString, replaceString);
    }

    private ColumnRenamingRule parseColumnRenamingRule(Node node) {
        NullableProperties attributes = parseAttributes(node);
        //$NON-NLS-1$
        String searchString = attributes.getProperty("searchString");
        //$NON-NLS-1$
        String replaceString = attributes.getProperty("replaceString");
        return new ColumnRenamingRule(searchString, replaceString);
    }

    protected JavaTypeResolverConfiguration parseJavaTypeResolver(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private PluginConfiguration parsePlugin(Node node) {
        NullableProperties attributes = parseAttributes(node);
        //$NON-NLS-1$
        String type = attributes.getProperty("type");
        Properties properties = parseProperties(node.getChildNodes());
        return new PluginConfiguration.Builder().withConfigurationType(type).withProperties(properties).build();
    }

    protected ModelGeneratorConfiguration parseModelGenerator(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ClientGeneratorConfiguration parseClientGenerator(Node node, String contextId) {
        NullableProperties attributes = parseAttributes(node);
        //$NON-NLS-1$
        String type = attributes.getProperty("type");
        //$NON-NLS-1$
        String targetPackage = attributes.getProperty("targetPackage");
        //$NON-NLS-1$
        String targetProject = attributes.getProperty("targetProject");
        Properties properties = parseProperties(node.getChildNodes());
        ClientGeneratorConfiguration.LegacyClientType legacyClientType = null;
        if (type != null) {
            legacyClientType = ClientGeneratorConfiguration.LegacyClientType.getByAlias(type);
            if (legacyClientType == null) {
                //$NON-NLS-1$
                warnings.add(getString("ValidationError.31", type, contextId));
            }
        }
        return new ClientGeneratorConfiguration.Builder().withLegacyClientType(legacyClientType).withTargetPackage(targetPackage).withTargetProject(targetProject).withProperties(properties).build();
    }

    protected JDBCConnectionConfiguration parseJdbcConnection(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    protected String parseClassPathEntry(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Properties parseProperties(NodeList nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Optional<Property> parseProperty(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected IndentationConfiguration parseIndentationConfiguration(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected JavaMergeConfiguration parseJavaMergeConfiguration(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses node attributes.
     *
     * <p>Any attribute with an empty value (defined as missing, or blank string) will be dropped.
     *
     * @param node the node
     * @return properties containing all non-empty attributes
     */
    protected NullableProperties parseAttributes(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String parsePropertyTokens(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected CommentGeneratorConfiguration parseCommentGenerator(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ConnectionFactoryConfiguration parseConnectionFactory(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method resolves a property from one of the three sources: system properties,
     * properties loaded from the &lt;properties&gt; configuration element, and
     * "extra" properties that may be supplied by the Maven or Ant environments.
     *
     * <p>If there is a name collision, system properties take precedence, followed by
     * configuration properties, followed by extra properties.
     *
     * @param key property key
     * @return the resolved property.  This method will return null if the property is
     *     undefined in any of the sources.
     */
    @Nullable
    private String resolveProperty(String key) {
        String property = System.getProperty(key);
        if (property == null) {
            property = configurationProperties.getProperty(key);
        }
        if (property == null) {
            property = extraProperties.getProperty(key);
        }
        return property;
    }
}
