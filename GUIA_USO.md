# 📖 Guía de Uso - Suite de Pruebas Lider.cl

## 🚀 Inicio Rápido

### Opción 1: Ejecutar desde PowerShell/CMD

1. **Abrir terminal en la carpeta del proyecto:**
```powershell
cd C:\Users\sebas\Desktop\selenium-java-project
```

2. **Configurar JAVA_HOME (si es necesario):**
```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-22"
```

3. **Ejecutar TODOS los tests:**
```powershell
.\mvnw.cmd test
```

### Opción 2: Ejecutar un test específico

```powershell
# Test de Login
.\mvnw.cmd test -Dtest=LoginTest

# Test de Navegación
.\mvnw.cmd test -Dtest=NavigationTest

# Test de Búsqueda
.\mvnw.cmd test -Dtest=SearchTest

# Test de Carrito
.\mvnw.cmd test -Dtest=CartTest

# Test completo end-to-end
.\mvnw.cmd test -Dtest=CompleteFlowTest
```

### Opción 3: Ejecutar desde un IDE

#### IntelliJ IDEA:
1. Abre el proyecto: `File → Open → selecciona la carpeta selenium-java-project`
2. Espera a que Maven descargue las dependencias
3. Ve a `src/test/java/com/lider/tests/`
4. Click derecho en cualquier test → `Run 'TestName'`
5. O ejecuta `TestSuite.java` para todos los tests

#### Eclipse:
1. Importa el proyecto: `File → Import → Existing Maven Projects`
2. Selecciona la carpeta `selenium-java-project`
3. Click derecho en el proyecto → `Run As → Maven test`
4. O ejecuta individualmente cada test class

#### VS Code:
1. Abre la carpeta del proyecto
2. Instala extensiones: Java Extension Pack, Test Runner for Java
3. Ve a la clase de test y click en "Run Test" arriba del método

## 📊 Ver Resultados

Después de ejecutar los tests, los reportes están en:
```
target/surefire-reports/
```

Para ver el reporte:
```powershell
# Ver reporte en consola
cat target/surefire-reports/*.txt

# O abre el archivo HTML en el navegador
start target/surefire-reports/index.html
```

## 🔧 Comandos Útiles

### Compilar sin ejecutar tests:
```powershell
.\mvnw.cmd compile
```

### Limpiar y compilar:
```powershell
.\mvnw.cmd clean compile
```

### Instalar dependencias:
```powershell
.\mvnw.cmd install
```

### Ver qué tests hay:
```powershell
.\mvnw.cmd test -Dtest=*Test
```

## ⚙️ Configuración

### Cambiar timeout (tiempo de espera):
Edita `src/main/java/com/lider/config/BaseTest.java`:
```java
protected static final int TIMEOUT = 15; // Cambia este valor
```

### Ejecutar en modo headless (sin ventana):
Edita `src/main/java/com/lider/config/BaseTest.java`:
```java
// Descomenta esta línea:
options.addArguments("--headless");
```

### Cambiar URL:
Edita `src/main/java/com/lider/config/BaseTest.java`:
```java
protected static final String BASE_URL = "https://www.lider.cl";
```

## 🐛 Solución de Problemas

### Error: "JAVA_HOME not found"
```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-22"
```

### Error: "ChromeDriver not found"
- Selenium 4+ lo descarga automáticamente
- Asegúrate de tener Chrome instalado

### Tests fallan por selectores
- Abre lider.cl en el navegador
- Inspecciona los elementos (F12)
- Actualiza los selectores XPath en las clases Page Object

### Error de compilación
```powershell
.\mvnw.cmd clean install
```

## 📝 Ejemplo de Ejecución Completa

```powershell
# 1. Ir al proyecto
cd C:\Users\sebas\Desktop\selenium-java-project

# 2. Configurar Java
$env:JAVA_HOME = "C:\Program Files\Java\jdk-22"

# 3. Limpiar y compilar
.\mvnw.cmd clean compile

# 4. Ejecutar todos los tests
.\mvnw.cmd test

# 5. Ver resultados
cat target/surefire-reports/*.txt
```

## 🎯 Próximos Pasos

1. **Ejecuta un test simple primero:**
   ```powershell
   .\mvnw.cmd test -Dtest=NavigationTest
   ```

2. **Observa el navegador** mientras se ejecutan los tests

3. **Revisa los reportes** en `target/surefire-reports/`

4. **Ajusta los selectores** si es necesario según la estructura real de lider.cl

¡Listo para usar! 🚀

