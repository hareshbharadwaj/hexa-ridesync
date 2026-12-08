$libJars = (Get-ChildItem -Path "lib\*.jar" | ForEach-Object { $_.FullName }) -join ";"
$standaloneJar = "lib\junit-platform-console-standalone-1.11.0.jar"
if (-not (Test-Path "bin\com\ridesync\RideSyncTest.class")) { .\build.ps1 }
java "-javaagent:lib\byte-buddy-agent-1.15.4.jar" "-Dnet.bytebuddy.experimental=true" -jar $standaloneJar execute --class-path "bin;$libJars" --select-class com.ridesync.RideSyncTest
