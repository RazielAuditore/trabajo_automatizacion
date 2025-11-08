# 🔧 Guía: ChromeDriver - Descarga y Configuración

## ✅ Configuración Automática (Recomendada)

Tu proyecto ahora usa **WebDriverManager**, que descarga y configura ChromeDriver automáticamente.

### ¿Cómo funciona?

1. **WebDriverManager detecta tu versión de Chrome** instalada
2. **Descarga automáticamente** el ChromeDriver compatible
3. **Lo configura** para que Selenium lo use
4. **No necesitas hacer nada manualmente**

### Tu versión de Chrome

- **Chrome instalado:** 142.0.7444.135
- **ChromeDriver:** Se descarga automáticamente la versión compatible

### Primera ejecución

La primera vez que ejecutes una prueba, WebDriverManager:
- Descargará ChromeDriver automáticamente
- Lo guardará en una carpeta temporal
- Lo usará en todas las pruebas siguientes

Verás mensajes como:
```
[INFO] Using ChromeDriver 142.x.x.x (resolved driver for Chrome 142)
```

## 📥 Descarga Manual (Opcional)

Si prefieres descargar ChromeDriver manualmente:

### Paso 1: Verificar versión de Chrome

1. Abre Chrome
2. Ve a `chrome://version/`
3. Anota el número de versión (ej: 142.0.7444.135)

### Paso 2: Descargar ChromeDriver

1. Visita: https://googlechromelabs.github.io/chrome-for-testing/
2. Busca la versión que coincida con tu Chrome
3. Descarga `chromedriver-win64.zip` (para Windows)

### Paso 3: Extraer y configurar

1. Extrae el archivo ZIP
2. Copia `chromedriver.exe` a una carpeta (ej: `C:\chromedriver\`)
3. Agrega la carpeta al PATH del sistema:
   - Presiona `Win + R`, escribe `sysdm.cpl`
   - Ve a "Opciones avanzadas" → "Variables de entorno"
   - En "Variables del sistema", selecciona "Path" → "Editar"
   - Agrega la ruta donde está `chromedriver.exe`
   - Guarda los cambios

### Paso 4: Verificar instalación

Abre PowerShell y ejecuta:
```powershell
chromedriver --version
```

Deberías ver algo como:
```
ChromeDriver 142.0.xxxx.xx
```

## 🔄 Actualizar ChromeDriver

### Con WebDriverManager (Automático)

WebDriverManager actualiza ChromeDriver automáticamente cuando:
- Actualizas Chrome
- Hay una nueva versión disponible
- Ejecutas las pruebas

### Manualmente

Si descargaste ChromeDriver manualmente:
1. Descarga la nueva versión desde el sitio oficial
2. Reemplaza el archivo `chromedriver.exe` anterior
3. O actualiza la ruta en el PATH si cambiaste la ubicación

## ⚙️ Configuración en el Código

### Con WebDriverManager (Actual)

```java
// En BaseTest.java
WebDriverManager.chromedriver().setup();
ChromeDriver driver = new ChromeDriver(options);
```

### Sin WebDriverManager (Manual)

Si descargaste ChromeDriver manualmente y está en el PATH:

```java
// No necesitas WebDriverManager
// ChromeDriver se encuentra automáticamente en el PATH
ChromeDriver driver = new ChromeDriver(options);
```

### Especificar ruta manual

Si ChromeDriver está en una ubicación específica:

```java
System.setProperty("webdriver.chrome.driver", "C:\\chromedriver\\chromedriver.exe");
ChromeDriver driver = new ChromeDriver(options);
```

## 🐛 Solución de Problemas

### Error: "ChromeDriver not found"

**Solución con WebDriverManager:**
- Asegúrate de tener conexión a internet
- WebDriverManager necesita descargar ChromeDriver la primera vez
- Verifica que la dependencia esté en `pom.xml`

**Solución manual:**
- Verifica que `chromedriver.exe` esté en el PATH
- O especifica la ruta con `System.setProperty()`

### Error: "ChromeDriver version mismatch"

**Solución:**
- Actualiza Chrome a la última versión
- O descarga el ChromeDriver que coincida con tu versión de Chrome
- WebDriverManager lo hace automáticamente

### Error: "ChromeDriver executable not found"

**Solución:**
1. Verifica que el archivo existe: `C:\chromedriver\chromedriver.exe`
2. Verifica permisos (debe ser ejecutable)
3. Verifica que esté en el PATH del sistema

## 📊 Estado Actual

- ✅ **WebDriverManager configurado** - Descarga automática
- ✅ **Chrome detectado:** 142.0.7444.135
- ✅ **ChromeDriver:** Se descarga automáticamente al ejecutar pruebas

## 🎯 Recomendación

**Usa WebDriverManager** (ya está configurado):
- ✅ Automático y sin mantenimiento
- ✅ Siempre compatible con tu versión de Chrome
- ✅ Se actualiza automáticamente
- ✅ No necesitas configurar PATH

---

**Última actualización:** 2025-11-07

