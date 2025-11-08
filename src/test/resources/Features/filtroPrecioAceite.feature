Feature: Filtro de precio en busqueda de productos
  Como usuario de lider.cl
  Quiero aplicar filtros de precio
  Para encontrar productos dentro de mi presupuesto

  Scenario: Aplicar filtro de precio hasta $5.000 para Aceite
    Given Que puedo acceder a la pagina de lider
    When coloco en la barra de busqueda la palabra "Aceite"
    And ejecuto la busqueda principal
    Then deberia ver resultados de busqueda
    When aplico el filtro de precio "Precio hasta $5.000"
    Then deberia ver solo productos con precio menor o igual a 5000

