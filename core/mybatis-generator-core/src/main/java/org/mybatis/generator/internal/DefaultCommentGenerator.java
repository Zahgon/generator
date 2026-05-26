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
package org.mybatis.generator.internal;

import static org.mybatis.generator.internal.util.StringUtility.isTrue;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.Optional;
import java.util.Properties;
import java.util.Set;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.CommentGenerator;
import org.mybatis.generator.api.Indenter;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.IntrospectedTable;
import org.mybatis.generator.api.MyBatisGenerator;
import org.mybatis.generator.api.dom.java.Field;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.java.InnerClass;
import org.mybatis.generator.api.dom.java.InnerEnum;
import org.mybatis.generator.api.dom.java.InnerRecord;
import org.mybatis.generator.api.dom.java.Method;
import org.mybatis.generator.api.dom.java.TopLevelClass;
import org.mybatis.generator.api.dom.kotlin.KotlinFile;
import org.mybatis.generator.api.dom.xml.TextElement;
import org.mybatis.generator.api.dom.xml.XmlElement;
import org.mybatis.generator.config.MergeConstants;
import org.mybatis.generator.config.PropertyRegistry;

public class DefaultCommentGenerator implements CommentGenerator {

    private final Properties properties = new Properties();

    private boolean suppressDate;

    private boolean suppressAllComments;

    private boolean minimizeComments;

    @Nullable
    private Indenter indenter;

    /**
     * If suppressAllComments or minimizeComments is true, this option is ignored.
     */
    private boolean addRemarkComments;

    private final FullyQualifiedJavaType generatedImport = //$NON-NLS-1$
    new FullyQualifiedJavaType("jakarta.annotation.Generated");

    public DefaultCommentGenerator() {
        super();
        suppressDate = false;
        suppressAllComments = false;
        addRemarkComments = false;
        minimizeComments = false;
    }

    @Override
    public void addConfigurationProperties(Properties props) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setIndenter(Indenter indenter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a suitable comment to warn users that the element was generated and
     * when it was generated.
     *
     * @param xmlElement the XML element
     */
    @Override
    public void addComment(XmlElement xmlElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a formatted date string to include in the Javadoc tag and XML
     * comments. You may return null if you do not want the date in these
     * documentation elements.
     *
     * @return a string representing the current timestamp, or null
     */
    protected Optional<String> getDateString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addModelClassComment(TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addGeneralMethodAnnotation(Method method, IntrospectedTable introspectedTable, Set<FullyQualifiedJavaType> imports) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addGeneralMethodAnnotation(Method method, IntrospectedTable introspectedTable, IntrospectedColumn introspectedColumn, Set<FullyQualifiedJavaType> imports) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addFieldAnnotation(Field field, IntrospectedTable introspectedTable, Set<FullyQualifiedJavaType> imports) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addFieldAnnotation(Field field, IntrospectedTable introspectedTable, IntrospectedColumn introspectedColumn, Set<FullyQualifiedJavaType> imports) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addClassAnnotation(InnerClass innerClass, IntrospectedTable introspectedTable, Set<FullyQualifiedJavaType> imports) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addClassAnnotationAndMarkAsDoNotDelete(InnerClass innerClass, IntrospectedTable introspectedTable, Set<FullyQualifiedJavaType> imports) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addRecordAnnotation(InnerRecord innerRecord, IntrospectedTable introspectedTable, Set<FullyQualifiedJavaType> imports) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addEnumAnnotation(InnerEnum innerEnum, IntrospectedTable introspectedTable, Set<FullyQualifiedJavaType> imports) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getGeneratedAnnotation(String comment, boolean forceComment) {
        StringBuilder buffer = new StringBuilder();
        //$NON-NLS-1$
        buffer.append("@Generated(");
        if (forceComment || !minimizeComments) {
            //$NON-NLS-1$
            buffer.append("value=\"");
        } else {
            buffer.append('\"');
        }
        buffer.append(MyBatisGenerator.class.getName());
        buffer.append('\"');
        //$NON-NLS-1$
        getDateString().ifPresent(s -> buffer.append(String.format(", date=\"%s\"", s)));
        if (forceComment || !minimizeComments) {
            //$NON-NLS-1$
            buffer.append(String.format(", comments=\"%s\"", comment));
        }
        buffer.append(')');
        return buffer.toString();
    }

    @Override
    public void addFileComment(KotlinFile kotlinFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
