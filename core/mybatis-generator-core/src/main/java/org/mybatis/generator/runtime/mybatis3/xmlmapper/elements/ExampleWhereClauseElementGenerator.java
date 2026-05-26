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

import java.util.Optional;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.dom.xml.Attribute;
import org.mybatis.generator.api.dom.xml.TextElement;
import org.mybatis.generator.api.dom.xml.XmlElement;

public class ExampleWhereClauseElementGenerator extends AbstractXmlMapperElementGenerator {

    private final boolean isForUpdateByExample;

    public ExampleWhereClauseElementGenerator(Builder builder) {
        super(builder);
        this.isForUpdateByExample = builder.isForUpdateByExample;
    }

    @Override
    public Optional<XmlElement> generateElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private XmlElement getMiddleForEachElement(@Nullable IntrospectedColumn introspectedColumn) {
        StringBuilder sb = new StringBuilder();
        String criteriaAttribute;
        boolean typeHandled;
        String typeHandlerString;
        if (introspectedColumn == null) {
            //$NON-NLS-1$
            criteriaAttribute = "criteria.criteria";
            typeHandled = false;
            typeHandlerString = null;
        } else {
            sb.setLength(0);
            //$NON-NLS-1$
            sb.append("criteria.");
            sb.append(introspectedColumn.getJavaProperty());
            //$NON-NLS-1$
            sb.append("Criteria");
            criteriaAttribute = sb.toString();
            typeHandled = true;
            typeHandlerString = //$NON-NLS-1$
            introspectedColumn.getTypeHandler().map(th -> ",typeHandler=" + th).orElse(//$NON-NLS-1$
            "");
        }
        //$NON-NLS-1$
        XmlElement middleForEachElement = new XmlElement("foreach");
        middleForEachElement.addAttribute(new Attribute("collection", //$NON-NLS-1$
        criteriaAttribute));
        //$NON-NLS-1$ //$NON-NLS-2$
        middleForEachElement.addAttribute(new Attribute("item", "criterion"));
        //$NON-NLS-1$
        XmlElement chooseElement = new XmlElement("choose");
        middleForEachElement.addElement(chooseElement);
        //$NON-NLS-1$
        XmlElement when = new XmlElement("when");
        //$NON-NLS-1$ //$NON-NLS-2$
        when.addAttribute(new Attribute("test", "criterion.noValue"));
        //$NON-NLS-1$
        when.addElement(new TextElement("and ${criterion.condition}"));
        chooseElement.addElement(when);
        //$NON-NLS-1$
        when = new XmlElement("when");
        //$NON-NLS-1$ //$NON-NLS-2$
        when.addAttribute(new Attribute("test", "criterion.singleValue"));
        sb.setLength(0);
        //$NON-NLS-1$
        sb.append("and ${criterion.condition} #{criterion.value");
        if (typeHandled) {
            sb.append(typeHandlerString);
        }
        sb.append('}');
        when.addElement(new TextElement(sb.toString()));
        chooseElement.addElement(when);
        //$NON-NLS-1$
        when = new XmlElement("when");
        //$NON-NLS-1$ //$NON-NLS-2$
        when.addAttribute(new Attribute("test", "criterion.betweenValue"));
        sb.setLength(0);
        //$NON-NLS-1$
        sb.append("and ${criterion.condition} #{criterion.value");
        if (typeHandled) {
            sb.append(typeHandlerString);
        }
        //$NON-NLS-1$
        sb.append("} and #{criterion.secondValue");
        if (typeHandled) {
            sb.append(typeHandlerString);
        }
        sb.append('}');
        when.addElement(new TextElement(sb.toString()));
        chooseElement.addElement(when);
        //$NON-NLS-1$
        when = new XmlElement("when");
        //$NON-NLS-1$ //$NON-NLS-2$
        when.addAttribute(new Attribute("test", "criterion.listValue"));
        //$NON-NLS-1$
        when.addElement(new TextElement("and ${criterion.condition}"));
        //$NON-NLS-1$
        XmlElement innerForEach = new XmlElement("foreach");
        //$NON-NLS-1$ //$NON-NLS-2$
        innerForEach.addAttribute(new Attribute("collection", "criterion.value"));
        //$NON-NLS-1$ //$NON-NLS-2$
        innerForEach.addAttribute(new Attribute("item", "listItem"));
        //$NON-NLS-1$ //$NON-NLS-2$
        innerForEach.addAttribute(new Attribute("open", "("));
        //$NON-NLS-1$ //$NON-NLS-2$
        innerForEach.addAttribute(new Attribute("close", ")"));
        //$NON-NLS-1$ //$NON-NLS-2$
        innerForEach.addAttribute(new Attribute("separator", ","));
        sb.setLength(0);
        //$NON-NLS-1$
        sb.append("#{listItem");
        if (typeHandled) {
            sb.append(typeHandlerString);
        }
        sb.append('}');
        innerForEach.addElement(new TextElement(sb.toString()));
        when.addElement(innerForEach);
        chooseElement.addElement(when);
        return middleForEachElement;
    }

    @Override
    public boolean callPlugins(XmlElement element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean shouldGenerate() {
        if (isForUpdateByExample) {
            return introspectedTable.getRules().generateMyBatis3UpdateByExampleWhereClause();
        } else {
            return introspectedTable.getRules().generateSQLExampleWhereClause();
        }
    }

    public static class Builder extends AbstractGeneratorBuilder<Builder> {

        private boolean isForUpdateByExample;

        public Builder isForUpdateByExample(boolean isForUpdateByExample) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ExampleWhereClauseElementGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
