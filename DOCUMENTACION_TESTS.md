# 📋 Documentación de Tests - Lider.cl

## Test 1: Búsqueda Exitosa de Producto

### Descripción
Verifica que al buscar un producto existente en lider.cl, se muestren resultados relevantes.

### Detalles del Test

**Archivo:** `src/test/java/com/lider/tests/BusquedaArrozTest.java`

**Clase:** `BusquedaArrozTest`

**Método:** `testBusquedaArroz()`

### Caso de Prueba

| Campo | Valor |
|-------|-------|
| **Nombre del Test** | Búsqueda exitosa de producto |
| **Objetivo** | Verificar que al buscar un producto existente, se muestren resultados relevantes |
| **Término de búsqueda** | "Arroz" |
| **Resultado esperado** | La página de resultados muestra productos que contienen la palabra "Arroz" en su nombre |
| **Prioridad** | Alta |
| **Tipo** | Funcional - Búsqueda |

### Pasos del Test

1. Abrir el navegador y navegar a `https://www.lider.cl`
2. Localizar el campo de búsqueda
3. Ingresar el término "Arroz"
4. Ejecutar la búsqueda (click en botón o Enter)
5. Verificar que se muestren resultados
6. Verificar que la URL contenga el término de búsqueda

### Criterios de Aceptación

✅ **PASO:** El test debe encontrar al menos 1 producto  
✅ **PASO:** La URL debe contener "lider.cl"  
✅ **PASO:** La URL debe contener el término de búsqueda en los parámetros

### Ejecución

#### Desde línea de comandos:
```bash
cd C:\Users\sebas\Desktop\selenium-java-project
$env:JAVA_HOME = "C:\Program Files\Java\jdk-22"
.\mvnw.cmd test -Dtest=BusquedaArrozTest
```

#### Desde IDE:
- Ejecutar la clase `BusquedaArrozTest.java`
- O ejecutar el método `testBusquedaArroz()`

### Resultados Esperados

**Salida exitosa:**
```
Productos encontrados: [número > 0]
URL actual: https://www.lider.cl/search?q=Arroz
Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

### Resultados Reales (Última Ejecución)

- **Fecha:** 2025-11-07
- **Productos encontrados:** 3
- **URL:** https://www.lider.cl/search?q=Arroz
- **Estado:** ✅ PASSED
- **Tiempo de ejecución:** ~31 segundos

### Evidencias

Los reportes se generan en:
```
target/surefire-reports/com.lider.tests.BusquedaArrozTest.txt
```

### Notas Técnicas

- **Timeout:** 15 segundos por defecto
- **Navegador:** Chrome (versión automática)
- **Selectores utilizados:**
  - Campo búsqueda: `//input[@type='search' or contains(@name, 'search')]`
  - Botón búsqueda: `//button[@type='submit' and contains(@class, 'search')]`
  - Productos: `//div[contains(@class, 'product') or contains(@class, 'item')]`

### Posibles Problemas

1. **No encuentra productos:**
   - Verificar que el sitio esté accesible
   - Revisar los selectores XPath
   - Aumentar el timeout si es necesario

2. **Timeout en búsqueda:**
   - Verificar conexión a internet
   - Aumentar timeout en `BaseTest.java`

3. **Elemento no encontrado:**
   - Inspeccionar el sitio real con DevTools
   - Actualizar selectores en `SearchPage.java`

### Ejecución en Jenkins CI/CD

Este test se ejecuta automáticamente en Jenkins como parte de la canalización de CI/CD.

**Configuración:**
- Pipeline: `jenkins/Jenkinsfile`
- Se ejecuta en cada commit/push
- Reportes disponibles en Jenkins Dashboard

Ver documentación completa: [jenkins/README_JENKINS.md](../jenkins/README_JENKINS.md)

---

## Próximos Tests a Documentar

- [ ] Test 2: Aplicación de filtros
- [ ] Test 3: Agregar producto al carrito
- [ ] Test 4: Selección de método de despacho
- [ ] Test 5: Flujo completo de compra

---

**Última actualización:** 2025-11-07

