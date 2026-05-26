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

import static org.mybatis.generator.internal.util.StringUtility.removeLastEmptyLine;
import java.util.ArrayList;
import java.util.List;
import org.mybatis.generator.api.Indenter;
import org.mybatis.generator.api.dom.java.CompilationUnit;
import org.mybatis.generator.api.dom.java.InnerClass;
import org.mybatis.generator.api.dom.java.JavaDomUtils;
import org.mybatis.generator.internal.util.CustomCollectors;

public class InnerClassRenderer extends AbstractJavaRenderer {

    public InnerClassRenderer(Indenter indenter) {
        super(indenter);
    }

    public List<String> render(InnerClass innerClass, CompilationUnit compilationUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String renderFirstLine(InnerClass innerClass, CompilationUnit compilationUnit) {
        StringBuilder sb = new StringBuilder();
        sb.append(innerClass.getVisibility().getValue());
        if (innerClass.isAbstract()) {
            //$NON-NLS-1$
            sb.append("abstract ");
        }
        if (innerClass.isStatic()) {
            //$NON-NLS-1$
            sb.append("static ");
        }
        if (innerClass.isFinal()) {
            //$NON-NLS-1$
            sb.append("final ");
        }
        //$NON-NLS-1$
        sb.append("class ");
        sb.append(innerClass.getType().getShortName());
        sb.append(renderTypeParameters(innerClass.getTypeParameters(), compilationUnit));
        sb.append(renderSuperClass(innerClass, compilationUnit));
        sb.append(renderSuperInterfaces(innerClass, compilationUnit));
        //$NON-NLS-1$
        sb.append(" {");
        return sb.toString();
    }

    private String renderSuperClass(InnerClass innerClass, CompilationUnit compilationUnit) {
        return innerClass.getSuperClass().map(//$NON-NLS-1$
        sc -> " extends " + JavaDomUtils.calculateTypeName(compilationUnit, sc)).orElse(//$NON-NLS-1$
        "");
    }

    // should return an empty string if no super interfaces
    private String renderSuperInterfaces(InnerClass innerClass, CompilationUnit compilationUnit) {
        return innerClass.getSuperInterfaceTypes().stream().map(tp -> JavaDomUtils.calculateTypeName(compilationUnit, tp)).collect(//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
        CustomCollectors.joining(", ", " implements ", ""));
    }
}
