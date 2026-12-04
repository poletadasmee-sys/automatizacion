@web
@carrito
@multiproducto
@CP002
Feature: Carrito de Compras

  Scenario: Prueba

    Given que el usuario se encuentra en la categoría asignada QA02
    And el carrito de compras se encuentra vacío QA02
    And no deben existir productos iniciales QA02
    When selecciona el primer producto disponible QA02
    And registra su nombre y precio QA02
    And agrega el primer producto al carrito QA02
    And regresa al catalogo de productos QA02
    And selecciona un segundo producto diferente QA02
    And registra su nombre y precio QA02
    And agrega el segundo producto al carrito QA02
    And regresa al catalogo de productos QA02
    And selecciona un tercer producto diferente QA02
    And registra su nombre y precio QA02
    And agrega el tercer producto al carrito QA02
    And ingresa al carrito de compras QA02
    Then debe visualizar los tres productos seleccionados QA02
    And cada producto debe mostrar su imagen QA02
    And cada producto debe mostrar su nombre registrado QA02
    And cada producto debe mostrar su precio registrado QA02
    And cada producto debe mostrar cantidad igual a 1 QA02
    And el contador del carrito debe mostrar 3 unidades QA02
    And el subtotal debe coincidir con la suma de los productos QA02
    And no deben existir productos duplicados QA02