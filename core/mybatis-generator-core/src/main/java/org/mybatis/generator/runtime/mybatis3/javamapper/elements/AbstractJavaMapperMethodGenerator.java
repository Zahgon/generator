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
package org.mybatis.generator.runtime.mybatis3.javamapper.elements;

import static org.mybatis.generator.internal.util.StringUtility.escapeStringForJava;
import static org.mybatis.generator.runtime.mybatis3.MyBatis3FormattingUtilities.getEscapedColumnName;
import static org.mybatis.generator.runtime.mybatis3.MyBatis3FormattingUtilities.getParameterClause;
import static org.mybatis.generator.runtime.mybatis3.MyBatis3FormattingUtilities.getRenamedColumnNameForResultMap;
import static org.mybatis.generator.runtime.mybatis3.MyBatis3FormattingUtilities.getSelectListPhrase;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Stream;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.java.JavaVisibility;
import org.mybatis.generator.api.dom.java.Method;
import org.mybatis.generator.api.dom.java.Parameter;
import org.mybatis.generator.runtime.AbstractJavaInterfaceMethodGenerator;
import org.mybatis.generator.runtime.JavaMethodParts;
import org.mybatis.generator.runtime.mybatis3.ListUtilities;

public abstract class AbstractJavaMapperMethodGenerator extends AbstractJavaInterfaceMethodGenerator {

    protected AbstractJavaMapperMethodGenerator(AbstractGeneratorBuilder<?> builder) {
        super(builder);
    }

    protected Set<FullyQualifiedJavaType> getAnnotatedResultImports(IntrospectedColumn introspectedColumn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static String getResultAnnotation(IntrospectedColumn introspectedColumn, boolean idColumn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static String getArgAnnotation(IntrospectedColumn introspectedColumn, boolean idColumn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String finishAnnotation(StringBuilder sb, IntrospectedColumn introspectedColumn, boolean idColumn) {
        introspectedColumn.getTypeHandler().map(FullyQualifiedJavaType::new).ifPresent(th -> {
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
        sb.append(')');
        return sb.toString();
    }

    protected Set<FullyQualifiedJavaType> getAnnotatedSelectImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<String> buildByPrimaryKeyWhereClause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<String> buildUpdateByPrimaryKeyAnnotations(List<IntrospectedColumn> columnList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addPrimaryKeyMethodParameters(boolean isSimple, Method method, Set<FullyQualifiedJavaType> importedTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Method buildBasicUpdateByExampleMethod(String statementId, FullyQualifiedJavaType parameterType, Set<FullyQualifiedJavaType> importedTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<String> getAnnotatedResultAnnotations(boolean includeBlobColumns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<String> buildResultsAnnotation(boolean includeBlobColumns) {
        LinkedList<String> annotations = new LinkedList<>();
        //$NON-NLS-1$
        annotations.add("@Results({");
        annotations.addAll(introspectedTable.getPrimaryKeyColumns().stream().map(c -> getResultAnnotation(c, true)).map(//$NON-NLS-1$
        s -> indenter.javaIndent(1) + s + ",").toList());
        annotations.addAll((includeBlobColumns ? introspectedTable.getNonPrimaryKeyColumns() : introspectedTable.getBaseColumns()).stream().map(c -> getResultAnnotation(c, false)).map(//$NON-NLS-1$
        s -> indenter.javaIndent(1) + s + ",").toList());
        // remove comma from last element...
        String lastAnnotation = annotations.removeLast();
        lastAnnotation = lastAnnotation.substring(0, lastAnnotation.length() - 1);
        annotations.add(lastAnnotation);
        //$NON-NLS-1$
        annotations.add("})");
        return annotations;
    }

    private List<String> buildArgAnnotations(boolean includeBlobColumns) {
        Stream<String> pk = introspectedTable.getPrimaryKeyColumns().stream().map(c -> getArgAnnotation(c, true));
        Stream<String> nonPk = (includeBlobColumns ? introspectedTable.getNonPrimaryKeyColumns() : introspectedTable.getBaseColumns()).stream().map(c -> getArgAnnotation(c, false));
        return Stream.of(pk, nonPk).flatMap(Function.identity()).toList();
    }

    protected Method buildBasicUpdateByPrimaryKeyMethod(String statementId, FullyQualifiedJavaType parameterType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<String> buildInitialSelectAnnotationStrings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected JavaMethodParts extraMethodParts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
