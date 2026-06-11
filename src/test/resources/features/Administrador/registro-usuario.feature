# language: es
@registro @administrador
Caracteristica: Registro de nuevo usuario

  @smoke
  Escenario: Registro exitoso con datos validos
    Dado que el administrador esta en la pagina de registro
    Cuando completa el formulario de registro con los siguientes datos:
      | nombre | apellido | email               | contrasena | telefono   |
      | Juan   | Perez    | juan@biblioteca.com | Pass123!   | 3001234567 |
    Entonces deberia ver el mensaje de registro exitoso

  @regression
  Escenario: Registro fallido con email ya registrado
    Dado que el administrador esta en la pagina de registro
    Cuando completa el formulario de registro con los siguientes datos:
      | nombre | apellido | email                | contrasena | telefono   |
      | Maria  | Lopez    | admin@biblioteca.com | Pass123!   | 3009876543 |
    Entonces deberia ver el error de registro "El email ya esta registrado"

  @regression
  Escenario: Registro fallido con contrasena invalida
    Dado que el administrador esta en la pagina de registro
    Cuando completa el formulario de registro con los siguientes datos:
      | nombre | apellido | email              | contrasena | telefono   |
      | Carlos | Ruiz     | carlos@test.com    | 123        | 3005551234 |
    Entonces deberia ver el error de registro "La contrasena debe tener al menos 8 caracteres"
