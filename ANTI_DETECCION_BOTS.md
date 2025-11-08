# 🛡️ Configuración Anti-Detección de Bots

## Problema
Al ejecutar las pruebas automatizadas en lider.cl, el sitio web detecta que es un bot automatizado y muestra un captcha o bloquea el acceso.

## Solución Implementada

Se han agregado múltiples técnicas anti-detección en la configuración de ChromeDriver para que el navegador parezca un navegador real y no un bot automatizado.

## Cambios Realizados

### 1. Archivo: `src/main/java/com/lider/config/BaseTest.java`

Se actualizó la configuración de ChromeOptions con las siguientes mejoras:

#### Argumentos Anti-Detección:
- `--disable-blink-features=AutomationControlled`: Desactiva las características de automatización visibles
- `excludeSwitches: ["enable-automation"]`: Excluye el switch de automatización
- `useAutomationExtension: false`: Desactiva la extensión de automatización

#### User-Agent Real:
- Se configuró un User-Agent que simula un navegador Chrome real en Windows

#### Argumentos Adicionales:
- `--no-sandbox`: Necesario para algunos entornos
- `--disable-dev-shm-usage`: Evita problemas de memoria compartida
- `--lang=es-ES,es`: Configura el idioma en español
- `--accept-lang=es-ES,es;q=0.9`: Acepta idioma español

#### Preferencias del Navegador:
- Desactiva el servicio de credenciales
- Desactiva el administrador de contraseñas
- Configura notificaciones
- Establece idioma español

#### JavaScript Anti-Detección:
Después de inicializar el driver, se ejecutan scripts JavaScript para:
- Ocultar la propiedad `navigator.webdriver` (la principal señal de detección)
- Simular `navigator.chrome` con un objeto runtime
- Simular plugins del navegador
- Configurar idiomas del navegador

### 2. Archivo: `src/main/java/com/example/App.java`

Se aplicaron las mismas técnicas anti-detección para mantener consistencia.

## Cómo Funciona

1. **Al iniciar ChromeDriver**: Se configuran opciones que ocultan señales de automatización
2. **Después de cargar la página**: Se ejecutan scripts JavaScript que modifican propiedades del navegador que los sitios web usan para detectar bots
3. **Resultado**: El navegador parece un navegador real, no un bot automatizado

## Técnicas Utilizadas

### ✅ Desactivación de Automation Flags
```java
options.addArguments("--disable-blink-features=AutomationControlled");
options.setExperimentalOption("excludeSwitches", Arrays.asList("enable-automation"));
options.setExperimentalOption("useAutomationExtension", false);
```

### ✅ Ocultación de navigator.webdriver
```java
js.executeScript("Object.defineProperty(navigator, 'webdriver', {get: () => undefined})");
```

### ✅ Simulación de Navegador Real
- User-Agent real
- Plugins simulados
- Chrome runtime simulado
- Idiomas configurados

## Pruebas

Para verificar que funciona:

1. Ejecuta un test:
   ```powershell
   $env:JAVA_HOME = "C:\Program Files\Java\jdk-22"
   .\mvnw.cmd test -Dtest=BusquedaArrozTest
   ```

2. Observa el navegador durante la ejecución:
   - No debería aparecer el mensaje "Chrome está siendo controlado por software automatizado"
   - No debería aparecer captcha o bloqueo de bots

## Notas Importantes

⚠️ **Limitaciones:**
- Estas técnicas reducen significativamente la detección, pero no garantizan el 100% de éxito
- Algunos sitios web tienen sistemas de detección muy avanzados
- Si el sitio sigue detectando, puede ser necesario:
  - Agregar delays aleatorios entre acciones
  - Usar perfiles de usuario reales
  - Implementar rotación de User-Agents
  - Usar proxies

💡 **Recomendaciones:**
- Si aún hay problemas, considera agregar pequeños delays aleatorios entre acciones
- Evita ejecutar demasiadas pruebas en poco tiempo (puede parecer sospechoso)
- Considera usar perfiles de Chrome guardados para parecer más humano

## Actualización de User-Agent

Si necesitas actualizar el User-Agent a una versión más reciente de Chrome:

1. Abre Chrome normalmente
2. Ve a `chrome://version/` en la barra de direcciones
3. Copia el User-Agent que aparece
4. Actualiza la línea en `BaseTest.java`:
   ```java
   options.addArguments("--user-agent=TU_USER_AGENT_AQUI");
   ```

## Referencias

- [Selenium ChromeOptions Documentation](https://www.selenium.dev/documentation/webdriver/browsers/chrome/)
- [Chrome DevTools Protocol](https://chromedevtools.github.io/devtools-protocol/)

---

**Última actualización:** 2025-11-07

