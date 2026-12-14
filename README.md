# WinXP Launcher

Un launcher Android inspirado en Windows XP, hecho en Java y sin dependencias externas.

## Incluye
- Escritorio azul estilo XP, iconos y barra de tareas.
- Menú Inicio con accesos a las aplicaciones.
- Mi PC con almacenamiento interno y accesos a Ajustes.
- Bloc de notas con guardado local.
- Calculadora funcional.
- Paint sencillo para dibujar y borrar el lienzo.
- Papelera de reciclaje demostrativa.
- Pantalla «Acerca de».
- Se registra como aplicación de inicio (HOME). No reemplaza Android: es una interfaz/launcher.

## Compilar
El workflow de GitHub Actions compila un APK debug automáticamente al hacer push a `main`.
También se puede compilar localmente con JDK 17 y Android SDK:
```bash
gradle assembleDebug
```
APK: `app/build/outputs/apk/debug/app-debug.apk`

## Instalar y elegir
Instalá el APK, pulsá el botón Inicio/Home de Android y elegí **WinXP Launcher**. Para volver al launcher anterior, elegilo desde Ajustes > Apps predeterminadas > Aplicación de inicio (el nombre puede variar según Android).

## Crear repo desde Termux
Requiere `git` y GitHub CLI (`gh`) autenticado:
```bash
pkg update -y
pkg install git gh unzip -y
gh auth login
cd ~/storage/downloads
unzip WinXP-Launcher.zip
cd WinXP-Launcher
git init
git add .
git commit -m "Initial WinXP Launcher"
gh repo create WinXP-Launcher --public --source=. --remote=origin --push
```
Para un repositorio privado, reemplazá `--public` por `--private`.

El workflow se encuentra en `.github/workflows/android.yml`. Al terminar la ejecución, descargá el artefacto `WinXP-Launcher-debug-apk` desde la pestaña Actions.
