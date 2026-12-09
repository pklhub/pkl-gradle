package com.github.pklhub.gradle.cli

import org.pkl.commons.cli.CliBaseOptions
import org.pkl.core.evaluatorSettings.Color
import org.pkl.core.evaluatorSettings.PklEvaluatorSettings.ExternalReader
import org.pkl.core.util.IoUtils
import java.net.URI
import java.nio.file.Path
import java.time.Duration
import java.util.regex.Pattern

// pkl-tools exposes the JVM constructor without Kotlin default arguments.
internal fun cliBaseOptions(
    sourceModules: List<URI> = emptyList(),
    allowedModules: List<Pattern>? = null,
    allowedResources: List<Pattern>? = null,
    environmentVariables: Map<String, String>? = null,
    externalProperties: Map<String, String>? = null,
    modulePath: List<Path>? = null,
    workingDir: Path = IoUtils.getCurrentWorkingDir(),
    rootDir: Path? = null,
    settingsModule: URI? = null,
    projectDir: Path? = null,
    timeout: Duration? = null,
    moduleCacheDir: Path? = null,
    color: Color? = null,
    noCache: Boolean = false,
    omitProjectSettings: Boolean = false,
    noProject: Boolean = false,
    testMode: Boolean = false,
    testPort: Int = -1,
    caCertificates: List<Path> = emptyList(),
    httpProxy: URI? = null,
    httpNoProxy: List<String>? = null,
    externalModuleReaders: Map<String, ExternalReader>? = null,
    externalResourceReaders: Map<String, ExternalReader>? = null,
): CliBaseOptions = CliBaseOptions(
    sourceModules,
    allowedModules,
    allowedResources,
    environmentVariables,
    externalProperties,
    modulePath,
    workingDir,
    rootDir,
    settingsModule,
    projectDir,
    timeout,
    moduleCacheDir,
    color,
    noCache,
    omitProjectSettings,
    noProject,
    testMode,
    testPort,
    caCertificates,
    httpProxy,
    httpNoProxy,
    null, // HTTP rewrites
    null, // HTTP headers
    externalModuleReaders,
    externalResourceReaders,
    null, // Trace mode
    false, // Power assertions
)
