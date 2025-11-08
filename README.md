# Suite de Pruebas Automatizadas - Lider.cl

Proyecto completo de automatización de pruebas para el sitio web lider.cl utilizando Selenium WebDriver con Java y JUnit 5.

## 📋 Contenido

1. [Configuración del Entorno](#configuración-del-entorno)
2. [Estructura del Proyecto](#estructura-del-proyecto)
3. [Funcionalidades Implementadas](#funcionalidades-implementadas)
4. [Ejecución de Pruebas](#ejecución-de-pruebas)
5. [Reportes](#reportes)
6. [Documentación](#documentación)

## 🚀 Configuración del Entorno

### Requisitos Previos

- Java JDK 11 o superior
- Maven 3.6+ (o usar Maven Wrapper incluido)
- Google Chrome instalado
- IDE (IntelliJ IDEA, Eclipse, VS Code)

### Instalación

1. Clonar o descargar el proyecto
2. Instalar dependencias:
```bash
cd selenium-java-project
mvn install
```

O usando Maven Wrapper:
```bash
.\mvnw.cmd install
```

## 📁 Estructura del Proyecto

```
selenium-java-project/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── lider/
│   │               ├── config/
│   │               │   └── BaseTest.java          # Clase base para tests
│   │               ├── pages/
│   │               │   ├── BasePage.java          # Página base con métodos comunes
│   │               │   ├── LoginPage.java         # Página de login/registro
│   │               │   ├── NavigationPage.java    # Navegación principal
│   │               │   ├── SearchPage.java        # Búsqueda y filtros
│   │               │   ├── ProductPage.java      # Página de producto
│   │               │   └── CartPage.java          # Carrito y despacho
│   │               └── utils/
│   │                   └── WaitHelper.java         # Utilidades de espera
│   └── test/
│       └── java/
│           └── com/
│               └── lider/
│                   └── tests/
│                       ├── LoginTest.java          # Tests de login/registro
│                       ├── NavigationTest.java     # Tests de navegación
│                       ├── SearchTest.java         # Tests de búsqueda
│                       ├── CartTest.java            # Tests de carrito
│                       ├── CompleteFlowTest.java  # Tests end-to-end
│                       └── TestSuite.java          # Suite de pruebas
├── pom.xml
└── README.md
```

## ✨ Funcionalidades Implementadas

### 1. Configuración del Entorno de Pruebas ✅
- Configuración de WebDriver con Chrome
- Clase base para todos los tests
- Manejo de timeouts y esperas
- Configuración de opciones del navegador

### 2. Automatización del Flujo de Registro/Login ✅
- **LoginPage.java**: Manejo de login y registro
- **LoginTest.java**: Pruebas de:
  - Acceso a página de login
  - Acceso a formulario de registro
  - Verificación de elementos de navegación

### 3. Pruebas de Navegación Principal ✅
- **NavigationPage.java**: Navegación entre secciones
- **NavigationTest.java**: Pruebas de:
  - Navegación a Supermercado
  - Navegación a Hogar
  - Navegación a Tecnología
  - Navegación a Ofertas
  - Verificación de títulos de página

### 4. Automatización de Búsqueda de Productos y Filtros ✅
- **SearchPage.java**: Búsqueda y aplicación de filtros
- **SearchTest.java**: Pruebas de:
  - Búsqueda básica de productos
  - Búsqueda de productos específicos
  - Aplicación de filtros (marca, precio)
  - Ordenamiento por precio
  - Selección de productos

### 5. Automatización del Flujo de Compra ✅
- **ProductPage.java**: Agregar productos al carrito
- **CartPage.java**: Gestión del carrito y métodos de despacho
- **CartTest.java**: Pruebas de:
  - Agregar productos al carrito
  - Verificación del carrito
  - Selección de método de despacho
  - Selección de método de retiro
  - Verificación de totales

### 6. Integración y Suite Completa ✅
- **CompleteFlowTest.java**: Flujos end-to-end completos
- **TestSuite.java**: Suite que agrupa todos los tests
- Ejecución integrada de todas las pruebas

## 🧪 Ejecución de Pruebas

### Ejecutar Todos los Tests

```bash
mvn test
```

O con Maven Wrapper:
```bash
.\mvnw.cmd test
```

### Ejecutar un Test Específico

```bash
mvn test -Dtest=LoginTest
mvn test -Dtest=NavigationTest
mvn test -Dtest=SearchTest
mvn test -Dtest=CartTest
mvn test -Dtest=CompleteFlowTest
```

### Ejecutar desde el IDE

1. Abrir el proyecto en IntelliJ IDEA o Eclipse
2. Navegar a `src/test/java/com/lider/tests/`
3. Click derecho en la clase de test → Run
4. O ejecutar `TestSuite.java` para ejecutar todos los tests

## 📊 Reportes

Los reportes de JUnit se generan automáticamente en:
```
target/surefire-reports/
```

Para ver los reportes:
```bash
# Después de ejecutar mvn test
cat target/surefire-reports/*.txt
```

## 📝 Notas Importantes

### Selectores XPath

Los selectores XPath utilizados son genéricos y pueden necesitar ajustes según la estructura real del sitio lider.cl. Se recomienda:

1. Inspeccionar el sitio web real
2. Actualizar los selectores en las clases Page Object
3. Verificar que los elementos coincidan con la estructura actual

### Datos de Prueba

- Los tests utilizan datos de prueba genéricos
- Para pruebas de login real, actualizar credenciales en `LoginTest.java`
- Los productos de búsqueda son ejemplos y pueden no existir

### Configuración del Navegador

Para ejecutar en modo headless (sin ventana del navegador), descomentar en `BaseTest.java`:
```java
options.addArguments("--headless");
```

## 🔧 Personalización

### Agregar Nuevos Tests

1. Crear nueva clase en `src/test/java/com/lider/tests/`
2. Extender `BaseTest`
3. Usar los Page Objects existentes
4. Agregar anotaciones JUnit

### Modificar Timeouts

Editar en `BaseTest.java`:
```java
protected static final int TIMEOUT = 15; // segundos
```

### Cambiar URL Base

Editar en `BaseTest.java`:
```java
protected static final String BASE_URL = "https://www.lider.cl";
```

## 📚 Dependencias Principales

- **Selenium WebDriver 4.15.0**: Automatización del navegador
- **JUnit 5.10.0**: Framework de testing
- **ExtentReports 5.1.1**: Generación de reportes
- **Log4j 2.21.1**: Logging

## 📝 Documentación de Tests

Para ver la documentación detallada de cada test, consulta:
- **[DOCUMENTACION_TESTS.md](DOCUMENTACION_TESTS.md)** - Documentación completa de todos los tests

### Tests Documentados

✅ **Test 1: Búsqueda Exitosa de Producto**
- Término: "Arroz"
- Estado: ✅ PASSED
- Ver detalles en [DOCUMENTACION_TESTS.md](DOCUMENTACION_TESTS.md#test-1-búsqueda-exitosa-de-producto)

## 🔄 CI/CD con Jenkins

Este proyecto está configurado para ejecutarse en **Jenkins** como parte de una canalización de CI/CD (Integración Continua/Despliegue Continuo).

### Configuración Jenkins

- **Jenkinsfile:** `jenkins/Jenkinsfile` - Pipeline completo
- **Documentación:** `jenkins/README_JENKINS.md` - Guía de configuración
- **Config ejemplo:** `jenkins/config.xml` - Configuración de ejemplo

### Características del Pipeline

✅ **Checkout automático** del código  
✅ **Compilación** con Maven  
✅ **Ejecución de tests** automatizados  
✅ **Generación de reportes** JUnit y HTML  
✅ **Notificaciones** de resultados  

### Ver Documentación Completa

Consulta **[jenkins/README_JENKINS.md](jenkins/README_JENKINS.md)** para:
- Instalación y configuración
- Pasos detallados de setup
- Configuración avanzada
- Troubleshooting

## 🐛 Troubleshooting

### ChromeDriver no encontrado
- Selenium 4+ descarga ChromeDriver automáticamente
- Asegúrate de tener Chrome instalado

### Tests fallan por selectores
- Inspecciona el sitio web real
- Actualiza los selectores XPath en las clases Page Object

### Timeout errors
- Aumenta el timeout en `BaseTest.java`
- Verifica la velocidad de conexión

## 👥 Contribución

Para contribuir al proyecto:
1. Fork el repositorio
2. Crea una rama para tu feature
3. Realiza los cambios
4. Ejecuta los tests
5. Crea un Pull Request

## 📄 Licencia

Este proyecto es para fines educativos y de prueba.

---

**Desarrollado para automatización de pruebas de lider.cl**
