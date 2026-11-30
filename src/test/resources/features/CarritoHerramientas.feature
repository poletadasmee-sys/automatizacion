@web
@carrito
@multiproducto
@CP002
Feature: Carrito de Compras

  Scenario: Prueba

    Given QA02 que el usuario se encuentra en la categoría asignada
    And QA02 el carrito de compras se encuentra vacío
    And QA02 no deben existir productos iniciales
    When QA02 selecciona el primer producto disponible
    And QA02 registra su nombre y precio
    And QA02 agrega el primer producto al carrito
    And QA02 regresa al catalogo de productos
    And QA02 selecciona un segundo producto diferente
    And QA02 registra su nombre y precio
    And QA02 agrega el segundo producto al carrito
    And QA02 regresa al catalogo de productos
    And QA02 selecciona un tercer producto diferente
    And QA02 registra su nombre y precio
    And QA02 agrega el tercer producto al carrito
    And QA02 ingresa al carrito de compras
    Then QA02 debe visualizar los tres productos seleccionados
    And QA02 cada producto debe mostrar su imagen
    And QA02 cada producto debe mostrar su nombre registrado
    And QA02 cada producto debe mostrar su precio registrado
    And QA02 cada producto debe mostrar cantidad igual a 1
    And QA02 el contador del carrito debe mostrar 3 unidades
    And QA02 el subtotal debe coincidir con la suma de los productos
    And QA02 no deben existir productos duplicados