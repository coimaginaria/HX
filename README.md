# Panel HX (Android)

App Android del "Panel del equipo" de Human Experience. Abre el dashboard (claude.ai) en una WebView, con el ojo de HX como ícono.

- Compilar: Actions > "Build APK" > Run workflow. El APK queda como artefacto `panel-hx-apk`.
- Instalar: descargar `app-debug.apk` en el Android y permitir la instalación de fuentes desconocidas.
- Las actualizaciones se instalan encima de la versión anterior (firma fija en `app/hx-panel.keystore`).
- La app abre el panel en el Chrome del teléfono (Custom Tab), usando el mismo enlace y la sesión que el navegador ya tenga.
- URL del panel: `app/src/main/java/com/humanslatam/panel/MainActivity.java`.
- Ícono: `app/src/main/res/drawable/ic_launcher_foreground.xml` (ojo del sistema de diseño HX); referencia en `icono-panel-hx.svg`.
