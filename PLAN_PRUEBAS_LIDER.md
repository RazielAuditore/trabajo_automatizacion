# 📋 Plan de Pruebas Automatizadas - Lider.cl

## 🎯 Objetivo
Automatizar pruebas funcionales para el sitio web lider.cl usando Selenium WebDriver, Java y Cucumber (BDD).

## 📊 Análisis del Sitio Web

Basado en la estructura observada de lider.cl:

### Elementos Principales Identificados:
1. **Header/Navegación:**
   - Logo "Mundo Lider"
   - Botón "Categorías"
   - Barra de búsqueda
   - "Ingresar Cuenta" (Login)
   - Carrito de compras

2. **Navegación Secundaria:**
   - "Ir a Supermercado"
   - "Vende con nosotros"
   - "Tarjeta Lider Bci"
   - "Mi Club"
   - "Centro de ayuda"

3. **Página de Búsqueda:**
   - Filtros laterales (Precio, Marca, Categoría, etc.)
   - Resultados de búsqueda con productos
   - Opción de ordenamiento
   - Botones "+ Agregar" en productos

4. **Productos:**
   - Imagen del producto
   - Nombre/Marca
   - Precio (regular y oferta)
   - Botón de agregar al carrito

---

## 🧪 Plan de Pruebas

### Fase 1: Configuración Base ✅
- [x] Estructura del proyecto con Cucumber
- [x] Configuración de WebDriver
- [x] Step Definitions básicos
- [x] Runner de Cucumber

### Fase 2: Pruebas de Búsqueda 🔄

#### Test 1: Búsqueda Básica de Producto
**Feature:** `busquedaBasica.feature`
```
Scenario: Buscar un producto existente
  Given Que puedo acceder a la pagina de lider
  When coloco en la barra de busqueda la palabra "arroz"
  And ejecuto la busqueda principal
  Then deberia ver resultados de busqueda
  And deberia ver al menos un producto en los resultados
```

**Step Definitions:** `BusquedasLider.java`
- ✅ `@Given` - Acceder a lider.cl
- ✅ `@When` - Escribir en barra de búsqueda
- ✅ `@And` - Ejecutar búsqueda
- ✅ `@Then` - Verificar resultados

#### Test 2: Búsqueda con Filtros
**Feature:** `busquedaConFiltros.feature`
```
Scenario: Aplicar filtro de precio en búsqueda
  Given Que puedo acceder a la pagina de lider
  When busco el producto "Aceite"
  And abro el panel de filtros
  And aplico el filtro de precio "hasta $5.000"
  And aplico los filtros seleccionados
  Then deberia ver productos filtrados
  And todos los productos deberian tener precio menor o igual a 5000
```

**Nuevos Step Definitions necesarios:**
- `@When` - Buscar producto
- `@And` - Abrir panel de filtros
- `@And` - Aplicar filtro de precio
- `@And` - Aplicar filtros
- `@Then` - Verificar productos filtrados
- `@And` - Validar precios

#### Test 3: Búsqueda con Filtro de Marca
**Feature:** `busquedaFiltroMarca.feature`
```
Scenario: Filtrar productos por marca
  Given Que puedo acceder a la pagina de lider
  When busco el producto "arroz"
  And abro el panel de filtros
  And aplico el filtro de marca "Tucapel"
  And aplico los filtros seleccionados
  Then deberia ver solo productos de la marca "Tucapel"
```

### Fase 3: Pruebas de Navegación 📍

#### Test 4: Navegación a Categorías
**Feature:** `navegacionCategorias.feature`
```
Scenario: Navegar a categoría Supermercado
  Given Que puedo acceder a la pagina de lider
  When hago click en "Ir a Supermercado"
  Then deberia estar en la pagina de supermercado
```

#### Test 5: Navegación desde Header
**Feature:** `navegacionHeader.feature`
```
Scenario: Acceder a diferentes secciones desde header
  Given Que puedo acceder a la pagina de lider
  When hago click en "Categorías"
  Then deberia ver el menu de categorias
```

### Fase 4: Pruebas de Carrito de Compras 🛒

#### Test 6: Agregar Producto al Carrito
**Feature:** `agregarAlCarrito.feature`
```
Scenario: Agregar un producto al carrito desde resultados de búsqueda
  Given Que puedo acceder a la pagina de lider
  When busco el producto "arroz"
  And ejecuto la busqueda principal
  And hago click en el boton "Agregar" del primer producto
  Then el producto deberia agregarse al carrito
  And el contador del carrito deberia mostrar "1"
```

#### Test 7: Verificar Carrito
**Feature:** `verificarCarrito.feature`
```
Scenario: Verificar productos en el carrito
  Given Que tengo productos en el carrito
  When accedo al carrito de compras
  Then deberia ver los productos agregados
  And deberia ver el total de la compra
```

### Fase 5: Pruebas de Login/Registro 👤

#### Test 8: Acceso a Login
**Feature:** `login.feature`
```
Scenario: Acceder a la pagina de login
  Given Que puedo acceder a la pagina de lider
  When hago click en "Ingresar Cuenta"
  Then deberia ver el formulario de login
```

### Fase 6: Pruebas de Ordenamiento 🔄

#### Test 9: Ordenar Resultados
**Feature:** `ordenarResultados.feature`
```
Scenario: Ordenar productos por precio
  Given Que busco el producto "arroz"
  And veo los resultados de busqueda
  When ordeno los resultados por "Menor precio"
  Then los productos deberian estar ordenados de menor a mayor precio
```

---

## 📁 Estructura de Archivos Propuesta

