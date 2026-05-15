Feature: Login en SauceDemo

  Scenario: Login exitoso
    Given que el usuario abre SauceDemo
    When ingresa sus credenciales
    Then debe visualizar el inventario

  Scenario: Login con self-healing de Healenium
    Given que el usuario abre SauceDemo
    When el locator del campo usuario cambia en el HTML
    And ingresa sus credenciales con healing
    Then debe visualizar el inventario