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
package org.mybatis.generator.ant;

import static org.mybatis.generator.internal.util.StringUtility.stringHasValue;
import static org.mybatis.generator.internal.util.StringUtility.tokenize;
import static org.mybatis.generator.internal.util.messages.Messages.getString;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import org.apache.tools.ant.BuildException;
import org.apache.tools.ant.Project;
import org.apache.tools.ant.Task;
import org.apache.tools.ant.types.PropertySet;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.MyBatisGenerator;
import org.mybatis.generator.config.Configuration;
import org.mybatis.generator.config.xml.ConfigurationParser;
import org.mybatis.generator.exception.InvalidConfigurationException;
import org.mybatis.generator.exception.XMLParserException;
import org.mybatis.generator.internal.DefaultShellCallback;

/**
 * This is an Ant task that will run the generator. The following is a sample
 * Ant script that shows how to run the generator from Ant:
 *
 * <pre>
 *  &lt;project default="genfiles" basedir="."&gt;
 *    &lt;property name="generated.source.dir" value="${basedir}" /&gt;
 *    &lt;target name="genfiles" description="Generate the files"&gt;
 *      &lt;taskdef name="mbgenerator"
 *               classname="org.mybatis.generator.ant.GeneratorAntTask"
 *               classpath="mybatis-generator-core-x.x.x.jar" /&gt;
 *      &lt;mbgenerator overwrite="true" configfile="generatorConfig.xml" verbose="false" &gt;
 *        &lt;propertyset&gt;
 *          &lt;propertyref name="generated.source.dir"/&gt;
 *        &lt;/propertyset&gt;
 *      &lt;/mbgenerator&gt;
 *    &lt;/target&gt;
 *  &lt;/project&gt;
 * </pre>
 *
 * <p>The task requires that the attribute "configFile" be set to an existing XML
 * configuration file.
 *
 * <p>The task supports these optional attributes:
 * <ul>
 *     <li>"overwrite" - if true, then existing Java files will be overwritten. if
 *         false (default), then existing Java files will be untouched and the generator
 *         will write new Java files with a unique name</li>
 *     <li>"verbose" - if true, then the generator will log progress messages to the
 *         Ant log. Default is false</li>
 *     <li>"contextIds" - a comma delimited list of contaxtIds to use for this run</li>
 *     <li>"fullyQualifiedTableNames" - a comma-delimited list of fully qualified
 *         table names to use for this run</li>
 *     <li>
 *         "javaMergeEnabled" - if true, then existing Java files will be merged. if
 *         false (default), then existing Java files will be untouched and the generator
 *         will write new Java files with a unique name
 *     </li>
 * </ul>
 *
 * @author Jeff Butler
 */
public class GeneratorAntTask extends Task {

    @Nullable
    private String configfile;

    private boolean overwrite;

    @Nullable
    private PropertySet propertyset;

    private boolean verbose;

    @Nullable
    private String contextIds;

    @Nullable
    private String fullyQualifiedTableNames;

    private boolean javaMergeEnabled;

    @Override
    public void execute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Set<String> calculateContexts() {
        return tokenize(contextIds);
    }

    private Set<String> calculateTables() {
        return tokenize(fullyQualifiedTableNames);
    }

    private File calculateConfigurationFile() {
        if (!stringHasValue(configfile)) {
            //$NON-NLS-1$
            throw new BuildException(getString("RuntimeError.0"));
        }
        Path configurationFile = Path.of(configfile);
        if (Files.notExists(configurationFile)) {
            //$NON-NLS-1$
            throw new BuildException(getString("RuntimeError.1", configfile));
        }
        return configurationFile.toFile();
    }

    @Nullable
    public String getConfigfile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConfigfile(String configfile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOverwrite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOverwrite(boolean overwrite) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PropertySet createPropertyset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isVerbose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVerbose(boolean verbose) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String getContextIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setContextIds(String contextIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String getFullyQualifiedTableNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFullyQualifiedTableNames(String fullyQualifiedTableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isJavaMergeEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJavaMergeEnabled(boolean javaMergeEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
