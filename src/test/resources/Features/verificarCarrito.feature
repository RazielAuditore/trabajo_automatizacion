Feature: Verificar productos en el carrito
  Como usuario de lider.cl
  Quiero verificar los productos en mi carrito
  Para confirmar mi compra antes de finalizar

  Scenario: Verificar productos agregados al carrito
    Given Que puedo acceder a la pagina de lider
    When coloco en la barra de busqueda la palabra "arroz"
    And ejecuto la busqueda principal
    And agrego el primer producto al carrito
    When accedo al carrito de compras
    Then deberia ver los productos agregados
    And deberia ver el total de la compra


