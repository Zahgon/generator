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
package org.mybatis.generator.runtime.mybatis3.xmlmapper;

import static org.mybatis.generator.internal.util.messages.Messages.getString;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.FullyQualifiedTable;
import org.mybatis.generator.api.dom.xml.Attribute;
import org.mybatis.generator.api.dom.xml.Document;
import org.mybatis.generator.api.dom.xml.XmlElement;
import org.mybatis.generator.codegen.AbstractXmlGenerator;
import org.mybatis.generator.codegen.XmlConstants;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.elements.BaseColumnListElementGenerator;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.elements.BlobColumnListElementGenerator;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.elements.CountByExampleElementGenerator;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.elements.DeleteByExampleElementGenerator;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.elements.DeleteByPrimaryKeyElementGenerator;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.elements.ExampleWhereClauseElementGenerator;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.elements.InsertElementGenerator;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.elements.InsertSelectiveElementGenerator;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.elements.ResultMapWithBLOBsElementGenerator;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.elements.ResultMapWithoutBLOBsElementGenerator;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.elements.SelectByExampleWithBLOBsElementGenerator;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.elements.SelectByExampleWithoutBLOBsElementGenerator;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.elements.SelectByPrimaryKeyElementGenerator;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.elements.UpdateByExampleSelectiveElementGenerator;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.elements.UpdateByExampleWithBLOBsElementGenerator;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.elements.UpdateByExampleWithoutBLOBsElementGenerator;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.elements.UpdateByPrimaryKeySelectiveElementGenerator;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.elements.UpdateByPrimaryKeyWithBLOBsElementGenerator;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.elements.UpdateByPrimaryKeyWithoutBLOBsElementGenerator;

public class XMLMapperGenerator extends AbstractXmlGenerator {

    protected XMLMapperGenerator(Builder builder) {
        super(builder);
    }

    protected XmlElement getSqlMapElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addResultMapWithoutBLOBsElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addResultMapWithBLOBsElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addExampleWhereClauseElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addMyBatis3UpdateByExampleWhereClauseElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addBaseColumnListElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addBlobColumnListElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addSelectByExampleWithoutBLOBsElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addSelectByExampleWithBLOBsElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addSelectByPrimaryKeyElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addDeleteByExampleElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addDeleteByPrimaryKeyElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addInsertElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addInsertSelectiveElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addCountByExampleElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUpdateByExampleSelectiveElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUpdateByExampleWithBLOBsElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUpdateByExampleWithoutBLOBsElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUpdateByPrimaryKeySelectiveElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUpdateByPrimaryKeyWithBLOBsElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUpdateByPrimaryKeyWithoutBLOBsElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Document getDocument() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends AbstractXmlGeneratorBuilder<Builder> {

        @Override
        protected Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AbstractXmlGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
