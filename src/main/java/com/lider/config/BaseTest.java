package com.lider.config;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected static final String BASE_URL = "https://www.lider.cl";
    protected static final int TIMEOUT = 15;
    
    // ============================================
    // CONFIGURACIÓN DE PERFIL DE USUARIO DE CHROME
    // ============================================
    // Usar un perfil de Chrome guardado hace que el navegador parezca más real
    // porque tiene cookies, historial, y configuraciones de un usuario real.
    // 
    // Para activarlo:
    // 1. Cambia USE_USER_PROFILE a true
    // 2. Ajusta PROFILE_DIRECTORY si usas otro perfil (Default, Profile 1, Profile 2, etc.)
    // 3. IMPORTANTE: Cierra TODAS las ventanas de Chrome antes de ejecutar las pruebas
    // ============================================
    private static final boolean USE_USER_PROFILE = false; // El perfil real puede causar problemas, usando configuración sin perfil
    private static final String PROFILE_DIRECTORY = "Default"; // "Default", "Profile 1", "Profile 2", etc.
    private static final int WAIT_FOR_MANUAL_INTERACTION = 10; // Segundos de espera para interacción manual (captcha, etc.)

    public void setUp() {
        // WebDriverManager descarga y configura ChromeDriver automáticamente
        // Detecta la versión de Chrome instalada y descarga el ChromeDriver compatible
        WebDriverManager.chromedriver().setup();
        
        ChromeOptions options = new ChromeOptions();
        
        // Configuración básica
        options.addArguments("--start-maximized");
        // options.addArguments("--headless"); // Descomenta para modo headless
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        
        // Configuración sin perfil de usuario (más compatible)
        // El perfil real de Chrome puede tener configuraciones que bloquean Selenium
        options.addArguments("--no-sandbox");
        
        System.out.println("🌐 La prueba abrirá Chrome, navegará a lider.cl");
        System.out.println("⏳ Esperando " + WAIT_FOR_MANUAL_INTERACTION + " segundos después de abrir lider.cl...");
        System.out.println("   (Si aparece captcha o bot de detección, resuélvelo durante este tiempo)");
        System.out.println("✅ Luego continuará automáticamente con la búsqueda");
        
        // Anti-detección de bots - Argumentos críticos
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", Arrays.asList("enable-automation"));
        options.setExperimentalOption("useAutomationExtension", false);
        
        // User-Agent real para parecer navegador normal
        options.addArguments("--user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
        
        // Argumentos adicionales para evitar detección
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--lang=es-ES,es");
        options.addArguments("--accept-lang=es-ES,es;q=0.9");
        
        // Preferencias para parecer más humano
        // Solo establecer preferencias si NO estamos usando perfil de usuario
        // (el perfil de usuario ya tiene sus propias preferencias)
        if (!USE_USER_PROFILE) {
            Map<String, Object> prefs = new HashMap<>();
            prefs.put("credentials_enable_service", false);
            prefs.put("profile.password_manager_enabled", false);
            prefs.put("profile.default_content_setting_values.notifications", 2);
            prefs.put("intl.accept_languages", "es-ES,es");
            options.setExperimentalOption("prefs", prefs);
        }
        
        driver = new ChromeDriver(options);
        
        // Ocultar la propiedad webdriver usando JavaScript
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("Object.defineProperty(navigator, 'webdriver', {get: () => undefined})");
        
        // Eliminar rastros de automatización adicionales
        js.executeScript("window.navigator.chrome = {runtime: {}};");
        js.executeScript("Object.defineProperty(navigator, 'plugins', {get: () => [1, 2, 3, 4, 5]});");
        js.executeScript("Object.defineProperty(navigator, 'languages', {get: () => ['es-ES', 'es', 'en']});");
        
        wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));
        
        // Navegar a lider.cl
        System.out.println("🌐 Navegando a " + BASE_URL + "...");
        driver.get(BASE_URL);
        
        // Esperar un momento para que la página cargue completamente
        // y dar tiempo para resolver captcha si aparece
        try {
            System.out.println("⏳ Esperando " + WAIT_FOR_MANUAL_INTERACTION + " segundos...");
            System.out.println("   Puedes resolver captcha o interactuar con la página durante este tiempo");
            Thread.sleep(WAIT_FOR_MANUAL_INTERACTION * 1000);
            System.out.println("✅ Continuando con la prueba...");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public WebDriver getDriver() {
        return driver;
    }

    public WebDriverWait getWait() {
        return wait;
    }
}

