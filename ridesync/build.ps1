$ErrorActionPreference = "Stop"

$libJars = (Get-ChildItem -Path "lib\*.jar" | ForEach-Object { $_.FullName }) -join ";"
$srcFiles = Get-ChildItem -Path "src\main\java" -Recurse -Filter "*.java" | ForEach-Object { $_.FullName }
$testFiles = Get-ChildItem -Path "src\test\java" -Recurse -Filter "*.java" | ForEach-Object { $_.FullName }

if (-not (Test-Path "bin")) { New-Item -ItemType Directory -Path "bin" | Out-Null }
Write-Host "Compiling main classes..."
javac --release 21 -cp $libJars -d bin $srcFiles
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
Write-Host "Compiling test classes..."
javac --release 21 -cp "bin;$libJars" -d bin $testFiles
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
Write-Host "Build succeeded!" -ForegroundColor Green
