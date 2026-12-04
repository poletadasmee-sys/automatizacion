package StepDefinition;

import ObjectPage.SodimacHerPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.es.Dado;
import Control.DriverContext;
import Constant.Navegador;

public class SodimacHerDefinition {


//Primera Parte------------------------------------------------------------------------------
       private SodimacHerPage sodimacHerPage;

    // --- CICLO DE VIDA LOCAL PARA LA RAMA ---


    // ----------------------------------------
    @Dado("que ingreso a la página principal de Sodimac Chile {string} QA02")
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

    @And("gestiono el aviso de cookies si está visible QA02")
    public void gestionarAvisoCookies() {

        sodimacHerPage.gestionarCookies();
        sodimacHerPage.cerrarPopups();
    }
        @And("selecciono la categoría {string} desde el menú principal QA02")
        public void seleccionoCategoriaDesdeElMenuPrincipal(String categoria) {
            sodimacHerPage.seleccionarCategoriaMenu(categoria);
        }
//Smoke------------------------------------------------------------------------------------
        @Then("debo visualizar el título o contexto de {string} QA02")
        public void validarTituloCategoria(String tituloEsperado) {
            sodimacHerPage.validarTituloCategoria(tituloEsperado);
        }

    @And("deben existir enlaces de subcategorías interactivos QA02")
    public void debenExistirEnlacesDeSubcategoriasInteractivos() {
        sodimacHerPage.validarSubcategoriasInteractivos();
    }

    @When("selecciono una subcategoría de herramientas eléctricas visible QA02")
    public void seleccionoUnaSubcategoriaDeHerramientasElectricasVisible() {
        sodimacHerPage.seleccionarSubcategoriaHerramientasElectricas();
    }

    @Then("debo visualizar un listado o portada relacionado con esa subcategoría QA02")
    public void deboVisualizarUnListadoOPortadaRelacionadoConEsaSubcategoria() {
        sodimacHerPage.validarListadoOPortadaSubcategoria();
    }

//Ordenamiento-----------------------------------------------------------------------------------

    @Dado("que estoy en un listado con al menos tres productos con precios visibles QA02")
    public void que_identifico_una_tarjeta_de_herramienta_con_nombre_y_precio_visibles() {

        sodimacHerPage.seleccionarSubcategoriaHerramientasElectricas();

        sodimacHerPage.identificarTarjetaHerramientaVisible();
    }

    @When("selecciono el ordenamiento {string} en el control web QA02")
    public void selecciono_el_ordenamiento_en_el_control_web(String orden) {
        sodimacHerPage.seleccionarOrdenamiento(orden);
    }

    @Then("la opción {string} debe mostrarse como seleccionada QA02")
    public void la_opcion_debe_mostrarse_como_seleccionada(String orden) {
        sodimacHerPage.validarOpcionOrdenSeleccionada(orden);
    }
    @Then("los precios visibles deben cumplir el orden {string} entre productos con precio comparable QA02")
    public void los_precios_visibles_deben_cumplir_el_orden_entre_productos_con_precio_comparable(String direccion) {
        sodimacHerPage.validarOrdenPrecios(direccion);
    }
    @And("se registra advertencia si existe incumplimiento de ordenamiento QA02")
    public void se_registra_advertencia_si_existe_incumplimiento_de_ordenamiento() {

        sodimacHerPage.informarProblemaOrdenamiento();
    }
//Detalle----------------------------------------------------------------------------------------
    @Dado("que identifico una tarjeta de herramienta con nombre y precio visibles QA02")
    public void que_identifico_una_tarjeta_de_herramienta_con_nombre_y_precio_visibles2() {

    sodimacHerPage.seleccionarSubcategoriaHerramientasElectricas();
        System.out.println(
                "URL actual: "
                        + DriverContext.getDriver().getCurrentUrl());

    nombreProductoGuardado =
            sodimacHerPage.identificarTarjetaHerramientaVisible();

    }
    @When("abro la ficha desde esa tarjeta QA02")
    public void abro_la_ficha_desde_esa_tarjeta() {
        sodimacHerPage.abrirFichaDesdeTarjeta();
    }
    private String nombreProductoGuardado;
    @Then("el título de la ficha debe corresponder al producto seleccionado QA02")
    public void el_titulo_de_la_ficha_debe_corresponder_al_producto_seleccionado() {
        sodimacHerPage.validarTituloFichaCorresponde(nombreProductoGuardado);
    }

