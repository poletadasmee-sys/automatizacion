package StepDefinition;

import ObjectPage.SodimacHerPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.es.Dado;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Entonces;
import Control.DriverContext;
import Constant.Navegador;

public class SodimacHerDefinition {


//Primera Parte------------------------------------------------------------------------------
       private SodimacHerPage sodimacHerPage;

    // --- CICLO DE VIDA LOCAL PARA LA RAMA ---

    @Before
    public void setUpScenario() {
        // Aseguramos que antes de cada escenario el driver esté limpio
        if (DriverContext.getDriver() != null) {
            DriverContext.quitDriver();
        }
    }

    @After
    public void tearDownScenario() {
        // Al terminar el escenario, cerramos el driver para que el siguiente empiece fresco
        try {
            DriverContext.quitDriver();
        } catch (Exception e) {
            // Ignorar si ya estaba cerrado
        }
    }

    // ----------------------------------------
    @Dado("QA02 que ingreso a la página principal de Sodimac Chile {string}")
    public void ingresarPaginaPrincipalSodimac(String url) {
        // Si el driver es nulo o la sesión expiró, lo inicializamos de nuevo de forma segura
        if (DriverContext.getDriver() == null) {
            DriverContext.setUp(Navegador.Chrome, url);
        } else {
            try {
                DriverContext.getDriver().get(url);
            } catch (Exception e) {
                DriverContext.setUp(Navegador.Chrome, url);
            }
        }
        sodimacHerPage = new SodimacHerPage();
    }

        @And("QA02 gestiono el aviso de cookies si está visible")
        public void gestionarAvisoCookies() {
            sodimacHerPage.gestionarCookies();
        }
        @And("QA02 selecciono la categoría {string} desde el menú principal")
        public void seleccionoCategoriaDesdeElMenuPrincipal(String categoria) {
            sodimacHerPage.seleccionarCategoriaMenu(categoria);
        }
//Smoke------------------------------------------------------------------------------------
        @Then("QA02 debo visualizar el título o contexto de {string}")
        public void validarTituloCategoria(String tituloEsperado) {
            sodimacHerPage.validarTituloCategoria(tituloEsperado);
        }

    @And("QA02 deben existir enlaces de subcategorías interactivos")
    public void debenExistirEnlacesDeSubcategoriasInteractivos() {
        sodimacHerPage.validarSubcategoriasInteractivos();
    }

    @When("QA02 selecciono una subcategoría de herramientas eléctricas visible")
    public void seleccionoUnaSubcategoriaDeHerramientasElectricasVisible() {
        sodimacHerPage.seleccionarSubcategoriaHerramientasElectricas();
    }

    @Then("QA02 debo visualizar un listado o portada relacionado con esa subcategoría")
    public void deboVisualizarUnListadoOPortadaRelacionadoConEsaSubcategoria() {
        sodimacHerPage.validarListadoOPortadaSubcategoria();
    }

//Ordenamiento-----------------------------------------------------------------------------------

    @Dado("QA02 que estoy en un listado con al menos tres productos con precios visibles")
    public void que_identifico_una_tarjeta_de_herramienta_con_nombre_y_precio_visibles() {

        sodimacHerPage.seleccionarSubcategoriaHerramientasElectricas();

        sodimacHerPage.identificarTarjetaHerramientaVisible();
    }

    @When("QA02 selecciono el ordenamiento {string} en el control web")
    public void selecciono_el_ordenamiento_en_el_control_web(String orden) {
        sodimacHerPage.seleccionarOrdenamiento(orden);
    }

    @Then("QA02 la opción {string} debe mostrarse como seleccionada")
    public void la_opcion_debe_mostrarse_como_seleccionada(String orden) {
        sodimacHerPage.validarOpcionOrdenSeleccionada(orden);
    }
    @Then("QA02 los precios visibles deben cumplir el orden {string} entre productos con precio comparable")
    public void los_precios_visibles_deben_cumplir_el_orden_entre_productos_con_precio_comparable(String direccion) {
        sodimacHerPage.validarOrdenPrecios(direccion);
    }
    @And("QA02 se registra advertencia si existe incumplimiento de ordenamiento")
    public void se_registra_advertencia_si_existe_incumplimiento_de_ordenamiento() {

        sodimacHerPage.informarProblemaOrdenamiento();
    }
//Detalle----------------------------------------------------------------------------------------
    @Dado("QA02 que identifico una tarjeta de herramienta con nombre y precio visibles")
    public void que_identifico_una_tarjeta_de_herramienta_con_nombre_y_precio_visibles2() {

    sodimacHerPage.seleccionarSubcategoriaHerramientasElectricas();
        System.out.println(
                "URL actual: "
                        + DriverContext.getDriver().getCurrentUrl());

    nombreProductoGuardado =
            sodimacHerPage.identificarTarjetaHerramientaVisible();

    }
    @When("QA02 abro la ficha desde esa tarjeta")
    public void abro_la_ficha_desde_esa_tarjeta() {
        sodimacHerPage.abrirFichaDesdeTarjeta();
    }
    private String nombreProductoGuardado;
    @Then("QA02 el título de la ficha debe corresponder al producto seleccionado")
    public void el_titulo_de_la_ficha_debe_corresponder_al_producto_seleccionado() {
        sodimacHerPage.validarTituloFichaCorresponde(nombreProductoGuardado);
    }

