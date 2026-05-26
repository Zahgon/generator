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

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.CommentGenerator;
import org.mybatis.generator.api.Indenter;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.IntrospectedTable;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.java.Method;
import org.mybatis.generator.api.dom.java.Parameter;
import org.mybatis.generator.internal.util.JavaBeansUtil;
import org.mybatis.generator.internal.util.StringUtility;
import org.mybatis.generator.runtime.JavaMethodAndImports;
import org.mybatis.generator.runtime.JavaMethodParts;
import org.mybatis.generator.runtime.mybatis3.ListUtilities;

public class FragmentGenerator {

    private final IntrospectedTable introspectedTable;

    private final String resultMapId;

    private final String tableFieldName;

    protected final boolean useSnakeCase;

    private final FullyQualifiedJavaType recordType;

    private final CommentGenerator commentGenerator;

    private final Indenter indenter;

    private FragmentGenerator(Builder builder) {
        this.introspectedTable = Objects.requireNonNull(builder.introspectedTable);
        this.resultMapId = Objects.requireNonNull(builder.resultMapId);
        tableFieldName = Objects.requireNonNull(builder.tableFieldName);
        useSnakeCase = builder.useSnakeCase;
        recordType = Objects.requireNonNull(builder.recordType);
        commentGenerator = Objects.requireNonNull(builder.commentGenerator);
        indenter = Objects.requireNonNull(builder.indenter);
    }

    public String calculateFieldName(String tableFieldName, IntrospectedColumn column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSelectList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JavaMethodParts getPrimaryKeyWhereClauseAndParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getPrimaryKeyWhereClauseForUpdate(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JavaMethodParts getAnnotatedConstructorArgs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JavaMethodParts getAnnotatedResults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getArgAnnotation(Set<FullyQualifiedJavaType> imports, IntrospectedColumn introspectedColumn, boolean idColumn) {
        imports.add(introspectedColumn.getFullyQualifiedJavaType());
        return //$NON-NLS-1$
        "@Arg(column=\"" + introspectedColumn.getActualColumnName() + //$NON-NLS-1$
        "\", javaType=" + introspectedColumn.getFullyQualifiedJavaType().getShortName() + //$NON-NLS-1$
        ".class" + generateAdditionalItems(imports, introspectedColumn, idColumn) + //$NON-NLS-1$
        ')';
    }

    private String getResultAnnotation(Set<FullyQualifiedJavaType> imports, IntrospectedColumn introspectedColumn, boolean idColumn) {
        return //$NON-NLS-1$
        "@Result(column=\"" + introspectedColumn.getActualColumnName() + //$NON-NLS-1$
        "\", property=\"" + introspectedColumn.getJavaProperty() + '\"' + generateAdditionalItems(imports, introspectedColumn, idColumn) + //$NON-NLS-1$
        ')';
    }

    private String generateAdditionalItems(Set<FullyQualifiedJavaType> imports, IntrospectedColumn introspectedColumn, boolean idColumn) {
        StringBuilder sb = new StringBuilder();
        introspectedColumn.getTypeHandler().map(FullyQualifiedJavaType::new).ifPresent(th -> {
            imports.add(th);
            //$NON-NLS-1$
            sb.append(", typeHandler=");
            sb.append(th.getShortName());
            //$NON-NLS-1$
            sb.append(".class");
        });
        //$NON-NLS-1$
        sb.append(", jdbcType=JdbcType.");
        sb.append(introspectedColumn.getJdbcTypeName());
        if (idColumn) {
            //$NON-NLS-1$
            sb.append(", id=true");
        }
        return sb.toString();
    }

    public List<String> getSetEqualLinesForUpdateStatement(List<IntrospectedColumn> columnList, String firstLinePrefix, String subsequentLinePrefix, boolean terminate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getSetEqualWhenPresentLinesForUpdateStatement(List<IntrospectedColumn> columnList, String firstLinePrefix, String subsequentLinePrefix, boolean terminate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<String> getSetLinesForUpdateStatement(List<IntrospectedColumn> columnList, String firstLinePrefix, String subsequentLinePrefix, boolean terminate, String fragment) {
        List<String> lines = new ArrayList<>();
        List<IntrospectedColumn> columns = ListUtilities.filterColumnsForUpdate(columnList);
        Iterator<IntrospectedColumn> iter = columns.iterator();
        boolean first = true;
        while (iter.hasNext()) {
            IntrospectedColumn column = iter.next();
            String fieldName = calculateFieldName(tableFieldName, column);
            String methodName = JavaBeansUtil.getCallingGetterMethodName(column);
            String start;
            if (first) {
                start = firstLinePrefix;
                first = false;
            } else {
                start = subsequentLinePrefix;
            }
            String line = start + //$NON-NLS-1$
            ".set(" + fieldName + //$NON-NLS-1$
            ")." + fragment + //$NON-NLS-1$
            "(row::" + methodName + //$NON-NLS-1$
            ")";
            if (terminate && !iter.hasNext()) {
                //$NON-NLS-1$
                line += ";";
            }
            lines.add(line);
        }
        return lines;
    }

    public JavaMethodAndImports generateGeneralSelectMethod(boolean isDistinct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        @Nullable
        private IntrospectedTable introspectedTable;

        @Nullable
        private String resultMapId;

        @Nullable
        private String tableFieldName;

        private boolean useSnakeCase;

        @Nullable
        private FullyQualifiedJavaType recordType;

        @Nullable
        private CommentGenerator commentGenerator;

        @Nullable
        private Indenter indenter;

        public Builder withIntrospectedTable(IntrospectedTable introspectedTable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withResultMapId(String resultMapId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withTableFieldName(String tableFieldName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder useSnakeCase(boolean useSnakeCase) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withRecordType(FullyQualifiedJavaType recordType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withCommentGenerator(CommentGenerator commentGenerator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withIndenter(Indenter indenter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public FragmentGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
