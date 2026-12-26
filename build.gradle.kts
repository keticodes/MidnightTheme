
plugins {
    id("org.jetbrains.intellij.platform") version "2.18.1"
}

group = providers.gradleProperty("pluginGroup").get()
version = providers.gradleProperty("pluginVersion").get()

repositories {
    mavenCentral()
    intellijPlatform {
        defaultRepositories()
    }
}

dependencies {
    intellijPlatform {
        create(
            providers.gradleProperty("platformType"),
            providers.gradleProperty("platformVersion")
        )
        pluginVerifier()
    }
}

intellijPlatform {
    pluginConfiguration {
        id = "${providers.gradleProperty("pluginGroup").get()}.midnight"
        name = "Midnight"
        version = providers.gradleProperty("pluginVersion")

        ideaVersion {
            sinceBuild = providers.gradleProperty("pluginSinceBuild")
            // Only set an upper bound when one is explicitly provided; an empty
            // value leaves until-build open so the theme works on all newer IDEs.
            val until = providers.gradleProperty("pluginUntilBuild").orNull
            if (!until.isNullOrBlank()) {
                untilBuild = until
            } else {
                untilBuild = provider { null }
            }
        }

        vendor {
            name = "Keti Mandunga"
            url = "https://github.com/keticodes/MidnightTheme"
        }

        description = """
            <p>Bring a sleek, minimal dark aesthetic to IntelliJ IDEA and all JetBrains IDEs.</p>

            <h3>Features</h3>
            <ul>
              <li><b>Island UI</b> — Dark islands (#11151C) floating on a near-black canvas (#0D1015) for a clean, focused look.</li>
              <li><b>Soft pastel palette</b> — mauve keywords, yellow types, blue functions, green strings, peach literals, consistent across C, C++, Rust, Go, Java/Kotlin, C#, Python and more.</li>
              <li><b>Built for readability</b> — Regular-weight, high-contrast foregrounds over the blue-slate surfaces; text and syntax colors exceed WCAG AA contrast on the editor background.</li>
              <li><b>Complete coverage</b> — Every UI surface is themed: popups, tool windows, tabs, notifications, VCS, debugger, breadcrumbs, and more.</li>
              <li><b>Semantic color system</b> — Built on a layered token architecture for consistent contrast across all components.</li>
            </ul>

            <h3>Color Palette</h3>
            <ul>
              <li>Islands / Editor: <code>#11151C</code></li>
              <li>Canvas / Background: <code>#0D1015</code></li>
              <li>Popups / Menus: <code>#11151B</code></li>
              <li>Soft pastel accents: Mauve · Yellow · Blue · Green · Peach</li>
            </ul>

            <p>Designed for developers who want a clean, minimal dark look with the full power of IntelliJ IDEA.</p>
        """.trimIndent()
    }

    // Signing credentials are read from the environment; never commit them.
    signing {
        certificateChain = providers.environmentVariable("CERTIFICATE_CHAIN")
        privateKey = providers.environmentVariable("PRIVATE_KEY")
        password = providers.environmentVariable("PRIVATE_KEY_PASSWORD")
    }

    publishing {
        token = providers.environmentVariable("PUBLISH_TOKEN")
    }

    pluginVerification {
        ides {
            recommended()
        }
    }
}
