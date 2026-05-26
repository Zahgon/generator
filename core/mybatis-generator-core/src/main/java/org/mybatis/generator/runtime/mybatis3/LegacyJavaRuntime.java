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
package org.mybatis.generator.runtime.mybatis3;

import org.mybatis.generator.api.AbstractRuntime;
import org.mybatis.generator.config.ClientGeneratorConfiguration;
import org.mybatis.generator.config.PropertyRegistry;
import org.mybatis.generator.internal.util.StringUtility;
import org.mybatis.generator.runtime.common.RecordModelGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.AnnotatedMapperGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.JavaMapperGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.MixedMapperGenerator;
import org.mybatis.generator.runtime.mybatis3.model.BaseRecordGenerator;
import org.mybatis.generator.runtime.mybatis3.model.ExampleGenerator;
import org.mybatis.generator.runtime.mybatis3.model.PrimaryKeyGenerator;
import org.mybatis.generator.runtime.mybatis3.model.RecordWithBLOBsGenerator;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.MixedXmlMapperGenerator;
import org.mybatis.generator.runtime.mybatis3.xmlmapper.XMLMapperGenerator;

/**
 * Runtime for generating MyBatis3 artifacts.
 *
 * @author Jeff Butler
 */
public class LegacyJavaRuntime extends AbstractRuntime {

    protected LegacyJavaRuntime(Builder builder) {
        super(builder);
        calculateGenerators();
    }

    private void calculateGenerators() {
        calculateJavaModelGenerators();
        calculateClientGenerator();
        calculateXmlMapperGenerator();
    }

    protected void calculateXmlMapperGenerator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void calculateClientGenerator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void calculateClientGenerator(ClientGeneratorConfiguration clientGeneratorConfiguration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void calculateJavaModelGenerators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getExampleProject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends AbstractRuntimeBuilder<Builder> {

        @Override
        protected Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public LegacyJavaRuntime build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
