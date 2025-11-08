# 🔧 Guía: Usar Perfil de Usuario de Chrome para las Pruebas

## ¿Qué es y por qué usarlo?

Usar un **perfil de usuario de Chrome guardado** hace que las pruebas automatizadas parezcan más reales porque:

✅ **Tiene cookies guardadas** - El sitio web te reconoce como usuario conocido  
✅ **Tiene historial de navegación** - Parece un navegador usado regularmente  
✅ **Tiene extensiones instaladas** - Si tienes extensiones, estarán disponibles  
✅ **Tiene configuraciones personalizadas** - Idioma, temas, etc.  
✅ **Reduce detección de bots** - Los sitios web lo ven como un navegador "real"

## 📋 Pasos para Activar el Perfil

### Paso 1: Identificar tu perfil de Chrome

1. Abre Chrome normalmente
2. Ve a `chrome://version/` en la barra de direcciones
3. Busca la línea **"Profile Path"**
4. Verás algo como: `C:\Users\sebas\AppData\Local\Google\Chrome\User Data\Default`
5. El nombre del perfil es la última parte: `Default`, `Profile 1`, `Profile 2`, etc.

**O también puedes:**
- Abre Chrome
- Click en tu foto/icono de perfil (arriba a la derecha)
- Si ves "Perfil 1", "Perfil 2", etc., ese es el nombre

### Paso 2: Activar en el código

1. Abre `src/main/java/com/lider/config/BaseTest.java`
2. Busca estas líneas:
   ```java
   private static final boolean USE_USER_PROFILE = false;
   private static final String PROFILE_DIRECTORY = "Default";
   ```
3. Cambia a:
   ```java
   private static final boolean USE_USER_PROFILE = true;  // ← Cambia a true
   private static final String PROFILE_DIRECTORY = "Default"; // ← Ajusta si usas otro perfil
   ```

### Paso 3: Cerrar Chrome completamente

⚠️ **MUY IMPORTANTE**: Antes de ejecutar las pruebas:

1. **Cierra TODAS las ventanas de Chrome**
2. Verifica en el Administrador de Tareas que no hay procesos de Chrome ejecutándose
3. Si Chrome está abierto, Selenium no podrá usar el perfil y dará error

### Paso 4: Ejecutar las pruebas

```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-22"
.\mvnw.cmd test -Dtest=BusquedaArrozTest
```

## 🔍 Verificar qué perfil estás usando

Si tienes múltiples perfiles en Chrome:

1. Abre Chrome
2. Click en tu foto/icono (arriba a la derecha)
3. Verás los perfiles disponibles
4. El perfil "Default" es el principal
5. Si creaste perfiles adicionales, serán "Profile 1", "Profile 2", etc.

## ⚠️ Problemas Comunes

### Error: "Chrome is being controlled by automated test software"

**Solución**: Ya está resuelto con la configuración anti-detección, pero usar el perfil ayuda aún más.

### Error: "user data directory is already in use"

**Causa**: Chrome está abierto en otra ventana o proceso.

**Solución**:
1. Cierra TODAS las ventanas de Chrome
2. Abre el Administrador de Tareas (Ctrl+Shift+Esc)
3. Busca procesos de "chrome.exe"
4. Termina todos los procesos de Chrome
5. Vuelve a ejecutar las pruebas

### Error: "Profile not found"

**Causa**: El nombre del perfil no es correcto.

**Solución**:
1. Verifica el nombre exacto del perfil (ver Paso 1)
2. Ajusta `PROFILE_DIRECTORY` en `BaseTest.java`
3. Los nombres comunes son: `Default`, `Profile 1`, `Profile 2`

### El perfil no se carga correctamente

**Solución**:
1. Asegúrate de que Chrome esté completamente cerrado
2. Verifica que la ruta del perfil sea correcta
3. Prueba con el perfil "Default" primero

## 💡 Recomendaciones

### Crear un perfil específico para pruebas (Opcional)

Si quieres un perfil limpio solo para pruebas:

1. Abre Chrome
2. Click en tu foto/icono → "Administrar personas"
3. Click en "Agregar persona"
4. Crea un nuevo perfil (ej: "Pruebas Selenium")
5. Usa ese perfil en las pruebas cambiando `PROFILE_DIRECTORY`

### Ventajas de un perfil dedicado:
- No interfiere con tu navegación normal
- Puedes tener extensiones específicas para pruebas
- Configuración limpia y controlada

## 📝 Ejemplo de Configuración

```java
// En BaseTest.java
private static final boolean USE_USER_PROFILE = true;  // ← Activado
private static final String PROFILE_DIRECTORY = "Default"; // ← Perfil principal
```

## 🎯 Resultado Esperado

Cuando uses el perfil de usuario:

- ✅ El navegador se abre con tus extensiones (si las tienes)
- ✅ Tiene tus cookies guardadas
- ✅ Parece un navegador "real" usado por un humano
- ✅ Reduce significativamente la detección de bots
- ✅ Los sitios web te reconocen como usuario conocido

## 🔄 Volver a la Configuración Normal

Si quieres desactivar el uso del perfil:

```java
private static final boolean USE_USER_PROFILE = false; // ← Cambia a false
```

---

**Última actualización:** 2025-11-07

