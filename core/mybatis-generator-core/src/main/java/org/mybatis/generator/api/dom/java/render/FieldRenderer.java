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
package org.mybatis.generator.api.dom.java.render;

import java.util.ArrayList;
import java.util.List;
import org.mybatis.generator.api.dom.java.CompilationUnit;
import org.mybatis.generator.api.dom.java.Field;
import org.mybatis.generator.api.dom.java.JavaDomUtils;
import org.mybatis.generator.internal.util.CustomCollectors;

public class FieldRenderer {

    public List<String> render(Field field, CompilationUnit compilationUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String renderField(Field field, CompilationUnit compilationUnit) {
        StringBuilder sb = new StringBuilder();
        sb.append(field.getVisibility().getValue());
        if (field.isStatic()) {
            //$NON-NLS-1$
            sb.append("static ");
        }
        if (field.isFinal()) {
            //$NON-NLS-1$
            sb.append("final ");
        }
        if (field.isTransient()) {
            //$NON-NLS-1$
            sb.append("transient ");
        }
        if (field.isVolatile()) {
            //$NON-NLS-1$
            sb.append("volatile ");
        }
        sb.append(renderTypeAnnotations(field));
        sb.append(JavaDomUtils.calculateTypeName(compilationUnit, field.getType()));
        sb.append(' ');
        sb.append(field.getName());
        sb.append(renderInitializationString(field));
        sb.append(';');
        return sb.toString();
    }

    private String renderInitializationString(Field field) {
        return field.getInitializationString().map(//$NON-NLS-1$
        is -> " = " + is).orElse(//$NON-NLS-1$
        "");
    }

    // should return empty string if no annotations
    private String renderTypeAnnotations(Field field) {
        return field.getTypeAnnotations().stream().collect(//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
        CustomCollectors.joining(" ", "", " "));
    }
}
