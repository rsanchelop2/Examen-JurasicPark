$JB_BASE = [System.Environment]::GetFolderPath('ApplicationData') + "\JetBrains"
$output = "cuatro.txt"
$total = 0

# Borrar archivo anterior si existe
if (Test-Path $output) {
    Remove-Item $output
}

"Buscando proyectos recientes en versiones de IntelliJ IDEA..." | Out-File -FilePath $output
"" | Out-File -FilePath $output -Append

# Buscar en las versiones de IntelliJ IDEA instaladas
Get-ChildItem -Path $JB_BASE -Directory -Filter "IntelliJIdea20*" | ForEach-Object {
    $recentFile = "$($_.FullName)\options\recentProjects.xml"

    # Verificar si existe el archivo recentProjects.xml
    if (Test-Path $recentFile) {
        "---------------------------------------------" | Out-File -FilePath $output -Append
        "Proyectos en: $recentFile" | Out-File -FilePath $output -Append
        "---------------------------------------------" | Out-File -FilePath $output -Append

        $count = 0

        # Leer el contenido XML
        [xml]$xmlContent = Get-Content -Path $recentFile

        # Usar XPath para encontrar las entradas que cumplan con la condición
        # /application/component//entry[value/RecentProjectMetaInfo/@opened="true"]/@key
        $entries = $xmlContent.SelectNodes('/application/component//entry[value/RecentProjectMetaInfo[@opened="true"]]/@key')

        # Iterar sobre los resultados y guardarlos en el archivo de salida
        foreach ($entry in $entries) {
            $entry.Value | Out-File -FilePath $output -Append
            $count++
        }

        # Escribir el total de proyectos encontrados en esta versión
        "Total encontrados en esta versión: $count" | Out-File -FilePath $output -Append
        "" | Out-File -FilePath $output -Append

        $total += $count
    }
}

# Escribir el total de proyectos en todas las versiones
"---------------------------------------------" | Out-File -FilePath $output -Append
"TOTAL DE PROYECTOS ENCONTRADOS EN TODAS LAS VERSIONES: $total" | Out-File -FilePath $output -Append
"Resultados guardados en el archivo: $output" | Out-File -FilePath $output -Append
