Feature: Busqueda de productos en lider.cl
  Como usuario de lider.cl
  Quiero buscar productos
  Para encontrar lo que necesito

  Scenario: Buscar arroz en lider.cl
    Given Que puedo acceder a la pagina de lider
    When coloco en la barra de busqueda la palabra "arroz"
    And ejecuto la busqueda principal
    Then deberia ver resultados de busqueda
    And deberia ver al menos un producto en los resultados