    @And("QA02 debe mostrarse una imagen principal de la herramienta")
    public void debe_mostrarse_una_imagen_principal_de_la_herramienta() {
        sodimacHerPage.validarImagenPrincipalHerramientaVisible();
    }
    @And("QA02 el precio presentado debe ser identificable en la interfaz")
    public void el_precio_presentado_debe_ser_identificable_en_la_interfaz() {
        sodimacHerPage.validarPrecioIdentificableEnInterfaz();
    }

//Navegación------------------------------------------------------------------------------------
    @Dado("QA02 que he abierto una ficha desde un listado de herramientas")
    public void que_he_abierto_una_ficha_desde_un_listado_de_herramientas() {
    sodimacHerPage.abrirFichaDesdeListadoHerramientas();
    }
    @When("QA02 regreso mediante el navegador")
    public void regreso_mediante_el_navegador() {
        sodimacHerPage.regresarPaginaNavegador();
    }
    @Then("QA02 debo volver al contexto del listado de herramientas")
    public void debo_volver_al_contexto_del_listado_de_herramientas() {
        sodimacHerPage.validarRetornoListadoHerramientas();
    }
    @And("QA02 deben estar disponibles los controles de exploración del listado")
    public void deben_estar_disponibles_los_controles_de_exploracion_del_listado() {
        sodimacHerPage.validarControlesExploracionVisibles();
    }

    @Dado("QA02 que el usuario se encuentra en la categoría asignada")
    public void que_el_usuario_se_encuentra_en_la_categoria_asignada() {
        if (DriverContext.getDriver() == null) {
            DriverContext.setUp(
                    Navegador.Chrome,
                    "https://www.sodimac.cl/sodimac-cl");
        }

        sodimacHerPage = new SodimacHerPage();
        sodimacHerPage.gestionarCookies();
        sodimacHerPage.navegarAListadoHerramientas();
    }

    @And("QA02 el carrito de compras se encuentra vacío")
    public void el_carrito_de_compras_se_encuentra_vacio() {
        sodimacHerPage.validarCarritoVacio();
    }

    @And("QA02 no deben existir productos iniciales")
    public void no_deben_existir_productos_iniciales() {
        sodimacHerPage.validarNoExistenProductosIniciales();
    }

    @When("QA02 selecciona el primer producto disponible")
    public void selecciona_el_primer_producto_disponible() {
        sodimacHerPage.seleccionarPrimerProductoDisponible();
    }

    @And("QA02 registra su nombre y precio")
    public void registra_su_nombre_y_precio() {
        sodimacHerPage.registrarNombreYPrecioProducto();
    }

    @And("QA02 agrega el primer producto al carrito")
    public void agrega_el_primer_producto_al_carrito() {
        sodimacHerPage.agregarProductoAlCarrito();
    }

    @And("QA02 regresa al catalogo de productos")
    public void regresa_al_catalogo_de_productos() {
        sodimacHerPage.regresarAlCatalogoProductos();
    }

    @And("QA02 selecciona un segundo producto diferente")
    public void selecciona_un_segundo_producto_diferente() {
        sodimacHerPage.seleccionarSegundoProductoDiferente();
    }

    @And("QA02 agrega el segundo producto al carrito")
    public void agrega_el_segundo_producto_al_carrito() {
        sodimacHerPage.agregarProductoAlCarrito();
    }

    @And("QA02 selecciona un tercer producto diferente")
    public void selecciona_un_tercer_producto_diferente() {
        sodimacHerPage.seleccionarTercerProductoDiferente();
    }

    @And("QA02 agrega el tercer producto al carrito")
    public void agrega_el_tercer_producto_al_carrito() {
        sodimacHerPage.agregarProductoAlCarrito();
    }

    @And("QA02 ingresa al carrito de compras")
    public void ingresa_al_carrito_de_compras() {
        sodimacHerPage.ingresarAlCarritoCompras();
    }

    @Then("QA02 debe visualizar los tres productos seleccionados")
    public void debe_visualizar_los_tres_productos_seleccionados() {
        sodimacHerPage.validarTresProductosEnCarrito();
    }

    @And("QA02 cada producto debe mostrar su imagen")
    public void cada_producto_debe_mostrar_su_imagen() {
        sodimacHerPage.validarImagenesProductosEnCarrito();
    }

    @And("QA02 cada producto debe mostrar su nombre registrado")
    public void cada_producto_debe_mostrar_su_nombre_registrado() {
        sodimacHerPage.validarNombresProductosRegistradosEnCarrito();
    }

    @And("QA02 cada producto debe mostrar su precio registrado")
    public void cada_producto_debe_mostrar_su_precio_registrado() {
        sodimacHerPage.validarPreciosProductosRegistradosEnCarrito();
    }

    @And("QA02 cada producto debe mostrar cantidad igual a 1")
    public void cada_producto_debe_mostrar_cantidad_igual_a_1() {
        sodimacHerPage.validarCantidadesProductosEnCarrito();
    }

    @And("QA02 el contador del carrito debe mostrar 3 unidades")
    public void el_contador_del_carrito_debe_mostrar_3_unidades() {
        sodimacHerPage.validarContadorCarritoTresUnidades();
    }

    @And("QA02 el subtotal debe coincidir con la suma de los productos")
    public void el_subtotal_debe_coincidir_con_la_suma_de_los_productos() {
        sodimacHerPage.validarSubtotalIgualSumaProductos();
    }
    @And("QA02 no deben existir productos duplicados")
    public void no_deben_existir_productos_duplicados() {
        sodimacHerPage.validarNoExistenProductosDuplicados();
    }

}
