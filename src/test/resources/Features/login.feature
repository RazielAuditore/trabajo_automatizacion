Feature: Acceso a login en lider.cl
  Como usuario de lider.cl
  Quiero acceder a mi cuenta
  Para gestionar mis compras y datos

  Scenario: Acceder a la pagina de login
    Given Que puedo acceder a la pagina de lider
    When hago click en "Ingresar Cuenta"
    Then deberia ver el formulario de login


