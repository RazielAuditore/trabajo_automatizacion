Feature: Ordenar resultados de busqueda
  Como usuario de lider.cl
  Quiero ordenar los resultados de busqueda
  Para encontrar productos segun mis preferencias

  Scenario: Ordenar productos por menor precio
    Given Que puedo acceder a la pagina de lider
    When coloco en la barra de busqueda la palabra "arroz"
    And ejecuto la busqueda principal
    Then deberia ver resultados de busqueda
    When ordeno los resultados por "Menor precio"
    Then los productos deberian estar ordenados de menor a mayor precio


