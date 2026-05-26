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
package org.mybatis.generator.runtime.mybatis3.javamapper.elements.annotated;

import static org.mybatis.generator.internal.util.StringUtility.escapeStringForJava;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.runtime.JavaMethodParts;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.DeleteByPrimaryKeyMethodGenerator;

public class AnnotatedDeleteByPrimaryKeyMethodGenerator extends DeleteByPrimaryKeyMethodGenerator {

    protected AnnotatedDeleteByPrimaryKeyMethodGenerator(AnnotatedBuilder builder) {
        super(builder);
    }

    @Override
    protected JavaMethodParts extraMethodParts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class AnnotatedBuilder extends DeleteByPrimaryKeyMethodGenerator.Builder {

        @Override
        protected AnnotatedBuilder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AnnotatedDeleteByPrimaryKeyMethodGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
