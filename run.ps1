param(
    [switch]$Demo,
    [switch]$Check
)

New-Item -ItemType Directory -Force -Path out | Out-Null

if ($Check) {
    javac -encoding UTF-8 -d out src/main/java/edu/vsu/uis/*.java src/test/java/edu/vsu/uis/DomainChecks.java
    if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
    java '-Dfile.encoding=UTF-8' -cp out edu.vsu.uis.DomainChecks
    exit $LASTEXITCODE
}

javac -encoding UTF-8 -d out src/main/java/edu/vsu/uis/*.java
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

if ($Demo) {
    java '-Dfile.encoding=UTF-8' -cp out edu.vsu.uis.Main --demo
} else {
    java '-Dfile.encoding=UTF-8' -cp out edu.vsu.uis.Main
}
