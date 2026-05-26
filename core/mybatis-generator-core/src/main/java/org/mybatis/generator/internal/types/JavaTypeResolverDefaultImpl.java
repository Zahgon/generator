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
package org.mybatis.generator.internal.types;

import static org.mybatis.generator.internal.util.StringUtility.isTrue;
import java.math.BigDecimal;
import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Properties;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.JavaTypeResolver;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.config.Context;
import org.mybatis.generator.config.PropertyRegistry;

public class JavaTypeResolverDefaultImpl implements JavaTypeResolver {

    @Nullable
    protected List<String> warnings;

    protected final Properties properties;

    @Nullable
    protected Context context;

    protected boolean forceBigDecimals;

    protected final Map<Integer, JdbcTypeInformation> typeMap;

    public JavaTypeResolverDefaultImpl() {
        super();
        properties = new Properties();
        typeMap = new HashMap<>();
        typeMap.put(Types.ARRAY, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "ARRAY", new FullyQualifiedJavaType(Object.class.getName())));
        typeMap.put(Types.BIGINT, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "BIGINT", new FullyQualifiedJavaType(Long.class.getName())));
        typeMap.put(Types.BINARY, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "BINARY", //$NON-NLS-1$
        new FullyQualifiedJavaType("byte[]")));
        typeMap.put(Types.BIT, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "BIT", new FullyQualifiedJavaType(Boolean.class.getName())));
        typeMap.put(Types.BLOB, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "BLOB", //$NON-NLS-1$
        new FullyQualifiedJavaType("byte[]")));
        typeMap.put(Types.BOOLEAN, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "BOOLEAN", new FullyQualifiedJavaType(Boolean.class.getName())));
        typeMap.put(Types.CHAR, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "CHAR", new FullyQualifiedJavaType(String.class.getName())));
        typeMap.put(Types.CLOB, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "CLOB", new FullyQualifiedJavaType(String.class.getName())));
        typeMap.put(Types.DATALINK, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "DATALINK", new FullyQualifiedJavaType(Object.class.getName())));
        typeMap.put(Types.DATE, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "DATE", new FullyQualifiedJavaType(LocalDate.class.getName())));
        typeMap.put(Types.DECIMAL, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "DECIMAL", new FullyQualifiedJavaType(BigDecimal.class.getName())));
        typeMap.put(Types.DISTINCT, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "DISTINCT", new FullyQualifiedJavaType(Object.class.getName())));
        typeMap.put(Types.DOUBLE, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "DOUBLE", new FullyQualifiedJavaType(Double.class.getName())));
        typeMap.put(Types.FLOAT, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "FLOAT", new FullyQualifiedJavaType(Double.class.getName())));
        typeMap.put(Types.INTEGER, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "INTEGER", new FullyQualifiedJavaType(Integer.class.getName())));
        typeMap.put(Types.JAVA_OBJECT, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "JAVA_OBJECT", new FullyQualifiedJavaType(Object.class.getName())));
        typeMap.put(Types.LONGNVARCHAR, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "LONGNVARCHAR", new FullyQualifiedJavaType(String.class.getName())));
        typeMap.put(Types.LONGVARBINARY, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "LONGVARBINARY", //$NON-NLS-1$
        new FullyQualifiedJavaType("byte[]")));
        typeMap.put(Types.LONGVARCHAR, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "LONGVARCHAR", new FullyQualifiedJavaType(String.class.getName())));
        typeMap.put(Types.NCHAR, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "NCHAR", new FullyQualifiedJavaType(String.class.getName())));
        typeMap.put(Types.NCLOB, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "NCLOB", new FullyQualifiedJavaType(String.class.getName())));
        typeMap.put(Types.NVARCHAR, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "NVARCHAR", new FullyQualifiedJavaType(String.class.getName())));
        typeMap.put(Types.NULL, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "NULL", new FullyQualifiedJavaType(Object.class.getName())));
        typeMap.put(Types.NUMERIC, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "NUMERIC", new FullyQualifiedJavaType(BigDecimal.class.getName())));
        typeMap.put(Types.OTHER, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "OTHER", new FullyQualifiedJavaType(Object.class.getName())));
        typeMap.put(Types.REAL, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "REAL", new FullyQualifiedJavaType(Float.class.getName())));
        typeMap.put(Types.REF, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "REF", new FullyQualifiedJavaType(Object.class.getName())));
        typeMap.put(Types.SMALLINT, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "SMALLINT", new FullyQualifiedJavaType(Short.class.getName())));
        typeMap.put(Types.SQLXML, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "SQLXML", new FullyQualifiedJavaType(String.class.getName())));
        typeMap.put(Types.STRUCT, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "STRUCT", new FullyQualifiedJavaType(Object.class.getName())));
        typeMap.put(Types.TIME, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "TIME", new FullyQualifiedJavaType(LocalTime.class.getName())));
        typeMap.put(Types.TIMESTAMP, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "TIMESTAMP", new FullyQualifiedJavaType(LocalDateTime.class.getName())));
        typeMap.put(Types.TINYINT, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "TINYINT", new FullyQualifiedJavaType(Byte.class.getName())));
        typeMap.put(Types.VARBINARY, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "VARBINARY", //$NON-NLS-1$
        new FullyQualifiedJavaType("byte[]")));
        typeMap.put(Types.VARCHAR, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "VARCHAR", new FullyQualifiedJavaType(String.class.getName())));
        // JDK 1.8 types
        typeMap.put(Types.TIME_WITH_TIMEZONE, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "TIME_WITH_TIMEZONE", new FullyQualifiedJavaType(OffsetTime.class.getName())));
        typeMap.put(Types.TIMESTAMP_WITH_TIMEZONE, new //$NON-NLS-1$
        JdbcTypeInformation(//$NON-NLS-1$
        "TIMESTAMP_WITH_TIMEZONE", new FullyQualifiedJavaType(OffsetDateTime.class.getName())));
    }

    @Override
    public void addConfigurationProperties(Properties properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<JdbcTypeInformation> calculateTypeInformation(IntrospectedColumn introspectedColumn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected JdbcTypeInformation overrideDefault(IntrospectedColumn column, JdbcTypeInformation defaultTypeInformation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected JdbcTypeInformation overrideBitType(IntrospectedColumn column, JdbcTypeInformation defaultTypeInformation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected JdbcTypeInformation overrideBigDecimalType(IntrospectedColumn column, JdbcTypeInformation defaultTypeInformation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setWarnings(List<String> warnings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setContext(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
