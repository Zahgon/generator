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

import org.mybatis.generator.api.dom.xml.XmlElement;

public class MixedXmlMapperGenerator extends XMLMapperGenerator {

    protected MixedXmlMapperGenerator(Builder builder) {
        super(builder);
    }

    @Override
    protected void addSelectByPrimaryKeyElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void addDeleteByPrimaryKeyElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void addInsertElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void addUpdateByPrimaryKeyWithBLOBsElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void addUpdateByPrimaryKeyWithoutBLOBsElement(XmlElement parentElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends XMLMapperGenerator.Builder {

        @Override
        protected Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public MixedXmlMapperGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
