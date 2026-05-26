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
package org.mybatis.generator.runtime.mybatis3.model;

import static org.mybatis.generator.internal.util.JavaBeansUtil.getGetterMethodName;
import static org.mybatis.generator.internal.util.messages.Messages.getString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mybatis.generator.api.FullyQualifiedTable;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.dom.java.CompilationUnit;
import org.mybatis.generator.api.dom.java.Field;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.java.InnerClass;
import org.mybatis.generator.api.dom.java.JavaVisibility;
import org.mybatis.generator.api.dom.java.Method;
import org.mybatis.generator.api.dom.java.Parameter;
import org.mybatis.generator.api.dom.java.TopLevelClass;
import org.mybatis.generator.codegen.AbstractJavaGenerator;
import org.mybatis.generator.runtime.mybatis3.MyBatis3FormattingUtilities;

public class ExampleGenerator extends AbstractJavaGenerator {

    public ExampleGenerator(Builder builder) {
        super(builder);
    }

    @Override
    public List<CompilationUnit> getCompilationUnits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private InnerClass getCriterionInnerClass(TopLevelClass topLevelClass) {
        //$NON-NLS-1$
        InnerClass answer = new InnerClass(new FullyQualifiedJavaType("Criterion"));
        answer.setVisibility(JavaVisibility.PUBLIC);
        answer.setStatic(true);
        commentGenerator.addClassAnnotation(answer, introspectedTable, topLevelClass.getImportedTypes());
        //$NON-NLS-1$
        Field field = new Field("condition", FullyQualifiedJavaType.getStringInstance());
        field.setVisibility(JavaVisibility.PRIVATE);
        answer.addField(field);
        answer.addMethod(getGetter(field));
        //$NON-NLS-1$
        field = new Field("value", FullyQualifiedJavaType.getObjectInstance());
        field.setVisibility(JavaVisibility.PRIVATE);
        answer.addField(field);
        answer.addMethod(getGetter(field));
        //$NON-NLS-1$
        field = new Field("secondValue", FullyQualifiedJavaType.getObjectInstance());
        field.setVisibility(JavaVisibility.PRIVATE);
        answer.addField(field);
        answer.addMethod(getGetter(field));
        //$NON-NLS-1$
        field = new Field("noValue", FullyQualifiedJavaType.getBooleanPrimitiveInstance());
        field.setVisibility(JavaVisibility.PRIVATE);
        answer.addField(field);
        answer.addMethod(getGetter(field));
        //$NON-NLS-1$
        field = new Field("singleValue", FullyQualifiedJavaType.getBooleanPrimitiveInstance());
        field.setVisibility(JavaVisibility.PRIVATE);
        answer.addField(field);
        answer.addMethod(getGetter(field));
        //$NON-NLS-1$
        field = new Field("betweenValue", FullyQualifiedJavaType.getBooleanPrimitiveInstance());
        field.setVisibility(JavaVisibility.PRIVATE);
        answer.addField(field);
        answer.addMethod(getGetter(field));
        //$NON-NLS-1$
        field = new Field("listValue", FullyQualifiedJavaType.getBooleanPrimitiveInstance());
        field.setVisibility(JavaVisibility.PRIVATE);
        answer.addField(field);
        answer.addMethod(getGetter(field));
        //$NON-NLS-1$
        field = new Field("typeHandler", FullyQualifiedJavaType.getStringInstance());
        field.setVisibility(JavaVisibility.PRIVATE);
        answer.addField(field);
        answer.addMethod(getGetter(field));
        //$NON-NLS-1$
        Method method = new Method("Criterion");
        method.setVisibility(JavaVisibility.PROTECTED);
        method.setConstructor(true);
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "condition"));
        //$NON-NLS-1$
        method.addBodyLine("super();");
        //$NON-NLS-1$
        method.addBodyLine("this.condition = condition;");
        //$NON-NLS-1$
        method.addBodyLine("this.typeHandler = null;");
        //$NON-NLS-1$
        method.addBodyLine("this.noValue = true;");
        answer.addMethod(method);
        //$NON-NLS-1$
        method = new Method("Criterion");
        method.setVisibility(JavaVisibility.PROTECTED);
        method.setConstructor(true);
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "condition"));
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getObjectInstance(), "value"));
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "typeHandler"));
        //$NON-NLS-1$
        method.addBodyLine("super();");
        //$NON-NLS-1$
        method.addBodyLine("this.condition = condition;");
        //$NON-NLS-1$
        method.addBodyLine("this.value = value;");
        //$NON-NLS-1$
        method.addBodyLine("this.typeHandler = typeHandler;");
        //$NON-NLS-1$
        method.addBodyLine("if (value instanceof List<?>) {");
        //$NON-NLS-1$
        method.addBodyLine("this.listValue = true;");
        //$NON-NLS-1$
        method.addBodyLine("} else {");
        //$NON-NLS-1$
        method.addBodyLine("this.singleValue = true;");
        //$NON-NLS-1$
        method.addBodyLine("}");
        answer.addMethod(method);
        method = createCriterionConstructor();
        //$NON-NLS-1$
        method.addBodyLine("this(condition, value, null);");
        answer.addMethod(method);
        method = createCriterionConstructor();
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getObjectInstance(), "secondValue"));
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "typeHandler"));
        //$NON-NLS-1$
        method.addBodyLine("super();");
        //$NON-NLS-1$
        method.addBodyLine("this.condition = condition;");
        //$NON-NLS-1$
        method.addBodyLine("this.value = value;");
        //$NON-NLS-1$
        method.addBodyLine("this.secondValue = secondValue;");
        //$NON-NLS-1$
        method.addBodyLine("this.typeHandler = typeHandler;");
        //$NON-NLS-1$
        method.addBodyLine("this.betweenValue = true;");
        answer.addMethod(method);
        method = createCriterionConstructor();
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getObjectInstance(), "secondValue"));
        //$NON-NLS-1$
        method.addBodyLine("this(condition, value, secondValue, null);");
        answer.addMethod(method);
        return answer;
    }

    private Method getGetter(Field field) {
        Method method = new Method(getGetterMethodName(field.getName(), field.getType()));
        method.setReturnType(field.getType());
        method.setVisibility(JavaVisibility.PUBLIC);
        //$NON-NLS-1$
        String s = "return " + field.getName() + ';';
        method.addBodyLine(s);
        return method;
    }

    private Method createCriterionConstructor() {
        //$NON-NLS-1$
        Method method = new Method("Criterion");
        method.setVisibility(JavaVisibility.PROTECTED);
        method.setConstructor(true);
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "condition"));
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getObjectInstance(), "value"));
        return method;
    }

    private InnerClass getCriteriaInnerClass(TopLevelClass topLevelClass) {
        InnerClass answer = new InnerClass(FullyQualifiedJavaType.getCriteriaInstance());
        answer.setVisibility(JavaVisibility.PUBLIC);
        answer.setStatic(true);
        answer.setSuperClass(FullyQualifiedJavaType.getGeneratedCriteriaInstance());
        commentGenerator.addClassAnnotationAndMarkAsDoNotDelete(answer, introspectedTable, topLevelClass.getImportedTypes());
        //$NON-NLS-1$
        Method method = new Method("Criteria");
        method.setVisibility(JavaVisibility.PROTECTED);
        method.setConstructor(true);
        //$NON-NLS-1$
        method.addBodyLine("super();");
        answer.addMethod(method);
        return answer;
    }

    private InnerClass getGeneratedCriteriaInnerClass(TopLevelClass topLevelClass) {
        InnerClass answer = new InnerClass(FullyQualifiedJavaType.getGeneratedCriteriaInstance());
        answer.setVisibility(JavaVisibility.PROTECTED);
        answer.setStatic(true);
        answer.setAbstract(true);
        commentGenerator.addClassAnnotation(answer, introspectedTable, topLevelClass.getImportedTypes());
        //$NON-NLS-1$
        Method method = new Method("GeneratedCriteria");
        method.setVisibility(JavaVisibility.PROTECTED);
        method.setConstructor(true);
        //$NON-NLS-1$
        method.addBodyLine("super();");
        //$NON-NLS-1$
        method.addBodyLine("criteria = new ArrayList<>();");
        answer.addMethod(method);
        List<String> criteriaLists = new ArrayList<>();
        //$NON-NLS-1$
        criteriaLists.add("criteria");
        for (IntrospectedColumn introspectedColumn : introspectedTable.getNonBLOBColumns()) {
            if (introspectedColumn.getTypeHandler().isPresent()) {
                String name = addTypeHandledObjectsAndMethods(introspectedColumn, method, answer);
                criteriaLists.add(name);
            }
        }
        // now generate the isValid method
        //$NON-NLS-1$
        method = new Method("isValid");
        method.setVisibility(JavaVisibility.PUBLIC);
        method.setReturnType(FullyQualifiedJavaType.getBooleanPrimitiveInstance());
        StringBuilder sb = new StringBuilder();
        Iterator<String> strIter = criteriaLists.iterator();
        //$NON-NLS-1$
        sb.append("return ");
        sb.append(strIter.next());
        //$NON-NLS-1$
        sb.append(".size() > 0");
        if (!strIter.hasNext()) {
            sb.append(';');
        }
        method.addBodyLine(sb.toString());
        while (strIter.hasNext()) {
            sb.setLength(0);
            sb.append(indenter.javaIndent(1));
            //$NON-NLS-1$
            sb.append("|| ");
            sb.append(strIter.next());
            //$NON-NLS-1$
            sb.append(".size() > 0");
            if (!strIter.hasNext()) {
                sb.append(';');
            }
            method.addBodyLine(sb.toString());
        }
        answer.addMethod(method);
        // now generate the getAllCriteria method
        if (criteriaLists.size() > 1) {
            Field field = new //$NON-NLS-1$
            Field(//$NON-NLS-1$
            "allCriteria", //$NON-NLS-1$
            new FullyQualifiedJavaType("List<Criterion>"));
            field.setVisibility(JavaVisibility.PROTECTED);
            answer.addField(field);
        }
        //$NON-NLS-1$
        method = new Method("getAllCriteria");
        method.setVisibility(JavaVisibility.PUBLIC);
        //$NON-NLS-1$
        method.setReturnType(new FullyQualifiedJavaType("List<Criterion>"));
        if (criteriaLists.size() < 2) {
            //$NON-NLS-1$
            method.addBodyLine("return criteria;");
        } else {
            //$NON-NLS-1$
            method.addBodyLine("if (allCriteria == null) {");
            //$NON-NLS-1$
            method.addBodyLine("allCriteria = new ArrayList<>();");
            strIter = criteriaLists.iterator();
            while (strIter.hasNext()) {
                //$NON-NLS-1$
                method.addBodyLine(String.format("allCriteria.addAll(%s);", strIter.next()));
            }
            //$NON-NLS-1$
            method.addBodyLine("}");
            //$NON-NLS-1$
            method.addBodyLine("return allCriteria;");
        }
        answer.addMethod(method);
        // now we need to generate the methods that will be used in the SqlMap
        // to generate the dynamic where clause
        topLevelClass.addImportedType(FullyQualifiedJavaType.getNewListInstance());
        topLevelClass.addImportedType(FullyQualifiedJavaType.getNewArrayListInstance());
        FullyQualifiedJavaType listOfCriterion = //$NON-NLS-1$
        new FullyQualifiedJavaType("java.util.List<Criterion>");
        //$NON-NLS-1$
        Field field = new Field("criteria", listOfCriterion);
        field.setVisibility(JavaVisibility.PROTECTED);
        answer.addField(field);
        method = new Method(getGetterMethodName(field.getName(), field.getType()));
        method.setVisibility(JavaVisibility.PUBLIC);
        method.setReturnType(field.getType());
        //$NON-NLS-1$
        method.addBodyLine("return criteria;");
        answer.addMethod(method);
        // now add the methods for simplifying the individual field set methods
        //$NON-NLS-1$
        method = new Method("addCriterion");
        method.setVisibility(JavaVisibility.PROTECTED);
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "condition"));
        //$NON-NLS-1$
        method.addBodyLine("if (condition == null) {");
        //$NON-NLS-1$
        method.addBodyLine("throw new RuntimeException(\"Value for condition cannot be null\");");
        //$NON-NLS-1$
        method.addBodyLine("}");
        //$NON-NLS-1$
        method.addBodyLine("criteria.add(new Criterion(condition));");
        if (criteriaLists.size() > 1) {
            //$NON-NLS-1$
            method.addBodyLine("allCriteria = null;");
        }
        answer.addMethod(method);
        //$NON-NLS-1$
        method = new Method("addCriterion");
        method.setVisibility(JavaVisibility.PROTECTED);
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "condition"));
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getObjectInstance(), "value"));
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "property"));
        //$NON-NLS-1$
        method.addBodyLine("if (value == null) {");
        method.addBodyLine(//$NON-NLS-1$
        "throw new RuntimeException(\"Value for \" + property + \" cannot be null\");");
        //$NON-NLS-1$
        method.addBodyLine("}");
        //$NON-NLS-1$
        method.addBodyLine("criteria.add(new Criterion(condition, value));");
        if (criteriaLists.size() > 1) {
            //$NON-NLS-1$
            method.addBodyLine("allCriteria = null;");
        }
        answer.addMethod(method);
        //$NON-NLS-1$
        method = new Method("addCriterion");
        method.setVisibility(JavaVisibility.PROTECTED);
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "condition"));
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getObjectInstance(), "value1"));
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getObjectInstance(), "value2"));
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "property"));
        //$NON-NLS-1$
        method.addBodyLine("if (value1 == null || value2 == null) {");
        method.addBodyLine(//$NON-NLS-1$
        "throw new RuntimeException(\"Between values for \" + property + \" cannot be null\");");
        //$NON-NLS-1$
        method.addBodyLine("}");
        //$NON-NLS-1$
        method.addBodyLine("criteria.add(new Criterion(condition, value1, value2));");
        if (criteriaLists.size() > 1) {
            //$NON-NLS-1$
            method.addBodyLine("allCriteria = null;");
        }
        answer.addMethod(method);
        FullyQualifiedJavaType listOfDates = //$NON-NLS-1$
        new FullyQualifiedJavaType("java.util.List<java.util.Date>");
        if (introspectedTable.hasJDBCDateColumns()) {
            topLevelClass.addImportedType(FullyQualifiedJavaType.getDateInstance());
            topLevelClass.addImportedType(FullyQualifiedJavaType.getNewIteratorInstance());
            //$NON-NLS-1$
            method = new Method("addCriterionForJDBCDate");
            method.setVisibility(JavaVisibility.PROTECTED);
            //$NON-NLS-1$
            method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "condition"));
            //$NON-NLS-1$
            method.addParameter(new Parameter(FullyQualifiedJavaType.getDateInstance(), "value"));
            //$NON-NLS-1$
            method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "property"));
            //$NON-NLS-1$
            method.addBodyLine("if (value == null) {");
            method.addBodyLine(//$NON-NLS-1$
            "throw new RuntimeException(\"Value for \" + property + \" cannot be null\");");
            //$NON-NLS-1$
            method.addBodyLine("}");
            method.addBodyLine(//$NON-NLS-1$
            "addCriterion(condition, new java.sql.Date(value.getTime()), property);");
            answer.addMethod(method);
            //$NON-NLS-1$
            method = new Method("addCriterionForJDBCDate");
            method.setVisibility(JavaVisibility.PROTECTED);
            //$NON-NLS-1$
            method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "condition"));
            //$NON-NLS-1$
            method.addParameter(new Parameter(listOfDates, "values"));
            //$NON-NLS-1$
            method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "property"));
            //$NON-NLS-1$
            method.addBodyLine("if (values == null || values.size() == 0) {");
            method.addBodyLine(//$NON-NLS-1$
            "throw new RuntimeException(\"Value list for \" + property + \"" + //$NON-NLS-1$
            " cannot be null or empty\");");
            //$NON-NLS-1$
            method.addBodyLine("}");
            //$NON-NLS-1$
            method.addBodyLine("List<java.sql.Date> dateList = new ArrayList<>();");
            //$NON-NLS-1$
            method.addBodyLine("Iterator<Date> iter = values.iterator();");
            //$NON-NLS-1$
            method.addBodyLine("while (iter.hasNext()) {");
            //$NON-NLS-1$
            method.addBodyLine("dateList.add(new java.sql.Date(iter.next().getTime()));");
            //$NON-NLS-1$
            method.addBodyLine("}");
            //$NON-NLS-1$
            method.addBodyLine("addCriterion(condition, dateList, property);");
            answer.addMethod(method);
            //$NON-NLS-1$
            method = new Method("addCriterionForJDBCDate");
            method.setVisibility(JavaVisibility.PROTECTED);
            //$NON-NLS-1$
            method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "condition"));
            //$NON-NLS-1$
            method.addParameter(new Parameter(FullyQualifiedJavaType.getDateInstance(), "value1"));
            //$NON-NLS-1$
            method.addParameter(new Parameter(FullyQualifiedJavaType.getDateInstance(), "value2"));
            //$NON-NLS-1$
            method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "property"));
            //$NON-NLS-1$
            method.addBodyLine("if (value1 == null || value2 == null) {");
            method.addBodyLine(//$NON-NLS-1$
            "throw new RuntimeException(\"Between values for \" + property + \"" + //$NON-NLS-1$
            " cannot be null\");");
            //$NON-NLS-1$
            method.addBodyLine("}");
            method.addBodyLine(//$NON-NLS-1$
            "addCriterion(condition, new java.sql.Date(value1.getTime())," + //$NON-NLS-1$
            " new java.sql.Date(value2.getTime()), property);");
            answer.addMethod(method);
        }
        if (introspectedTable.hasJDBCTimeColumns()) {
            topLevelClass.addImportedType(FullyQualifiedJavaType.getDateInstance());
            topLevelClass.addImportedType(FullyQualifiedJavaType.getNewIteratorInstance());
            //$NON-NLS-1$
            method = new Method("addCriterionForJDBCTime");
            method.setVisibility(JavaVisibility.PROTECTED);
            //$NON-NLS-1$
            method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "condition"));
            //$NON-NLS-1$
            method.addParameter(new Parameter(FullyQualifiedJavaType.getDateInstance(), "value"));
            //$NON-NLS-1$
            method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "property"));
            //$NON-NLS-1$
            method.addBodyLine("if (value == null) {");
            method.addBodyLine(//$NON-NLS-1$
            "throw new RuntimeException(\"Value for \" + property + \" cannot be null\");");
            //$NON-NLS-1$
            method.addBodyLine("}");
            method.addBodyLine(//$NON-NLS-1$
            "addCriterion(condition, new java.sql.Time(value.getTime()), property);");
            answer.addMethod(method);
            //$NON-NLS-1$
            method = new Method("addCriterionForJDBCTime");
            method.setVisibility(JavaVisibility.PROTECTED);
            //$NON-NLS-1$
            method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "condition"));
            //$NON-NLS-1$
            method.addParameter(new Parameter(listOfDates, "values"));
            //$NON-NLS-1$
            method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "property"));
            //$NON-NLS-1$
            method.addBodyLine("if (values == null || values.size() == 0) {");
            method.addBodyLine(//$NON-NLS-1$
            "throw new RuntimeException(\"Value list for \" + property + \"" + //$NON-NLS-1$
            " cannot be null or empty\");");
            //$NON-NLS-1$
            method.addBodyLine("}");
            //$NON-NLS-1$
            method.addBodyLine("List<java.sql.Time> timeList = new ArrayList<>();");
            //$NON-NLS-1$
            method.addBodyLine("Iterator<Date> iter = values.iterator();");
            //$NON-NLS-1$
            method.addBodyLine("while (iter.hasNext()) {");
            //$NON-NLS-1$
            method.addBodyLine("timeList.add(new java.sql.Time(iter.next().getTime()));");
            //$NON-NLS-1$
            method.addBodyLine("}");
            //$NON-NLS-1$
            method.addBodyLine("addCriterion(condition, timeList, property);");
            answer.addMethod(method);
            //$NON-NLS-1$
            method = new Method("addCriterionForJDBCTime");
            method.setVisibility(JavaVisibility.PROTECTED);
            //$NON-NLS-1$
            method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "condition"));
            //$NON-NLS-1$
            method.addParameter(new Parameter(FullyQualifiedJavaType.getDateInstance(), "value1"));
            //$NON-NLS-1$
            method.addParameter(new Parameter(FullyQualifiedJavaType.getDateInstance(), "value2"));
            //$NON-NLS-1$
            method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "property"));
            //$NON-NLS-1$
            method.addBodyLine("if (value1 == null || value2 == null) {");
            method.addBodyLine(//$NON-NLS-1$
            "throw new RuntimeException(\"Between values for \" + property + \"" + //$NON-NLS-1$
            " cannot be null\");");
            //$NON-NLS-1$
            method.addBodyLine("}");
            method.addBodyLine(//$NON-NLS-1$
            "addCriterion(condition, new java.sql.Time(value1.getTime())," + //$NON-NLS-1$
            " new java.sql.Time(value2.getTime()), property);");
            answer.addMethod(method);
        }
        for (IntrospectedColumn introspectedColumn : introspectedTable.getNonBLOBColumns()) {
            topLevelClass.addImportedType(introspectedColumn.getFullyQualifiedJavaType());
            // here we need to add the individual methods for setting the
            // conditions for a field
            answer.addMethod(getSetNullMethod(introspectedColumn));
            answer.addMethod(getSetNotNullMethod(introspectedColumn));
            answer.addMethod(getSetEqualMethod(introspectedColumn));
            answer.addMethod(getSetNotEqualMethod(introspectedColumn));
            answer.addMethod(getSetGreaterThanMethod(introspectedColumn));
            answer.addMethod(getSetGreaterThenOrEqualMethod(introspectedColumn));
            answer.addMethod(getSetLessThanMethod(introspectedColumn));
            answer.addMethod(getSetLessThanOrEqualMethod(introspectedColumn));
            if (introspectedColumn.isJdbcCharacterColumn()) {
                answer.addMethod(getSetLikeMethod(introspectedColumn));
                answer.addMethod(getSetNotLikeMethod(introspectedColumn));
            }
            answer.addMethod(getSetInOrNotInMethod(introspectedColumn, true));
            answer.addMethod(getSetInOrNotInMethod(introspectedColumn, false));
            answer.addMethod(getSetBetweenOrNotBetweenMethod(introspectedColumn, true));
            answer.addMethod(getSetBetweenOrNotBetweenMethod(introspectedColumn, false));
        }
        return answer;
    }

    private Method getSetNullMethod(IntrospectedColumn introspectedColumn) {
        //$NON-NLS-1$ //$NON-NLS-2$
        return getNoValueMethod(introspectedColumn, "IsNull", "is null");
    }

    private Method getSetNotNullMethod(IntrospectedColumn introspectedColumn) {
        //$NON-NLS-1$ //$NON-NLS-2$
        return getNoValueMethod(introspectedColumn, "IsNotNull", "is not null");
    }

    private Method getSetEqualMethod(IntrospectedColumn introspectedColumn) {
        //$NON-NLS-1$ //$NON-NLS-2$
        return getSingleValueMethod(introspectedColumn, "EqualTo", "=");
    }

    private Method getSetNotEqualMethod(IntrospectedColumn introspectedColumn) {
        //$NON-NLS-1$ //$NON-NLS-2$
        return getSingleValueMethod(introspectedColumn, "NotEqualTo", "<>");
    }

    private Method getSetGreaterThanMethod(IntrospectedColumn introspectedColumn) {
        //$NON-NLS-1$ //$NON-NLS-2$
        return getSingleValueMethod(introspectedColumn, "GreaterThan", ">");
    }

    private Method getSetGreaterThenOrEqualMethod(IntrospectedColumn introspectedColumn) {
        //$NON-NLS-1$ //$NON-NLS-2$
        return getSingleValueMethod(introspectedColumn, "GreaterThanOrEqualTo", ">=");
    }

    private Method getSetLessThanMethod(IntrospectedColumn introspectedColumn) {
        //$NON-NLS-1$ //$NON-NLS-2$
        return getSingleValueMethod(introspectedColumn, "LessThan", "<");
    }

    private Method getSetLessThanOrEqualMethod(IntrospectedColumn introspectedColumn) {
        //$NON-NLS-1$ //$NON-NLS-2$
        return getSingleValueMethod(introspectedColumn, "LessThanOrEqualTo", "<=");
    }

    private Method getSetLikeMethod(IntrospectedColumn introspectedColumn) {
        //$NON-NLS-1$ //$NON-NLS-2$
        return getSingleValueMethod(introspectedColumn, "Like", "like");
    }

    private Method getSetNotLikeMethod(IntrospectedColumn introspectedColumn) {
        //$NON-NLS-1$ //$NON-NLS-2$
        return getSingleValueMethod(introspectedColumn, "NotLike", "not like");
    }

    private Method getSingleValueMethod(IntrospectedColumn introspectedColumn, String nameFragment, String operator) {
        StringBuilder sb = new StringBuilder();
        sb.append(initializeAndMethodName(introspectedColumn));
        sb.append(nameFragment);
        Method method = new Method(sb.toString());
        method.setVisibility(JavaVisibility.PUBLIC);
        //$NON-NLS-1$
        method.addParameter(new Parameter(introspectedColumn.getFullyQualifiedJavaType(), "value"));
        method.setReturnType(FullyQualifiedJavaType.getCriteriaInstance());
        sb.setLength(0);
        sb.append(initializeAddLine(introspectedColumn));
        sb.append(' ');
        sb.append(operator);
        //$NON-NLS-1$
        sb.append("\", ");
        //$NON-NLS-1$
        sb.append("value");
        //$NON-NLS-1$
        sb.append(", \"");
        sb.append(introspectedColumn.getJavaProperty());
        //$NON-NLS-1$
        sb.append("\");");
        method.addBodyLine(sb.toString());
        //$NON-NLS-1$
        method.addBodyLine("return (Criteria) this;");
        return method;
    }

    private String initializeAndMethodName(IntrospectedColumn introspectedColumn) {
        StringBuilder sb = new StringBuilder();
        sb.append(introspectedColumn.getJavaProperty());
        sb.setCharAt(0, Character.toUpperCase(sb.charAt(0)));
        //$NON-NLS-1$
        sb.insert(0, "and");
        return sb.toString();
    }

    private String initializeAddLine(IntrospectedColumn introspectedColumn) {
        StringBuilder sb = new StringBuilder();
        if (introspectedColumn.isJDBCDateColumn()) {
            //$NON-NLS-1$
            sb.append("addCriterionForJDBCDate(\"");
        } else if (introspectedColumn.isJDBCTimeColumn()) {
            //$NON-NLS-1$
            sb.append("addCriterionForJDBCTime(\"");
        } else if (introspectedColumn.getTypeHandler().isPresent()) {
            //$NON-NLS-1$
            sb.append("add");
            sb.append(introspectedColumn.getJavaProperty());
            sb.setCharAt(3, Character.toUpperCase(sb.charAt(3)));
            //$NON-NLS-1$
            sb.append("Criterion(\"");
        } else {
            //$NON-NLS-1$
            sb.append("addCriterion(\"");
        }
        sb.append(MyBatis3FormattingUtilities.getAliasedActualColumnName(introspectedColumn));
        return sb.toString();
    }

    /**
     * Generates methods that set between and not between conditions.
     *
     * @param introspectedColumn the introspected column
     * @param betweenMethod true if between, else not between
     * @return a generated method for the between or not between method
     */
    private Method getSetBetweenOrNotBetweenMethod(IntrospectedColumn introspectedColumn, boolean betweenMethod) {
        StringBuilder sb = new StringBuilder();
        sb.append(initializeAndMethodName(introspectedColumn));
        if (betweenMethod) {
            //$NON-NLS-1$
            sb.append("Between");
        } else {
            //$NON-NLS-1$
            sb.append("NotBetween");
        }
        Method method = new Method(sb.toString());
        method.setVisibility(JavaVisibility.PUBLIC);
        FullyQualifiedJavaType type = introspectedColumn.getFullyQualifiedJavaType();
        //$NON-NLS-1$
        method.addParameter(new Parameter(type, "value1"));
        //$NON-NLS-1$
        method.addParameter(new Parameter(type, "value2"));
        method.setReturnType(FullyQualifiedJavaType.getCriteriaInstance());
        sb.setLength(0);
        sb.append(initializeAddLine(introspectedColumn));
        if (betweenMethod) {
            //$NON-NLS-1$
            sb.append(" between");
        } else {
            //$NON-NLS-1$
            sb.append(" not between");
        }
        //$NON-NLS-1$
        sb.append("\", ");
        //$NON-NLS-1$
        sb.append("value1, value2");
        //$NON-NLS-1$
        sb.append(", \"");
        sb.append(introspectedColumn.getJavaProperty());
        //$NON-NLS-1$
        sb.append("\");");
        method.addBodyLine(sb.toString());
        //$NON-NLS-1$
        method.addBodyLine("return (Criteria) this;");
        return method;
    }

    /**
     * Generates an In or NotIn method.
     *
     * @param introspectedColumn the introspected column
     * @param inMethod
     *            if true generates an "in" method, else generates a "not in"
     *            method
     * @return a generated method for the in or not in method
     */
    private Method getSetInOrNotInMethod(IntrospectedColumn introspectedColumn, boolean inMethod) {
        StringBuilder sb = new StringBuilder();
        sb.append(initializeAndMethodName(introspectedColumn));
        if (inMethod) {
            //$NON-NLS-1$
            sb.append("In");
        } else {
            //$NON-NLS-1$
            sb.append("NotIn");
        }
        Method method = new Method(sb.toString());
        method.setVisibility(JavaVisibility.PUBLIC);
        FullyQualifiedJavaType type = FullyQualifiedJavaType.getNewListInstance();
        if (introspectedColumn.getFullyQualifiedJavaType().isPrimitive()) {
            type.addTypeArgument(introspectedColumn.getFullyQualifiedJavaType().getPrimitiveTypeWrapper());
        } else {
            type.addTypeArgument(introspectedColumn.getFullyQualifiedJavaType());
        }
        //$NON-NLS-1$
        method.addParameter(new Parameter(type, "values"));
        method.setReturnType(FullyQualifiedJavaType.getCriteriaInstance());
        sb.setLength(0);
        sb.append(initializeAddLine(introspectedColumn));
        if (inMethod) {
            //$NON-NLS-1$
            sb.append(" in");
        } else {
            //$NON-NLS-1$
            sb.append(" not in");
        }
        //$NON-NLS-1$
        sb.append("\", values, \"");
        sb.append(introspectedColumn.getJavaProperty());
        //$NON-NLS-1$
        sb.append("\");");
        method.addBodyLine(sb.toString());
        //$NON-NLS-1$
        method.addBodyLine("return (Criteria) this;");
        return method;
    }

    private Method getNoValueMethod(IntrospectedColumn introspectedColumn, String nameFragment, String operator) {
        StringBuilder sb = new StringBuilder();
        sb.append(initializeAndMethodName(introspectedColumn));
        sb.append(nameFragment);
        Method method = new Method(sb.toString());
        method.setVisibility(JavaVisibility.PUBLIC);
        method.setReturnType(FullyQualifiedJavaType.getCriteriaInstance());
        sb.setLength(0);
        //$NON-NLS-1$
        sb.append("addCriterion(\"");
        sb.append(MyBatis3FormattingUtilities.getAliasedActualColumnName(introspectedColumn));
        sb.append(' ');
        sb.append(operator);
        //$NON-NLS-1$
        sb.append("\");");
        method.addBodyLine(sb.toString());
        //$NON-NLS-1$
        method.addBodyLine("return (Criteria) this;");
        return method;
    }

    /**
     * This method adds all the extra methods and fields required to support a
     * user defined type handler on some column.
     *
     * @param introspectedColumn the introspected column
     * @param constructor the constructor
     * @param innerClass the enclosing class
     * @return the name of the List added to the class by this method
     */
    private String addTypeHandledObjectsAndMethods(IntrospectedColumn introspectedColumn, Method constructor, InnerClass innerClass) {
        StringBuilder sb = new StringBuilder();
        // add new private field and public accessor in the class
        sb.setLength(0);
        sb.append(introspectedColumn.getJavaProperty());
        //$NON-NLS-1$
        sb.append("Criteria");
        String answer = sb.toString();
        //$NON-NLS-1$
        Field field = new Field(answer, new FullyQualifiedJavaType("java.util.List<Criterion>"));
        field.setVisibility(JavaVisibility.PROTECTED);
        innerClass.addField(field);
        Method method = new Method(getGetterMethodName(field.getName(), field.getType()));
        method.setVisibility(JavaVisibility.PUBLIC);
        method.setReturnType(field.getType());
        //$NON-NLS-1$
        sb.insert(0, "return ");
        sb.append(';');
        method.addBodyLine(sb.toString());
        innerClass.addMethod(method);
        // add constructor initialization
        sb.setLength(0);
        sb.append(field.getName());
        //$NON-NLS-1$
        sb.append(" = new ArrayList<>();");
        constructor.addBodyLine(sb.toString());
        // now add the methods for simplifying the individual field set methods
        sb.setLength(0);
        //$NON-NLS-1$
        sb.append("add");
        sb.append(introspectedColumn.getJavaProperty());
        sb.setCharAt(3, Character.toUpperCase(sb.charAt(3)));
        //$NON-NLS-1$
        sb.append("Criterion");
        method = new Method(sb.toString());
        method.setVisibility(JavaVisibility.PROTECTED);
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "condition"));
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getObjectInstance(), "value"));
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "property"));
        //$NON-NLS-1$
        method.addBodyLine("if (value == null) {");
        method.addBodyLine(//$NON-NLS-1$
        "throw new RuntimeException(\"Value for \" + property + \" cannot be null\");");
        //$NON-NLS-1$
        method.addBodyLine("}");
        method.addBodyLine(//$NON-NLS-1$
        String.//$NON-NLS-1$
        format(//$NON-NLS-1$
        "%s.add(new Criterion(condition, value, \"%s\"));", field.getName(), introspectedColumn.getTypeHandler().orElseThrow()));
        //$NON-NLS-1$
        method.addBodyLine("allCriteria = null;");
        innerClass.addMethod(method);
        sb.setLength(0);
        //$NON-NLS-1$
        sb.append("add");
        sb.append(introspectedColumn.getJavaProperty());
        sb.setCharAt(3, Character.toUpperCase(sb.charAt(3)));
        //$NON-NLS-1$
        sb.append("Criterion");
        method = new Method(sb.toString());
        method.setVisibility(JavaVisibility.PROTECTED);
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "condition"));
        //$NON-NLS-1$
        method.addParameter(new Parameter(introspectedColumn.getFullyQualifiedJavaType(), "value1"));
        //$NON-NLS-1$
        method.addParameter(new Parameter(introspectedColumn.getFullyQualifiedJavaType(), "value2"));
        //$NON-NLS-1$
        method.addParameter(new Parameter(FullyQualifiedJavaType.getStringInstance(), "property"));
        if (!introspectedColumn.getFullyQualifiedJavaType().isPrimitive()) {
            //$NON-NLS-1$
            method.addBodyLine("if (value1 == null || value2 == null) {");
            method.addBodyLine(//$NON-NLS-1$
            "throw new RuntimeException(\"Between values for \" + property + \"" + //$NON-NLS-1$
            " cannot be null\");");
            //$NON-NLS-1$
            method.addBodyLine("}");
        }
        method.addBodyLine(//$NON-NLS-1$
        String.//$NON-NLS-1$
        format(//$NON-NLS-1$
        "%s.add(new Criterion(condition, value1, value2, \"%s\"));", field.getName(), introspectedColumn.getTypeHandler().orElseThrow()));
        //$NON-NLS-1$
        method.addBodyLine("allCriteria = null;");
        innerClass.addMethod(method);
        return answer;
    }

    public static class Builder extends AbstractJavaGenerator.AbstractJavaGeneratorBuilder<Builder> {

        @Override
        protected Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ExampleGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
