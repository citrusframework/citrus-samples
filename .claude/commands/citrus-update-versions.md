# Update Citrus Versions

Update dependency and plugin versions across all sample modules in this repository — every Maven `pom.xml`, the standalone Gradle sample in `build-tools/gradle`, and all JBang samples under `jbang/` — to align with a specific Citrus release.

## Arguments

The input `$ARGUMENTS` is the Citrus release version (e.g. `4.11.0`). It MUST be provided — if empty, ask the user for the version and stop.

## Instructions

1. **Fetch the Citrus release POM.** Use WebFetch to retrieve the raw POM from:
   ```
   https://raw.githubusercontent.com/citrusframework/citrus/refs/tags/v$ARGUMENTS/pom.xml
   ```
   Extract ALL `<properties>` entries that define version numbers (any property whose value looks like a version — digits, dots, optional qualifiers). Build a map of `propertyName → version` from the Citrus release POM. Ask WebFetch to return the full `<properties>` block as-is so you can parse every version property.
   If the user provides a local POM file path instead, read that file and skip the WebFetch.

2. **Inventory every module version declaration.** Do not limit the scan to one module type or directory. Locate and read:
   - Every Maven `pom.xml` in this repository (excluding `target/` directories). Use `find . -name "pom.xml" -not -path "*/target/*"` to locate them. Read each one.
   - The Gradle sample: `build-tools/gradle/gradle.properties` (`citrusVersion`) and `build-tools/gradle/build.gradle` (explicit dependency versions such as `spring-test`, `slf4j-*`, and `log4j-slf4j2-impl`).
   - When `jbang/` exists, every JBang property file under `jbang/**` — `jbang.properties`, `citrus-application.properties`, and `application.properties` — including dependency coordinates such as `org.citrusframework:*`, `org.apache.camel:*`, and explicitly pinned third-party dependencies.
   - Documentation that records the repository's current versions: root `README.md` and, when present, the `## Versions` section of `jbang/README.md`.

3. **Compare versions.** For each version property found in the Citrus release POM, check whether the same property name (or a clearly equivalent one) exists in the local POM files and non-Maven dependency declarations. Classify each match into one of:
   - **Preserved** — the local version should not be changed due to known issues with the sample code. These will NOT be updated but will be reported. Currently, the libraries that are classified as preserved are: `jetty`
   - **Outdated** — the local version is older than the Citrus release version. These will be updated.
   - **Newer** — the local version is strictly newer than the Citrus release version. These will NOT be updated but will be reported.
   - **Same** — versions match. No action needed.

   Use semantic version comparison (split on `.` and compare segments numerically, then qualifiers like `-SNAPSHOT`, `-alpha`, `-beta`, `-RC` etc.).

   For non-Maven dependency coordinates, compare against the matching property in the Citrus release POM. For example:
   - Apache Camel dependencies (`org.apache.camel:*`) use `apache.camel.version`.
   - Spring dependencies (`org.springframework:*`) use `spring.version`.
   - SLF4J dependencies (`org.slf4j:*`) use `slf4j.version`.
   - Log4j dependencies (`org.apache.logging.log4j:*`) use `log4j2.version`.
   - PostgreSQL dependencies (`org.postgresql:postgresql`) use `postgresql.version`.

4. **Resolve unmatched local version properties and dependencies.** After comparing against the Citrus POM, identify all version properties in the local POMs and explicit dependency versions in Gradle/JBang files that have NO equivalent in the Citrus POM (e.g. `quarkus-artemis.version`). For each unmatched property/dependency:
   - Determine which platform or framework version it must be compatible with (e.g. `quarkus-artemis.version` must match the Quarkus Platform version).
   - Use WebSearch to find the latest compatible version of that dependency for the platform version being used. For Quarkiverse extensions, search for the compatibility matrix on the Quarkiverse GitHub or Maven Central.
   - If the local version is outdated compared to the compatible version found, update it.
   - Report these as a separate "Resolved unmatched versions" section in the summary.

