Feature: Navegacion principal en lider.cl
  Como usuario de lider.cl
  Quiero navegar por las diferentes secciones
  Para acceder a las categorias y servicios disponibles

  Scenario: Navegar a Supermercado
    Given Que puedo acceder a la pagina de lider
    When hago click en "Ir a Supermercado"
    Then deberia estar en la pagina de supermercado

  Scenario: Acceder a menu de Categorias
    Given Que puedo acceder a la pagina de lider
    When hago click en "Categorias"
    Then deberia ver el menu de categorias


