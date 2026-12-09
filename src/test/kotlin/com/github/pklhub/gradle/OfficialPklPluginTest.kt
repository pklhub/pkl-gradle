package com.github.pklhub.gradle

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class OfficialPklPluginTest : AbstractTest() {
    @Test
    fun `packages and generates with both Pkl plugins in the same build`() {
        writeFile("settings.gradle", "include 'api'")
        writeFile(
            "build.gradle",
            """
            plugins {
                id 'org.pkl-lang' version '0.33.1'
            }

            pkl.project.packagers {
                packagePkl {
                    projectDirectories.from(file('app'))
                    skipPublishCheck = true
                }
            }

            tasks.register('verifyPkl') {
                dependsOn ':api:generatePklPojo', 'packagePkl'
            }
            """,
        )
        writeFile(
            "api/build.gradle",
            """
            plugins {
                id 'java'
                id 'com.github.pklhub'
            }

            pklhub.javaCodeGenerators {
                app {
                    projectDir = rootProject.file('app')
                    sourceModules = [rootProject.file('app/App.pkl')]
                }
            }
            """,
        )
        writeFile(
            "app/PklProject",
            """
            amends "pkl:Project"

            package {
                name = "fixture"
                baseUri = "package://example.com/fixture"
                version = "1.0.0"
                packageZipUrl = "https://example.com/fixture@1.0.0.zip"
            }
            """,
        )
        writeFile(
            "app/App.pkl",
            """
            module fixture.App

            value: String = "fixture"
            """,
        )

        val result = runTask("verifyPkl")
        assertThat(result.task(":api:resolvePklProjects")).isNotNull
        assertThat(testProjectDir.resolve("app/PklProject.deps.json")).isRegularFile
        assertThat(testProjectDir.resolve("api/build/generated/pkl/app/java/fixture/App.java")).isRegularFile
        assertThat(testProjectDir.resolve("build/generated/pkl/packages/fixture@1.0.0.zip")).isRegularFile
    }
}
