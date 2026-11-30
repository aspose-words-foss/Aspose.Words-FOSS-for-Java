# Publishing Aspose.Words FOSS for Java to Maven Central

Coordinates: `org.aspose:aspose-words-foss:26.4.0` (the version is stamped only in `pom.xml`).

## Build

```
mvn -B clean verify -Dgpg.skip=true -DskipTests
```

`-Dgpg.skip=true` builds without signing. The pom signs the jars at `verify` with the Aspose FOSS release key, which only
the release workflow holds; without that flag the build stops with `No secret key`.

The build needs a **Git LFS** checkout (`git lfs pull`): two prebuilt jars in `ms/lib` and 26 resource files are LFS
objects. The pom fails the build at `generate-resources` when a bundled jar is LFS pointer text.

## What is inside the jar

The jar contains this repository's compiled classes **plus two prebuilt libraries unpacked into it**:
- `ms/lib/woodstox-core-6.5.2-aspose.jar`
- `ms/lib/bc-fips.jar`

Since 26.4, `maven-shade-plugin` renames their packages in the jar: `com.ctc.wstx` becomes
`com.aspose.words.internal.wstx` and `org.bouncycastle` becomes `com.aspose.words.internal.bouncycastle`. Every
reference to them is rewritten too: in our classes, in their own classes, in string constants and in
`META-INF/services`. An application can therefore have its own Woodstox or Bouncy Castle on the class path. No public
type of the API (`com.aspose.words`) comes from either library. The ten ordinary dependencies are not shaded. The
26.3.0 jar has the two libraries under their original package names.

Dependency scanners cannot see classes bundled inside a jar, so the manifest lists them in `Bundled-Dependencies`:
`org.bouncycastle:bc-fips:2.0.0;bcutil-fips:2.0.3;bcpkix-fips:2.0.7 (as com.aspose.words.internal.bouncycastle),
com.fasterxml.woodstox:woodstox-core:6.5.2-aspose (as com.aspose.words.internal.wstx)`.

The bundled Bouncy Castle FIPS jar is **not the certified FIPS 140 module**. `BuildVersionInfo.getVersion()` reports the
engine's own version, which is the same as the package version.

The manifest entry `Upstream-Source-Commit` is the commit the jar was built from: for a release, the commit of its tag.
The entry timestamps of the jars are that commit's date, so the build is reproducible: the same commit gives the same
bytes. The build takes both from `git`. Outside a git checkout the commit is `unknown` and the timestamps are the
current time. Nothing in `pom.xml` needs updating for them.

Since 26.4 the javadoc jar documents the public API only, the packages the commercial product documents:
`com.aspose.words`, `com.aspose.words.ref` and `com.aspose.words.net.*`. Its descriptions come from the .NET
documentation (the 26.3.0 javadoc jar has signatures only). Members that are public in Java only because the porter
needed them are marked "Deprecated. Reserved for internal use."; the JDK 8 javadoc cannot leave them out. While it
builds, javadoc reports thousands of internal types it cannot resolve: the javadoc plugin is given only the public
source roots on purpose, so these messages are expected.

The jar also carries this project's `LICENSE` and `THIRD-PARTY-NOTICES.md` under `META-INF/aspose-words-foss/`. The Apache-2.0
`META-INF/LICENSE` at the root of the jar is the bundled Woodstox's own licence text.

The workflows scan the tree for PGP key blocks and stop when they find one. The scan skips `libs-internal-tools/ant/KEYS`, which
only holds public keys; a key block in any other file still stops the job.

## GitHub Release

Each release also attaches the deployed jar, the sources and javadoc jars, their `.asc` signatures
and a `SHA256SUMS` file to the GitHub Release. Maven Central is the source of truth; the attached files are a
convenience copy of the same build.

## Runtime dependencies (ordinary Maven dependencies)

- `org.codehaus.woodstox:stax2-api:4.2.1`
- `com.twelvemonkeys.common:common-lang:3.12.0`
- `com.twelvemonkeys.common:common-io:3.12.0`
- `com.twelvemonkeys.common:common-image:3.12.0`
- `com.twelvemonkeys.imageio:imageio-core:3.12.0`
- `com.twelvemonkeys.imageio:imageio-metadata:3.12.0`
- `com.twelvemonkeys.imageio:imageio-tiff:3.12.0`
- `com.twelvemonkeys.imageio:imageio-webp:3.12.0`
- `org.sejda.imageio:webp-imageio:0.1.6`
- `com.pngencoder:pngencoder:0.15.0`

Third-party licences: see THIRD-PARTY-NOTICES.md. The Aspose-modified Woodstox and bc-fips jars are documented in third-party/README.md.
