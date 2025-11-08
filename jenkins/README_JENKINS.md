# 🚀 Configuración Jenkins CI/CD para Tests Selenium

## Descripción

Configuración de Jenkins para ejecutar automáticamente las pruebas automatizadas de Selenium en lider.cl como parte de una canalización de CI/CD (Integración Continua/Despliegue Continuo).

## 📋 Requisitos Previos

### En el servidor Jenkins:

1. **Jenkins instalado** (versión 2.400+)
2. **Plugins necesarios:**
   - Maven Integration Plugin
   - JUnit Plugin
   - HTML Publisher Plugin
   - Pipeline Plugin
   - Git Plugin (si usas Git)

3. **Herramientas configuradas:**
   - JDK 11 o superior
   - Maven 3.6+
   - Chrome/ChromeDriver (o usar Selenium Manager)

## 🔧 Configuración Paso a Paso

### Paso 1: Crear Pipeline en Jenkins

1. **Ir a Jenkins Dashboard**
2. **Click en "New Item"**
3. **Seleccionar "Pipeline"**
4. **Dar nombre:** `lider-cl-selenium-tests`
5. **Click en "OK"**

### Paso 2: Configurar Pipeline

1. **En la sección "Pipeline":**
   - **Definition:** Pipeline script from SCM
   - **SCM:** Git (o el sistema de control de versiones que uses)
   - **Repository URL:** URL de tu repositorio
   - **Branch:** `*/main` o `*/master`
   - **Script Path:** `jenkins/Jenkinsfile`

2. **Guardar configuración**

### Paso 3: Configurar Herramientas

1. **Ir a:** `Manage Jenkins` → `Global Tool Configuration`
2. **JDK:**
   - Name: `JDK11`
   - JAVA_HOME: `/ruta/a/jdk-11` (o usar instalación automática)
3. **Maven:**
   - Name: `Maven`
   - MAVEN_HOME: `/ruta/a/maven` (o usar instalación automática)

### Paso 4: Instalar Chrome en el servidor Jenkins

**Para Linux:**
```bash
# Instalar Chrome
wget https://dl.google.com/linux/direct/google-chrome-stable_current_amd64.deb
sudo dpkg -i google-chrome-stable_current_amd64.deb
sudo apt-get install -f
```

**Para Windows:**
- Instalar Chrome normalmente
- Asegurar que esté en el PATH

## 📝 Estructura del Pipeline

El `Jenkinsfile` incluye las siguientes etapas:

### 1. **Checkout**
- Obtiene el código del repositorio

### 2. **Build**
- Compila el proyecto con Maven
- Comando: `mvn clean compile`

### 3. **Test**
- Ejecuta todos los tests
- Comando: `mvn test`
- Publica reportes JUnit automáticamente

### 4. **Reportes**
- Genera reportes HTML
- Los publica en el dashboard de Jenkins

## 🎯 Ejecución

### Ejecución Manual:
1. Ir al pipeline en Jenkins
2. Click en "Build Now"

### Ejecución Automática:
- Se ejecuta automáticamente cuando hay cambios en el repositorio (si está configurado webhook)
- O según el schedule configurado

## 📊 Visualización de Resultados

### En Jenkins Dashboard:

1. **Vista del Pipeline:**
   - Muestra el estado de cada etapa
   - Verde = éxito, Rojo = fallo

2. **Reportes JUnit:**
   - Ir a: `Test Result`
   - Ver detalles de cada test

3. **Reportes HTML:**
   - Ir a: `Reporte de Tests Selenium`
   - Ver reporte completo con detalles

4. **Logs:**
   - Click en el build → `Console Output`
   - Ver logs completos de ejecución

## 🔄 Integración con Git

### Configurar Webhook (GitHub/GitLab):

1. **En el repositorio:**
   - Settings → Webhooks
   - Add webhook
   - URL: `http://jenkins-server:8080/github-webhook/`
   - Events: Push events

2. **En Jenkins:**
   - En la configuración del pipeline
   - Build Triggers → "GitHub hook trigger for GITScm polling"

## ⚙️ Configuración Avanzada

### Ejecutar Tests Específicos:

Modificar el `Jenkinsfile` en la etapa Test:
```groovy
stage('Test') {
    steps {
        sh 'mvn test -Dtest=BusquedaArrozTest'
    }
}
```

### Ejecutar en Paralelo:

```groovy
stage('Test') {
    parallel {
        stage('Test 1') {
            steps {
                sh 'mvn test -Dtest=BusquedaArrozTest'
            }
        }
        stage('Test 2') {
            steps {
                sh 'mvn test -Dtest=NavigationTest'
            }
        }
    }
}
```

### Variables de Entorno:

Agregar en la sección `environment`:
```groovy
environment {
    BASE_URL = 'https://www.lider.cl'
    TIMEOUT = '15'
    HEADLESS = 'true'  // Para ejecutar sin ventana
}
```

### Notificaciones:

Agregar al final del pipeline:
```groovy
post {
    success {
        emailext (
            subject: "✅ Tests Selenium - SUCCESS",
            body: "Los tests pasaron exitosamente",
            to: "tu-email@ejemplo.com"
        )
    }
    failure {
        emailext (
            subject: "❌ Tests Selenium - FAILED",
            body: "Algunos tests fallaron",
            to: "tu-email@ejemplo.com"
        )
    }
}
```

## 🐛 Troubleshooting

### Error: "ChromeDriver not found"
- Instalar Chrome en el servidor Jenkins
- O configurar ChromeDriver en el PATH

### Error: "Maven not found"
- Verificar que Maven esté configurado en Global Tool Configuration
- Verificar que el nombre coincida con el del Jenkinsfile

### Tests fallan en Jenkins pero no localmente
- Verificar que Chrome esté instalado
- Verificar permisos de ejecución
- Revisar logs en Console Output

### Timeout en tests
- Aumentar timeout en `BaseTest.java`
- O agregar más tiempo en el pipeline

## 📈 Métricas y Reportes

### Reportes Generados:

1. **JUnit XML:** `target/surefire-reports/*.xml`
2. **HTML Reports:** `target/surefire-reports/index.html`
3. **Logs:** Disponibles en Console Output

### Visualización:

- **Dashboard:** Vista general de todos los builds
- **Test Results:** Gráficos de éxito/fallo
- **Trend:** Tendencias a lo largo del tiempo

## 🔐 Seguridad

- Usar credenciales de Jenkins para datos sensibles
- No hardcodear passwords en el Jenkinsfile
- Usar Jenkins Credentials para URLs y tokens

## 📚 Referencias

- [Jenkins Pipeline Documentation](https://www.jenkins.io/doc/book/pipeline/)
- [Maven Plugin](https://plugins.jenkins.io/maven-plugin/)
- [JUnit Plugin](https://plugins.jenkins.io/junit/)

---

**Última actualización:** 2025-11-07

