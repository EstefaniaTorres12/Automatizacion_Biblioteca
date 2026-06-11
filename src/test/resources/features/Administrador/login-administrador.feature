# language: es
@login @administrador
Caracteristica: Inicio de sesion de administrador

  @smoke
  Escenario: Login exitoso con credenciales validas
    Dado que el administrador esta en la pagina de login
    Cuando inicia sesion con email "admin@biblioteca.com" y contrasena "Admin123"
    Entonces deberia ver el mensaje de bienvenida

  @regression
  Escenario: Login fallido con credenciales incorrectas
    Dado que el administrador esta en la pagina de login
    Cuando inicia sesion con email "noexiste@test.com" y contrasena "wrongpass"
    Entonces deberia ver el mensaje de error "Credenciales incorrectas"

  @regression
  Escenario: Login usando tabla de datos
    Dado que el administrador esta en la pagina de login
    Cuando inicia sesion con las siguientes credenciales:
      | email                    | contrasena |
      | admin@biblioteca.com     | Admin123   |
    Entonces deberia ver el mensaje de bienvenida