```
src/test/
├── java/
│   ├── DefinicionPasos/
│   │   ├── BusquedasLider.java          ✅ (Ya creado)
│   │   ├── FiltrosLider.java            (Nuevo - para filtros)
│   │   ├── CarritoLider.java            (Nuevo - para carrito)
│   │   ├── NavegacionLider.java         (Nuevo - para navegación)
│   │   └── LoginLider.java              (Nuevo - para login)
│   └── Ejecutador/
│       └── Runner.java                   ✅ (Ya creado)
└── resources/
    └── Features/
        ├── pasosBusqueda.feature        ✅ (Ya creado)
        ├── busquedaConFiltros.feature   (Nuevo)
        ├── busquedaFiltroMarca.feature  (Nuevo)
        ├── navegacionCategorias.feature (Nuevo)
        ├── agregarAlCarrito.feature     (Nuevo)
        ├── verificarCarrito.feature     (Nuevo)
        ├── login.feature                 (Nuevo)
        └── ordenarResultados.feature     (Nuevo)
```

---

## 🎯 Priorización de Pruebas

### Alta Prioridad (MVP):
1. ✅ Búsqueda básica de producto
2. 🔄 Búsqueda con filtro de precio
3. Agregar producto al carrito
4. Verificar carrito

### Media Prioridad:
5. Búsqueda con filtro de marca
6. Ordenar resultados
7. Navegación a categorías

### Baja Prioridad:
8. Login/Registro
9. Navegación completa del header
10. Pruebas de múltiples filtros combinados

---

## 🔧 Selectores Identificados (Basados en la estructura real)

### Barra de Búsqueda:
- Input: `//input[@type='search']` o `//input[contains(@placeholder, 'Buscar')]`
- Botón buscar: `//button[contains(@class, 'search')]` o Enter

### Filtros:
- Panel filtros: `//div[contains(@class, 'filter')]` o `//button[contains(text(), 'Filtros')]`
- Filtro Precio: `//div[contains(text(), 'Precio')]` o `//label[contains(text(), 'Precio')]`
- Filtro Marca: `//div[contains(text(), 'Marca')]` o `//label[contains(text(), 'Marca')]`
- Botón Aplicar: `//button[contains(text(), 'Aplicar')]`

### Productos:
- Lista productos: `//div[contains(@class, 'product')]` o `//article`
- Precio: `//span[contains(@class, 'price')]` o `//div[contains(@class, 'precio')]`
- Botón Agregar: `//button[contains(text(), 'Agregar')]` o `//button[contains(@class, 'add')]`

### Carrito:
- Icono carrito: `//button[contains(@aria-label, 'carrito')]` o `//a[contains(@href, 'carrito')]`
- Contador: `//span[contains(@class, 'badge')]` o `//span[contains(@class, 'count')]`

### Navegación:
- "Ir a Supermercado": `//a[contains(text(), 'Supermercado')]` o `//button[contains(text(), 'Supermercado')]`
- "Categorías": `//button[contains(text(), 'Categorías')]`
- "Ingresar Cuenta": `//a[contains(text(), 'Ingresar')]` o `//button[contains(text(), 'Ingresar')]`

---

## 📝 Próximos Pasos

### Paso 1: Completar Step Definitions Actuales
- [x] Implementar `@Given` - Acceder a lider.cl
- [x] Implementar `@When` - Escribir en búsqueda
- [x] Implementar `@And` - Ejecutar búsqueda
- [x] Implementar `@Then` - Verificar resultados

### Paso 2: Crear Step Definitions para Filtros
- [ ] `@When` - Buscar producto
- [ ] `@And` - Abrir panel de filtros
- [ ] `@And` - Aplicar filtro de precio por texto
- [ ] `@And` - Aplicar filtro de marca
- [ ] `@And` - Aplicar filtros seleccionados
- [ ] `@Then` - Verificar productos filtrados
- [ ] `@And` - Validar precios <= máximo

### Paso 3: Crear Step Definitions para Carrito
- [ ] `@When` - Click en botón "Agregar"
- [ ] `@Then` - Verificar producto en carrito
- [ ] `@And` - Verificar contador del carrito
- [ ] `@When` - Acceder al carrito
- [ ] `@Then` - Ver productos en carrito
- [ ] `@And` - Ver total de compra

### Paso 4: Crear Features
- [ ] `busquedaConFiltros.feature`
- [ ] `busquedaFiltroMarca.feature`
- [ ] `agregarAlCarrito.feature`
- [ ] `verificarCarrito.feature`
- [ ] `ordenarResultados.feature`

### Paso 5: Ejecutar y Validar
- [ ] Ejecutar todos los tests
- [ ] Ajustar selectores según estructura real
- [ ] Validar que todos los escenarios pasen

---

## 🎨 Mejores Prácticas a Seguir

1. **Page Object Pattern:** Crear clases para cada página/sección
2. **Reutilización:** Step definitions reutilizables
3. **Selectores Robustos:** Usar múltiples estrategias (XPath, CSS, ID)
4. **Esperas Explícitas:** Usar WebDriverWait en lugar de Thread.sleep
5. **Limpieza:** Cerrar navegador después de cada escenario
6. **Reportes:** Generar reportes HTML de Cucumber

---

## 📊 Métricas de Éxito

- ✅ Todos los escenarios pasan
- ✅ Cobertura de funcionalidades principales
- ✅ Tiempo de ejecución razonable (< 5 min para suite completa)
- ✅ Reportes claros y legibles

---

**Última actualización:** 2025-11-07

