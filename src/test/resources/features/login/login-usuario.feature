@login
Feature: Inicio de sesion de usuario

  @smoke
  Scenario: Login exitoso con credenciales validas
    Given que el usuario esta en la pagina de login
    When inicia sesion con email "admin@biblioteca.com" y contrasena "Admin123"
    Then deberia ver el mensaje de bienvenida

  @regression
  Scenario: Login fallido con credenciales incorrectas
    Given que el usuario esta en la pagina de login
    When inicia sesion con email "noexiste@test.com" y contrasena "wrongpass"
    Then deberia ver el mensaje de error "Credenciales incorrectas"