    @And("debe mostrarse una imagen principal de la herramienta QA02")
    public void debe_mostrarse_una_imagen_principal_de_la_herramienta() {
        sodimacHerPage.validarImagenPrincipalHerramientaVisible();
    }
    @And("el precio presentado debe ser identificable en la interfaz QA02")
    public void el_precio_presentado_debe_ser_identificable_en_la_interfaz() {
        sodimacHerPage.validarPrecioIdentificableEnInterfaz();
    }

//Navegación------------------------------------------------------------------------------------
    @Dado("que he abierto una ficha desde un listado de herramientas QA02")
    public void que_he_abierto_una_ficha_desde_un_listado_de_herramientas() {
    sodimacHerPage.abrirFichaDesdeListadoHerramientas();
    }
    @When("regreso mediante el navegador QA02")
    public void regreso_mediante_el_navegador() {
        sodimacHerPage.regresarPaginaNavegador();
    }
    @Then("debo volver al contexto del listado de herramientas QA02")
    public void debo_volver_al_contexto_del_listado_de_herramientas() {
        sodimacHerPage.validarRetornoListadoHerramientas();
    }
    @And("deben estar disponibles los controles de exploración del listado QA02")
    public void deben_estar_disponibles_los_controles_de_exploracion_del_listado() {
        sodimacHerPage.validarControlesExploracionVisibles();
    }

    @Dado("que el usuario se encuentra en la categoría asignada QA02")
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

    @And("el carrito de compras se encuentra vacío QA02")
    public void el_carrito_de_compras_se_encuentra_vacio() {
        sodimacHerPage.validarCarritoVacio();
    }

    @And("no deben existir productos iniciales QA02")
    public void no_deben_existir_productos_iniciales() {
        sodimacHerPage.validarNoExistenProductosIniciales();
    }

    @When("selecciona el primer producto disponible QA02")
    public void selecciona_el_primer_producto_disponible() {
        sodimacHerPage.seleccionarPrimerProductoDisponible();
    }

    @And("registra su nombre y precio QA02")
    public void registra_su_nombre_y_precio() {
        sodimacHerPage.registrarNombreYPrecioProducto();
    }

    @And("agrega el primer producto al carrito QA02")
    public void agrega_el_primer_producto_al_carrito() {
        sodimacHerPage.agregarProductoAlCarrito();
    }

    @And("regresa al catalogo de productos QA02")
    public void regresa_al_catalogo_de_productos() {
        sodimacHerPage.regresarAlCatalogoProductos();
    }

    @And("selecciona un segundo producto diferente QA02")
    public void selecciona_un_segundo_producto_diferente() {
        sodimacHerPage.seleccionarSegundoProductoDiferente();
    }

    @And("agrega el segundo producto al carrito QA02")
    public void agrega_el_segundo_producto_al_carrito() {
        sodimacHerPage.agregarProductoAlCarrito();
    }

    @And("selecciona un tercer producto diferente QA02")
    public void selecciona_un_tercer_producto_diferente() {
        sodimacHerPage.seleccionarTercerProductoDiferente();
    }

    @And("agrega el tercer producto al carrito QA02")
    public void agrega_el_tercer_producto_al_carrito() {
        sodimacHerPage.agregarProductoAlCarrito();
    }

    @And("ingresa al carrito de compras QA02")
    public void ingresa_al_carrito_de_compras() {
        sodimacHerPage.ingresarAlCarritoCompras();
    }

    @Then("debe visualizar los tres productos seleccionados QA02")
    public void debe_visualizar_los_tres_productos_seleccionados() {
        sodimacHerPage.validarTresProductosEnCarrito();
    }

    @And("cada producto debe mostrar su imagen QA02")
    public void cada_producto_debe_mostrar_su_imagen() {
        sodimacHerPage.validarImagenesProductosEnCarrito();
    }

    @And("cada producto debe mostrar su nombre registrado QA02")
    public void cada_producto_debe_mostrar_su_nombre_registrado() {
        sodimacHerPage.validarNombresProductosRegistradosEnCarrito();
    }

    @And("cada producto debe mostrar su precio registrado QA02")
    public void cada_producto_debe_mostrar_su_precio_registrado() {
        sodimacHerPage.validarPreciosProductosRegistradosEnCarrito();
    }

    @And("cada producto debe mostrar cantidad igual a 1 QA02")
    public void cada_producto_debe_mostrar_cantidad_igual_a_1() {
        sodimacHerPage.validarCantidadesProductosEnCarrito();
    }

    @And("el contador del carrito debe mostrar 3 unidades QA02")
    public void el_contador_del_carrito_debe_mostrar_3_unidades() {
        sodimacHerPage.validarContadorCarritoTresUnidades();
    }

    @And("el subtotal debe coincidir con la suma de los productos QA02")
    public void el_subtotal_debe_coincidir_con_la_suma_de_los_productos() {
        sodimacHerPage.validarSubtotalIgualSumaProductos();
    }
    @And("no deben existir productos duplicados QA02")
    public void no_deben_existir_productos_duplicados() {
        sodimacHerPage.validarNoExistenProductosDuplicados();
    }

}
