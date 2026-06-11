@administrador
Feature: Gestion de usuarios por administrador

  @smoke @pendiente
  Scenario: Administrador visualiza lista de usuarios
    Given que el administrador esta autenticado en el sistema
    When accede al modulo de gestion de usuarios
    Then deberia ver la lista de usuarios registrados

  @regression @pendiente
  Scenario: Administrador crea un nuevo usuario cliente
    Given que el administrador esta autenticado en el sistema
    When crea un nuevo usuario con rol "Cliente"
    Then el usuario deberia aparecer en la lista de usuarios
