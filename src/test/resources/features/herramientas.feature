# language: es
@web @qa02 @herramientas
Característica: Exploración de Herramientas y Maquinaria
  Antecedentes:
    Dado QA02 que ingreso a la página principal de Sodimac Chile "https://www.sodimac.cl/sodimac-cl"
    Y QA02 gestiono el aviso de cookies si está visible
    Y QA02 selecciono la categoría "Herramientas y Maquinaria" desde el menú principal

  @smoke
  Escenario: Verificar menú y subcategorías de herramientas
    Entonces QA02 debo visualizar el título o contexto de "Herramientas y Maquinaria"
    Y QA02 deben existir enlaces de subcategorías interactivos
    Cuando QA02 selecciono una subcategoría de herramientas eléctricas visible
    Entonces QA02 debo visualizar un listado o portada relacionado con esa subcategoría

  @ordenamiento
  Esquema del escenario: Ordenar herramientas por precio
    Dado QA02 que estoy en un listado con al menos tres productos con precios visibles
    Cuando QA02 selecciono el ordenamiento "<orden>" en el control web
    Entonces QA02 la opción "<orden>" debe mostrarse como seleccionada
    Y QA02 los precios visibles deben cumplir el orden "<direccion>" entre productos con precio comparable
    Y QA02 se registra advertencia si existe incumplimiento de ordenamiento
    Ejemplos:
      | orden             | direccion   |
      | Precio de menor a mayor      | ascendente  |
      | Precio de mayor a menor      | descendente |


  @detalle
  Escenario: Comprobar que una herramienta conserva su identificación al abrir el detalle
    Dado QA02 que identifico una tarjeta de herramienta con nombre y precio visibles
    Cuando QA02 abro la ficha desde esa tarjeta
    Entonces QA02 el título de la ficha debe corresponder al producto seleccionado
    Y QA02 debe mostrarse una imagen principal de la herramienta
    Y QA02 el precio presentado debe ser identificable en la interfaz

  @navegacion
  Escenario: Regresar desde ficha de herramienta al listado
    Dado QA02 que he abierto una ficha desde un listado de herramientas
    Cuando QA02 regreso mediante el navegador
    Entonces QA02 debo volver al contexto del listado de herramientas
    Y QA02 deben estar disponibles los controles de exploración del listado
