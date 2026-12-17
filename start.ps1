# Avvio rapido di Codex Naturalis su Windows.
#   .\start.bat demo      -> server + 2 client grafici (partita a 2 giocatori)  [predefinito]
#   .\start.bat server    -> solo server (porta 8080)
#   .\start.bat gui [ip]  -> client grafico (ip del server, predefinito localhost)
#   .\start.bat cli [ip]  -> client da terminale
#   .\start.bat build     -> ricompila il jar
param([string]$Modo = "demo", [string]$Server = "localhost")
$ErrorActionPreference = "Stop"
Set-Location $PSScriptRoot
$Jar = "target\codex-naturalis.jar"
$MavenVer = "3.9.9"

function Find-Java {
    $cands = @()
    if ($env:JAVA_HOME) { $cands += (Join-Path $env:JAVA_HOME "bin\java.exe") }
    $cmd = Get-Command java -ErrorAction SilentlyContinue
    if ($cmd) { $cands += $cmd.Source }
    foreach ($j in $cands) {
        if (-not (Test-Path $j)) { continue }
        $out = (& cmd /c "`"$j`" -XshowSettings:properties -version 2>&1") -join "`n"
        if ($out -match "java\.specification\.version = (\d+)") {
            if ([int]$Matches[1] -ge 21) { return $j }
            Write-Host "Trovato Java $($Matches[1]) in $j, ma serve Java 21 o superiore." -ForegroundColor Yellow
        }
    }
    Write-Host "Java 21+ non trovato. Installalo con:" -ForegroundColor Red
    Write-Host "    winget install EclipseAdoptium.Temurin.21.JDK" -ForegroundColor Red
    Write-Host "poi chiudi e riapri il terminale (o VS Code)." -ForegroundColor Red
    exit 1
}

function Get-Maven {
    $m = Get-Command mvn -ErrorAction SilentlyContinue
    if ($m) { return $m.Source }
    $local = ".tools\apache-maven-$MavenVer\bin\mvn.cmd"
    if (-not (Test-Path $local)) {
        Write-Host "Maven non installato: lo scarico in .tools\ (solo la prima volta, ~9 MB)..." -ForegroundColor Cyan
        New-Item -ItemType Directory -Force .tools | Out-Null
        $zip = ".tools\maven.zip"
        $ProgressPreference = "SilentlyContinue"
        Invoke-WebRequest "https://archive.apache.org/dist/maven/maven-3/$MavenVer/binaries/apache-maven-$MavenVer-bin.zip" -OutFile $zip
        Expand-Archive $zip -DestinationPath .tools -Force
        Remove-Item $zip
    }
    return (Resolve-Path $local).Path
}

function Build-Jar([string]$java) {
    $env:JAVA_HOME = Split-Path (Split-Path $java)
    $mvn = Get-Maven
    Write-Host "Compilo il progetto (la prima volta Maven scarica le dipendenze: 1-3 minuti)..." -ForegroundColor Cyan
    & $mvn -B -q clean package -DskipTests
    if ($LASTEXITCODE -ne 0) { Write-Host "Compilazione fallita" -ForegroundColor Red; exit 1 }
    Write-Host "OK: $Jar" -ForegroundColor Green
}

$java = Find-Java
if ($Modo -eq "build" -or -not (Test-Path $Jar)) { Build-Jar $java }
if ($Modo -eq "build") { exit 0 }

$jarPath = (Resolve-Path $Jar).Path
switch ($Modo) {
    "server" { & $java -jar $jarPath --server }
    "gui"    { & $java -jar $jarPath "--server-url=$Server" }
    "cli"    { & $java -jar $jarPath --cli "--server-url=$Server" }
    "demo" {
        Write-Host "Avvio il server in una nuova finestra..." -ForegroundColor Cyan
        Start-Process $java -ArgumentList "-jar", "`"$jarPath`"", "--server"
        Start-Sleep -Seconds 3
        Write-Host "Avvio 2 client grafici (uno per giocatore)..." -ForegroundColor Cyan
        $javaw = Join-Path (Split-Path $java) "javaw.exe"   # javaw = senza finestra console
        if (-not (Test-Path $javaw)) { $javaw = $java }
        Start-Process $javaw -ArgumentList "-jar", "`"$jarPath`""
        Start-Sleep -Seconds 2
        Start-Process $javaw -ArgumentList "-jar", "`"$jarPath`""
        Write-Host "Fatto. Per chiudere tutto: chiudi le finestre dei client e quella del server." -ForegroundColor Green
    }
    default { Write-Host "Modo sconosciuto: $Modo (usa demo, server, gui, cli, build)"; exit 1 }
}
