param([switch]$Teste)
$ErrorActionPreference='Stop'
Set-Location $PSScriptRoot
New-Item -ItemType Directory -Force lib,build | Out-Null
$deps=@{
 'sqlite-jdbc.jar'='https://repo.maven.apache.org/maven2/org/xerial/sqlite-jdbc/3.46.1.0/sqlite-jdbc-3.46.1.0.jar'
 'slf4j-api.jar'='https://repo.maven.apache.org/maven2/org/slf4j/slf4j-api/2.0.16/slf4j-api-2.0.16.jar'
 'slf4j-nop.jar'='https://repo.maven.apache.org/maven2/org/slf4j/slf4j-nop/2.0.16/slf4j-nop-2.0.16.jar'
}
foreach($n in $deps.Keys){if(!(Test-Path "lib/$n")){Invoke-WebRequest -UseBasicParsing $deps[$n] -OutFile "lib/$n"}}
$javac=(Get-Command javac -ErrorAction SilentlyContinue).Source
if(!$javac){$jdk=Get-ChildItem 'C:\Program Files\Eclipse Adoptium' -Directory -ErrorAction SilentlyContinue | Where-Object {Test-Path (Join-Path $_.FullName 'bin\javac.exe')} | Select-Object -First 1;if(!$jdk){throw 'Instale JDK 21'};$javac=Join-Path $jdk.FullName 'bin\javac.exe'}
$java=Join-Path (Split-Path $javac) 'java.exe'
& $javac -encoding UTF-8 -d build (Get-ChildItem src -Recurse -Filter *.java).FullName
if($LASTEXITCODE -ne 0){throw 'Falha compilacao'}
if($Teste){& $java -cp 'build;lib/*' Techlab.Main --test}else{& $java -cp 'build;lib/*' Techlab.Main}
exit $LASTEXITCODE
