# language: es
@busqueda @administrador
Caracteristica: Busqueda de libros en la biblioteca

  @smoke
  Escenario: Busqueda exitosa por titulo
    Dado que el administrador esta en la pagina de busqueda
    Cuando busca el libro "Don Quijote"
    Entonces deberia ver resultados de busqueda

  @regression
  Escenario: Busqueda que incluye titulo especifico
    Dado que el administrador esta en la pagina de busqueda
    Cuando busca el libro "Cien anos de soledad"
    Entonces el resultado deberia incluir "Cien anos de soledad"

  @regression
  Escenario: Busqueda sin resultados
    Dado que el administrador esta en la pagina de busqueda
    Cuando busca el libro "xyzLibroInexistente999"
    Entonces deberia ver el mensaje de sin resultados

  @regression
  Escenario: Busqueda con criterios multiples
    Dado que el administrador esta en la pagina de busqueda
    Cuando realiza una busqueda con los siguientes criterios:
      | termino  | categoria | anio |
      | Garcia   | Novela    | 2000 |
    Entonces deberia ver resultados de busqueda
