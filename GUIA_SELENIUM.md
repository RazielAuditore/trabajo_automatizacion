# 🚀 Guía de Uso de Selenium Actualizado

## Versión Actual
- **Selenium Java:** 4.27.0 (actualizado desde 4.15.0)
- **WebDriverManager:** 5.6.2 (descarga automática de ChromeDriver)

## Cómo Usar Selenium en el Proyecto

### 1. Configuración Automática

El proyecto ya está configurado con **WebDriverManager**, que descarga y configura ChromeDriver automáticamente. No necesitas descargar ChromeDriver manualmente.

### 2. Uso Básico en Step Definitions

En tus archivos de step definitions (`BusquedasLider.java`), Selenium ya está configurado:

```java
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

// WebDriverManager descarga ChromeDriver automáticamente
WebDriverManager.chromedriver().setup();

ChromeOptions options = new ChromeOptions();
options.addArguments("--start-maximized");
driver = new ChromeDriver(options);
```

### 3. Funcionalidades Principales de Selenium 4.27.0

#### Buscar Elementos
```java
// Por ID
WebElement elemento = driver.findElement(By.id("miId"));

// Por XPath
WebElement elemento = driver.findElement(By.xpath("//button[text()='Agregar']"));

// Por clase CSS
WebElement elemento = driver.findElement(By.className("miClase"));

// Por selector CSS
WebElement elemento = driver.findElement(By.cssSelector(".miClase button"));
```

#### Interacciones
```java
// Hacer clic
elemento.click();

// Escribir texto
elemento.sendKeys("texto");

// Presionar teclas
elemento.sendKeys(Keys.ENTER);

// Obtener texto
String texto = elemento.getText();

// Obtener atributos
String valor = elemento.getAttribute("href");
```

#### Esperas Explícitas
```java
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

// Esperar a que sea visible
WebElement elemento = wait.until(
    ExpectedConditions.visibilityOfElementLocated(By.id("miId"))
);

// Esperar a que sea clickeable
WebElement boton = wait.until(
    ExpectedConditions.elementToBeClickable(By.xpath("//button"))
);
```

#### JavaScript
```java
JavascriptExecutor js = (JavascriptExecutor) driver;

// Ejecutar JavaScript
js.executeScript("arguments[0].scrollIntoView(true);", elemento);

// Hacer clic con JavaScript
js.executeScript("arguments[0].click();", elemento);
```

### 4. Navegación
```java
// Ir a una URL
driver.get("https://www.lider.cl");

// Navegar hacia atrás
driver.navigate().back();

// Navegar hacia adelante
driver.navigate().forward();

// Refrescar página
driver.navigate().refresh();

// Obtener URL actual
String url = driver.getCurrentUrl();

// Obtener título
String titulo = driver.getTitle();
```

### 5. Manejo de Ventanas
```java
// Maximizar ventana
driver.manage().window().maximize();

// Obtener tamaño
Dimension size = driver.manage().window().getSize();

// Establecer tamaño
driver.manage().window().setSize(new Dimension(1920, 1080));
```

### 6. Ejecutar Tests

```bash
# Ejecutar todos los tests
.\mvnw.cmd test

# Ejecutar un test específico
.\mvnw.cmd test -Dtest=Runner

# Compilar sin ejecutar tests
.\mvnw.cmd clean compile
```

## Mejoras en Selenium 4.27.0

- ✅ Mejor rendimiento
- ✅ Soporte mejorado para Chrome más reciente
- ✅ Mejoras en la detección de elementos
- ✅ Mejor manejo de errores
- ✅ Compatibilidad con las últimas versiones de navegadores

## Notas Importantes

1. **WebDriverManager** descarga automáticamente la versión correcta de ChromeDriver según tu versión de Chrome
2. Las técnicas anti-detección ya están implementadas en `BusquedasLider.java`
3. El manejo del bot de detección está automatizado con esperas inteligentes
4. Todos los imports necesarios ya están en el proyecto

## Ejemplo Completo

```java
@When("busco un producto")
public void busco_un_producto() {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    
    // Buscar campo de búsqueda
    WebElement input = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//input[@type='search']")
        )
    );
    
    // Escribir y buscar
    input.sendKeys("arroz");
    input.sendKeys(Keys.ENTER);
    
    // Esperar resultados
    wait.until(
        ExpectedConditions.presenceOfElementLocated(
            By.xpath("//div[contains(@class, 'product')]")
        )
    );
}
```

## Solución de Problemas

Si tienes problemas:

1. **ChromeDriver no encontrado:** WebDriverManager lo descarga automáticamente
2. **Versión incompatible:** Actualiza Chrome a la última versión
3. **Elementos no encontrados:** Aumenta el tiempo de espera o verifica los selectores

---

**Última actualización:** 2025-11-07
**Versión Selenium:** 4.27.0

