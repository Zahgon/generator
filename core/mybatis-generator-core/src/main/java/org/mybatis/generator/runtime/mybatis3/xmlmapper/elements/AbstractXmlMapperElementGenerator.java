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
package org.mybatis.generator.runtime.mybatis3.xmlmapper.elements;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.xml.Attribute;
import org.mybatis.generator.api.dom.xml.TextElement;
import org.mybatis.generator.api.dom.xml.XmlElement;
import org.mybatis.generator.config.GeneratedKey;
import org.mybatis.generator.runtime.AbstractXmlElementGenerator;
import org.mybatis.generator.runtime.mybatis3.ListUtilities;
import org.mybatis.generator.runtime.mybatis3.MyBatis3FormattingUtilities;

public abstract class AbstractXmlMapperElementGenerator extends AbstractXmlElementGenerator {

    protected AbstractXmlMapperElementGenerator(AbstractGeneratorBuilder<?> builder) {
        super(builder);
    }

    /**
     * This method should return an XmlElement for the select key used to
     * automatically generate keys.
     *
     * @param introspectedColumn
     *            the column related to the select key statement
     * @param generatedKey
     *            the generated key for the current table
     *
     * @return the selectKey element
     */
    protected XmlElement getSelectKey(IntrospectedColumn introspectedColumn, GeneratedKey generatedKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected XmlElement getBaseColumnListElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected XmlElement getBlobColumnListElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected XmlElement getExampleIncludeElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected XmlElement getUpdateByExampleIncludeElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<TextElement> buildSelectList(List<IntrospectedColumn> columns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<TextElement> buildSelectList(String initial, List<IntrospectedColumn> columns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<TextElement> buildPrimaryKeyWhereClause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected XmlElement buildInitialInsert(String statementId, FullyQualifiedJavaType parameterType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected enum ResultElementType {

        //$NON-NLS-1$
        ID("id"),
        //$NON-NLS-1$
        RESULT("result");

        private final String value;

        ResultElementType(String value) {
            this.value = value;
        }
    }

    protected List<XmlElement> buildResultMapItems(ResultElementType elementType, List<IntrospectedColumn> columns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected XmlElement buildConstructorElement(boolean includeBlobColumns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Attribute buildColumnAttribute(IntrospectedColumn introspectedColumn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected XmlElement buildUpdateByExampleElement(String statementId, List<IntrospectedColumn> columns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected XmlElement buildUpdateByPrimaryKeyElement(String statementId, String parameterType, List<IntrospectedColumn> columns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected XmlElement generateSelectByExample(boolean forBlobs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
