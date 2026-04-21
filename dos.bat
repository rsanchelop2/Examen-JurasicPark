@echo off
setlocal enabledelayedexpansion

:: Ejecutar el archivo tres.bat
call .\tres.bat > nul

:: Ejecutar el archivo cuatro.bat
call .\cuatro.bat > nul

:: Agregar todos los archivos al repositorio
git add .

:: Confirmar los cambios
git commit -m "punto de control"

