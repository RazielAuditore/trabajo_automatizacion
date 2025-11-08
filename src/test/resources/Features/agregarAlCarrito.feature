Feature: Agregar producto al carrito
  Como usuario de lider.cl
  Quiero agregar productos al carrito
  Para poder realizar una compra

  Scenario: Agregar Leche Entera 1L al carrito
    Given Que puedo acceder a la pagina de lider
    When coloco en la barra de busqueda la palabra "Leche Entera 1L"
    And ejecuto la busqueda principal
    Then deberia ver resultados de busqueda
    When agrego el primer producto al carrito
    Then deberia ver el producto en el carrito
    And el contador del carrito deberia actualizarse
    And el precio y cantidad del producto deberian ser correctos

