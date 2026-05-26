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
package org.mybatis.generator.runtime.mybatis3.javamapper;

import java.util.List;
import org.mybatis.generator.api.dom.java.CompilationUnit;
import org.mybatis.generator.api.dom.java.Interface;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.annotated.AnnotatedCountByExampleMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.annotated.AnnotatedDeleteByExampleMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.annotated.AnnotatedDeleteByPrimaryKeyMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.annotated.AnnotatedInsertMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.annotated.AnnotatedInsertSelectiveMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.annotated.AnnotatedSelectByExampleWithBLOBsMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.annotated.AnnotatedSelectByExampleWithoutBLOBsMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.annotated.AnnotatedSelectByPrimaryKeyMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.annotated.AnnotatedUpdateByExampleSelectiveMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.annotated.AnnotatedUpdateByExampleWithBLOBsMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.annotated.AnnotatedUpdateByExampleWithoutBLOBsMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.annotated.AnnotatedUpdateByPrimaryKeySelectiveMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.annotated.AnnotatedUpdateByPrimaryKeyWithBLOBsMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.annotated.AnnotatedUpdateByPrimaryKeyWithoutBLOBsMethodGenerator;

public class AnnotatedMapperGenerator extends JavaMapperGenerator {

    public AnnotatedMapperGenerator(Builder builder) {
        super(builder);
    }

    @Override
    protected void addCountByExampleMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void addDeleteByExampleMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void addDeleteByPrimaryKeyMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void addInsertMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void addInsertSelectiveMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void addSelectByExampleWithBLOBsMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void addSelectByExampleWithoutBLOBsMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void addSelectByPrimaryKeyMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void addUpdateByExampleSelectiveMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void addUpdateByExampleWithBLOBsMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void addUpdateByExampleWithoutBLOBsMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void addUpdateByPrimaryKeySelectiveMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void addUpdateByPrimaryKeyWithBLOBsMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void addUpdateByPrimaryKeyWithoutBLOBsMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<CompilationUnit> getExtraCompilationUnits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends JavaMapperGenerator.Builder {

        @Override
        protected Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AnnotatedMapperGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
