$libJars = (Get-ChildItem -Path "lib\*.jar" | ForEach-Object { $_.FullName }) -join ";"
if (-not (Test-Path "bin\com\ridesync\main\RideSyncApp.class")) { .\build.ps1 }
java -cp "bin;$libJars" com.ridesync.main.RideSyncApp
