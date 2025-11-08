package com.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class App {
    public static void main(String[] args) {
        // Configurar ChromeDriver con anti-detección
        ChromeOptions options = new ChromeOptions();
        // options.addArguments("--headless"); // Descomenta para modo headless
        
        // Anti-detección de bots
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", Arrays.asList("enable-automation"));
        options.setExperimentalOption("useAutomationExtension", false);
        options.addArguments("--user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--lang=es-ES,es");
        
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("intl.accept_languages", "es-ES,es");
        options.setExperimentalOption("prefs", prefs);
        
        WebDriver driver = new ChromeDriver(options);
        
        // Ocultar propiedad webdriver
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("Object.defineProperty(navigator, 'webdriver', {get: () => undefined})");
        js.executeScript("window.navigator.chrome = {runtime: {}};");
        js.executeScript("Object.defineProperty(navigator, 'plugins', {get: () => [1, 2, 3, 4, 5]});");
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        try {
            System.out.println("=== Analizando lider.cl ===\n");
            
            // Navegar a lider.cl
            driver.get("https://www.lider.cl");
            Thread.sleep(3000);
            
            // Información básica
            System.out.println("Título: " + driver.getTitle());
            System.out.println("URL actual: " + driver.getCurrentUrl());
            System.out.println("Tamaño de ventana: " + driver.manage().window().getSize());
            
            // Buscar elementos comunes
            try {
                List<WebElement> links = driver.findElements(By.tagName("a"));
                System.out.println("\nTotal de enlaces encontrados: " + links.size());
                
                // Mostrar primeros 10 enlaces
                System.out.println("\nPrimeros 10 enlaces:");
                for (int i = 0; i < Math.min(10, links.size()); i++) {
                    String href = links.get(i).getAttribute("href");
                    String text = links.get(i).getText();
                    if (href != null && !href.isEmpty()) {
                        System.out.println((i+1) + ". " + text + " -> " + href);
                    }
                }
            } catch (Exception e) {
                System.out.println("Error al buscar enlaces: " + e.getMessage());
            }
            
            // Buscar imágenes
            try {
                List<WebElement> images = driver.findElements(By.tagName("img"));
                System.out.println("\nTotal de imágenes: " + images.size());
            } catch (Exception e) {
                System.out.println("Error al buscar imágenes: " + e.getMessage());
            }
            
            Thread.sleep(5000);
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}

