# language: es
@web @qa02 @herramientas
Característica: Exploración de Herramientas y Maquinaria
  Antecedentes:
    Dado que ingreso a la página principal de Sodimac Chile "https://www.sodimac.cl/sodimac-cl" QA02
    Y gestiono el aviso de cookies si está visible QA02
    Y selecciono la categoría "Herramientas y Maquinaria" desde el menú principal QA02

  @smoke
  Escenario: Verificar menú y subcategorías de herramientas QA02
    Entonces debo visualizar el título o contexto de "Herramientas y Maquinaria" QA02
    Y deben existir enlaces de subcategorías interactivos QA02
    Cuando selecciono una subcategoría de herramientas eléctricas visible QA02
    Entonces debo visualizar un listado o portada relacionado con esa subcategoría QA02

  @ordenamiento
  Esquema del escenario: Ordenar herramientas por precio QA02
    Dado que estoy en un listado con al menos tres productos con precios visibles QA02
    Cuando selecciono el ordenamiento "<orden>" en el control web QA02
    Entonces la opción "<orden>" debe mostrarse como seleccionada QA02
    Y los precios visibles deben cumplir el orden "<direccion>" entre productos con precio comparable QA02
    Y se registra advertencia si existe incumplimiento de ordenamiento QA02
    Ejemplos:
      | orden             | direccion   |
      | Precio de menor a mayor      | ascendente  |
      | Precio de mayor a menor      | descendente |


  @detalle
  Escenario: Comprobar que una herramienta conserva su identificación al abrir el detalle QA02
    Dado que identifico una tarjeta de herramienta con nombre y precio visibles QA02
    Cuando abro la ficha desde esa tarjeta QA02
    Entonces el título de la ficha debe corresponder al producto seleccionado QA02
    Y debe mostrarse una imagen principal de la herramienta QA02
    Y el precio presentado debe ser identificable en la interfaz QA02

  @navegacion
  Escenario: Regresar desde ficha de herramienta al listado QA02
    Dado que he abierto una ficha desde un listado de herramientas QA02
    Cuando regreso mediante el navegador QA02
    Entonces debo volver al contexto del listado de herramientas QA02
    Y deben estar disponibles los controles de exploración del listado QA02
