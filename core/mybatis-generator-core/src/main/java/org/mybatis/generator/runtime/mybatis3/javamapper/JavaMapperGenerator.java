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

import static org.mybatis.generator.internal.util.messages.Messages.getString;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.mybatis.generator.api.dom.java.CompilationUnit;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.java.Interface;
import org.mybatis.generator.api.dom.java.JavaVisibility;
import org.mybatis.generator.codegen.AbstractJavaGenerator;
import org.mybatis.generator.runtime.common.RootClassAndInterfaceUtility;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.CountByExampleMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.DeleteByExampleMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.DeleteByPrimaryKeyMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.InsertMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.InsertSelectiveMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.SelectByExampleWithBLOBsMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.SelectByExampleWithoutBLOBsMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.SelectByPrimaryKeyMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.UpdateByExampleSelectiveMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.UpdateByExampleWithBLOBsMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.UpdateByExampleWithoutBLOBsMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.UpdateByPrimaryKeySelectiveMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.UpdateByPrimaryKeyWithBLOBsMethodGenerator;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.UpdateByPrimaryKeyWithoutBLOBsMethodGenerator;

public class JavaMapperGenerator extends AbstractJavaGenerator {

    public JavaMapperGenerator(Builder builder) {
        super(builder);
    }

    @Override
    public List<CompilationUnit> getCompilationUnits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addCountByExampleMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addDeleteByExampleMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addDeleteByPrimaryKeyMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addInsertMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addInsertSelectiveMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addSelectByExampleWithBLOBsMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addSelectByExampleWithoutBLOBsMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addSelectByPrimaryKeyMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUpdateByExampleSelectiveMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUpdateByExampleWithBLOBsMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUpdateByExampleWithoutBLOBsMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUpdateByPrimaryKeySelectiveMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUpdateByPrimaryKeyWithBLOBsMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUpdateByPrimaryKeyWithoutBLOBsMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<CompilationUnit> getExtraCompilationUnits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends AbstractJavaGeneratorBuilder<Builder> {

        @Override
        protected Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public JavaMapperGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
