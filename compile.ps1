# Compile Java files for Yo project
$srcDir = "WEB-INF/src"
$outDir = "WEB-INF/classes"
$libDir = "WEB-INF/lib"

# Create output directory if it doesn't exist
if (-not (Test-Path $outDir)) {
    New-Item -ItemType Directory -Path $outDir -Force | Out-Null
}

# Build classpath
$classpath = @(
    "$libDir/jakarta.servlet.jsp.jstl-3.0.1.jar",
    "$libDir/jakarta.servlet.jsp.jstl-api-3.0.0.jar",
    "$libDir/ojdbc7.jar"
) -join ";"

# Compile all Java files
Write-Host "Compiling Java files from $srcDir..."
$sourceFiles = Get-ChildItem -Path $srcDir -Filter "*.java" -ErrorAction SilentlyContinue

if ($sourceFiles.Count -eq 0) {
    Write-Error "No Java files found in $srcDir"
    exit 1
}

javac -cp "$classpath" -d "$outDir" $sourceFiles.FullName

if ($LASTEXITCODE -eq 0) {
    Write-Host "Compilation successful! Classes are in $outDir"
} else {
    Write-Host "Compilation failed with exit code $LASTEXITCODE"
    exit $LASTEXITCODE
}