5. **Update outdated versions across all modules.** For each outdated property/dependency (from both step 3 and step 4):
   - **Maven:** use the Edit tool to update the version value in every local `pom.xml` where the property is defined. Also update the `<citrus.version>` property to `$ARGUMENTS`.
   - **Gradle:** update `citrusVersion` in `build-tools/gradle/gradle.properties` to `$ARGUMENTS`. Update explicitly versioned dependencies in `build-tools/gradle/build.gradle` to the matching versions from the Citrus release POM (using the step 3 mappings and the same Preserved/Outdated/Newer/Same rules). Leave references that already use `citrusVersion` unchanged, and do not change the sample's own `version '4.0.0'` declaration.
   - **JBang:** when `jbang/` exists, update every property file under `jbang/**`:
     - Update every versioned `org.citrusframework:*` dependency to `$ARGUMENTS`.
     - Update every versioned `org.apache.camel:*` dependency to `apache.camel.version` from the Citrus release POM.
     - For any other explicitly versioned dependency, use the matching version property from the Citrus release POM when one exists (e.g. `org.postgresql:postgresql` uses `postgresql.version`). Apply the same Preserved/Outdated/Newer/Same rules; leave unversioned dependencies unchanged.
   - Do not skip any module type found by the step 2 inventory.

6. **Update version documentation.** After updating module configuration:
   - Update the Citrus version reference in the root `README.md` (e.g. "Citrus 5.1.0 projects" → "Citrus $ARGUMENTS projects").
   - When `jbang/README.md` exists, update its `## Versions` section to match the new Citrus, Apache Camel, and explicitly pinned dependency versions.

7. **Report results.** Print a summary:
   - A table of all updated versions across all modules: module type/file, property or dependency, old version → new version.
   - A separate section listing any properties or dependencies where this repository has a NEWER version than the Citrus release POM, showing: module type/file, property or dependency, local version, Citrus release version.
   - A separate section listing resolved unmatched versions with the compatibility rationale.

8. **Verify all affected module types.**
   - Run `mvn verify -Dsystem.under.test.mode=embedded` from the repository root to verify that all Maven module version changes are compatible. This uses the embedded Jetty server to auto-start the system under test during the build. If the build fails:
     - Analyze the failure output to identify the root cause.
     - Use available tools (e.g. Camel MCP catalog for component/header changes, WebSearch for API migrations) to diagnose breaking changes introduced by the version upgrades.
     - Apply the necessary code fixes (e.g. updated header names, renamed APIs, changed method signatures).
     - Re-run the `verify` command and repeat until the build succeeds.
     - Report all code fixes applied as a separate "Build fixes" section in the summary.
   - If any `build-tools/gradle/**` files changed, verify the Gradle sample with `gradle clean build` from `build-tools/gradle` (the same command as the `gradle-sample` job in `.github/workflows/build.yml`; there is no Gradle wrapper).
   - If any `jbang/**` files changed, verify the JBang samples sequentially. Trust the Citrus and Camel catalogs first:
     ```
     jbang trust add https://github.com/citrusframework/citrus/
     jbang trust add https://github.com/apache/camel/
     ```
     Run every affected sample entry from its directory with `jbang citrus@citrusframework/citrus run <entry>`, using the files and commands in `jbang/README.md`, each leaf README, and the `jbang` job matrix in `.github/workflows/build.yml` as the source of truth. Run samples sequentially when they bind fixed ports. Container-backed samples (`aws`, `kafka`, `mqtt`, `postgresql`) require Docker. Fix version-related failures and rerun before reporting.
   - Do not report the version update as complete until the Maven build and every affected non-Maven module type pass verification.

## Important

- In Maven POMs, only update version properties in `<properties>` blocks. In non-Maven files listed in steps 5 and 6, update only the dependency/version references described there.
- Do NOT change sample or module project versions such as `version '4.0.0'` in `build-tools/gradle/build.gradle`, or unrelated hardcoded doc examples.
- Do NOT downgrade versions — if this repo has a newer version, leave it and report it.
- Do NOT commit changes — just make the edits, verify the build, and report. The user will review and commit.
- The `<citrus.version>` property should always be set to `$ARGUMENTS`.
