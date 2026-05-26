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
package org.mybatis.generator.maven;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Objects;
import java.util.Properties;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugin.logging.Log;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.internal.ObjectFactory;
import org.mybatis.generator.internal.util.StringUtility;
import org.mybatis.generator.internal.util.messages.Messages;

/**
 * This class is used to execute an SQL script before a code generation
 * run if necessary.  Note that this class mainly exists to support the
 * MyBatis Generator build.  It is intentionally not documented and not
 * supported.
 *
 * @author Jeff Butler
 */
public class SqlScriptRunner {

    private final String driver;

    private final String url;

    @Nullable
    private final String userid;

    @Nullable
    private final String password;

    private final String sourceFile;

    private final Log log;

    public SqlScriptRunner(Builder builder) throws MojoExecutionException {
        sourceFile = StringUtility.stringValueOrElseThrow(builder.sourceFile, () -> new MojoExecutionException("SQL script file is required"));
        driver = StringUtility.stringValueOrElseThrow(builder.driver, () -> new MojoExecutionException("JDBC Driver is required"));
        url = StringUtility.stringValueOrElseThrow(builder.url, () -> new MojoExecutionException("JDBC URL is required"));
        userid = builder.userid;
        password = builder.password;
        log = Objects.requireNonNull(builder.log);
    }

    public void executeScript() throws MojoExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDriver() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String getPassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void closeConnection(@Nullable Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                getLog().debug("SQLException on close connection", e);
            }
        }
    }

    private void closeStatement(@Nullable Statement statement) {
        if (statement != null) {
            try {
                statement.close();
            } catch (SQLException e) {
                getLog().debug("SQLException on close statement", e);
            }
        }
    }

    @Nullable
    private String readStatement(BufferedReader br) throws IOException {
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            if (line.startsWith("--")) {
                //$NON-NLS-1$
                continue;
            }
            if (!StringUtility.stringHasValue(line)) {
                continue;
            }
            if (line.endsWith(";")) {
                //$NON-NLS-1$
                sb.append(' ');
                sb.append(line, 0, line.length() - 1);
                break;
            } else {
                sb.append(' ');
                sb.append(line);
            }
        }
        String s = sb.toString().trim();
        if (!s.isEmpty()) {
            //$NON-NLS-1$
            getLog().debug(Messages.getString("Progress.13", s));
        }
        return s.isEmpty() ? null : s;
    }

    private BufferedReader getScriptReader() throws MojoExecutionException, IOException {
        BufferedReader answer;
        if (sourceFile.startsWith("classpath:")) {
            String resource = sourceFile.substring("classpath:".length());
            InputStream is = ObjectFactory.getResource(resource).orElseThrow(() -> new MojoExecutionException("SQL script file does not exist: " + resource)).openStream();
            if (is == null) {
                throw new MojoExecutionException("SQL script file does not exist: " + resource);
            }
            answer = new BufferedReader(new InputStreamReader(is));
        } else {
            Path file = Path.of(sourceFile);
            if (Files.notExists(file)) {
                throw new MojoExecutionException("SQL script file does not exist");
            }
            answer = Files.newBufferedReader(file);
        }
        return answer;
    }

    private Log getLog() {
        return Objects.requireNonNull(log);
    }

    public static class Builder {

        @Nullable
        private String driver;

        @Nullable
        private String url;

        @Nullable
        private String userid;

        @Nullable
        private String password;

        @Nullable
        private String sourceFile;

        @Nullable
        private Log log;

        public Builder withSourceFile(String sourceFile) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withDriver(@Nullable String driver) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withUrl(@Nullable String url) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withUserId(@Nullable String userid) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withPassword(@Nullable String password) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withLog(Log log) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SqlScriptRunner build() throws MojoExecutionException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
