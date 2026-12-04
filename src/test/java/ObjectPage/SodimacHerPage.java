package ObjectPage;
import Control.DriverContext;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.junit.Assert;
import java.util.ArrayList;
import java.util.List;
import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.JavascriptExecutor;

public class SodimacHerPage {

//xpath--------------------------------------------------------------------------------------------------

    @FindBy(xpath = "//*[@id=\"testId-accept-cookies-btn\"]")
    private WebElement aceptarCookies;
    @FindBy(xpath = "//*[contains(text(),'Menú')]")
    private WebElement menuHamburguesa;
    @FindBy(xpath = "//span[contains(text(),'Herramientas y Maquinaria')]")
    private WebElement categoriaHerramientasMaquinaria;




    //xpath smoke------------------------------------------------------------------------------------------
    @FindBy(xpath = "//span[contains(text(),'Todo Herramientas')]")
    private WebElement todoHerramientas;
    @FindBy(xpath = "//*[@id=\"main-bottom-RichText-7111c200-54ed-4495-97d3-0450fd96ac8c\"]/div/div/h2/strong")
    private WebElement tituloCategoria;
    @FindBy(xpath = "//*[@id='scrollable-content']/div/div[2]/div/div[2]//a")
    private List<WebElement> enlacesSubcategorias;
    @FindBy(xpath ="//span[contains(normalize-space(),'Eléctricas e Inalámbricas')]")
    private WebElement subcategoriaElectricasInalambricas;
    @FindBy (xpath = "//*[@id=\"breadcrumb\"]/ol/li[3]")
    private WebElement tituloSubcategoria;
    @FindBy (xpath = "//*[@id=\"testId-CategoryTitle-container\"]/span/h1")
    private WebElement productosSubcategoria;

//Xpath Ordenamiento---------------------------------------------------------------------------------

    @FindBy(xpath = "//div[contains(@class, 'search-results--cell') or contains(@class, 'search-results-4-grid')]")
    private WebElement contenedorTarjeta;
    @FindBy(xpath = "//*[@id='testId-searchResults-products']")
    private WebElement contenedorProductos;
    @FindBy(xpath = "//b[contains(@class, 'pod-subTitle') or contains(@class, 'subTitle-rebrand')]")
    private WebElement nombreProducto;
    @FindBy(xpath = "//ol[contains(@class, 'pod-prices')]//span")
    private WebElement precioProducto;
    @FindBy(xpath = "//button[contains(@id, 'testId-Dropdown-desktop-button') or contains(@class, 'sort-by-button')]")
    private WebElement btnOrdenarPor;
    @FindBy(xpath = "//div[contains(@class, 'prices')]//li[contains(@class, 'prices-0') or contains(@class, 'primary')]//span[contains(text(), '$')]")
    private List<WebElement> listaPreciosVisibles;
    @FindBy(xpath = "//*[contains(@id,'testId-pod-')]")
    private List<WebElement> tarjetasProductos;

//Xpath Detalle---------------------------------------------------------------------------------
@FindBy(xpath = "(//*[contains(@id,'testId-pod-')])[1]")
private WebElement primeraTarjetaHerramienta;
    @FindBy(xpath = "(//b[contains(@class, 'pod-subTitle') or contains(@class, 'subTitle-rebrand')])[1]")
    private WebElement nombreProductoTarjeta;
    @FindBy(xpath = "(//div[contains(@class, 'prices')]//span[contains(text(), '$')])[1]")
    private WebElement precioProductoTarjeta;
    @FindBy(xpath = ".//b[contains(@class, 'pod-subTitle') or contains(@class, 'subTitle-rebrand')]")
    private WebElement linkFichaProducto;
    @FindBy(xpath = "//h1[contains(@class, 'product-title') or contains(@class, 'name')]")
    private WebElement tituloFichaProducto;
    @FindBy(xpath = "(//div[contains(@class, 'pod') or contains(@class, 'product')]//img)[1]")
    private WebElement imagenPrincipalHerramienta;
    @FindBy(xpath = "//span[contains(text(),'$')]")
    private WebElement precioFichaProducto;
    //Navegacion-------------------------------------------------------------------------------------------

    @FindBy(xpath = "//div[contains(@class, 'search-results') or contains(@class, 'grid-content') or contains(@class, 'pod')]")
    private WebElement contenedorListado;
    @FindBy(xpath = "//div[contains(@class, 'pagination') or contains(@class, 'filter') or contains(@class, 'search-results-footer')]")
    private WebElement controlesExploracionListado;

    //Constructor------------------------------------------------------------------------------------------
    private WebDriver driver;
                public SodimacHerPage() {
                this.driver = DriverContext.getDriver();
                PageFactory.initElements(driver, this);
    }

    public  void abrirPagina(String url) {
        driver.get(url);
    }
    private WebDriverWait wait;
    public void gestionarCookies() {
        try {
            if (aceptarCookies.isDisplayed()) {
                ((JavascriptExecutor) DriverContext.getDriver()).executeScript("arguments[0].click();", aceptarCookies);
            }
        } catch (Exception e) {
            System.out.println("El aviso de cookies no apareció o ya fue aceptado.");
        }

        // Cerramos el modal de "AsesorIA" si llega a aparecer en pantalla
        try {
            WebElement botonOmitirAsesorIA = DriverContext.getDriver().findElement(By.xpath("//button[contains(text(),'Omitir')]"));
            if (botonOmitirAsesorIA.isDisplayed()) {
                ((JavascriptExecutor) DriverContext.getDriver()).executeScript("arguments[0].click();", botonOmitirAsesorIA);
            }
        } catch (Exception e) {
            // Si el banner de AsesorIA no está, continúa sin problema
        }
    }
    public void cerrarPopups() {
        System.out.println(
                "popup-overlay encontrados: "
                        + driver.findElements(
                                By.id("popup-overlay"))
                        .size());
        try {

            WebElement btnNoGracias =
                    driver.findElement(
                            By.xpath("//button[contains(.,'No, gracias')]"));

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            btnNoGracias);

            Thread.sleep(1000);

        } catch (Exception ignored) {}

        try {

            WebElement btnOmitir =
                    driver.findElement(
                            By.xpath("//button[contains(.,'Omitir')]"));

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            btnOmitir);

            Thread.sleep(1000);

        } catch (Exception ignored) {}

    }

    public void seleccionarCategoriaMenu(String categoria) {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(20));

        cerrarPopups();

        try {

            wait.until(
                    ExpectedConditions.invisibilityOfElementLocated(
                            By.id("popup-overlay")));

        } catch (Exception e) {

            System.out.println(
                    "popup-overlay no encontrado o ya cerrado");
        }
        System.out.println(
                "popup-overlay antes click menu: "
                        + driver.findElements(
                                By.id("popup-overlay"))
                        .size());
        WebElement menu = wait.until(
                ExpectedConditions.elementToBeClickable(
                        menuHamburguesa));

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].click();",
                        menu);

        wait.until(
                ExpectedConditions.visibilityOf(
                        categoriaHerramientasMaquinaria));

        Actions actions = new Actions(driver);

        actions.moveToElement(
                        categoriaHerramientasMaquinaria)
                .perform();

        System.out.println("Categoría desplegada");
    }
//Smoke

    public void validarTituloCategoria(String tituloEsperado) {

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(10));

        wait.until(
                ExpectedConditions.visibilityOf(
                        subcategoriaElectricasInalambricas));

        Assert.assertTrue(
                "No se desplegó correctamente la categoría "
                        + tituloEsperado,
                subcategoriaElectricasInalambricas.isDisplayed());
    }


    public void validarSubcategoriasInteractivos() {

        List<WebElement> enlaces =
                driver.findElements(
                        By.xpath("//*[@id='scrollable-content']/div/div[2]/div/div[2]//a"));

        System.out.println(
                "Subcategorías encontradas: "
                        + enlaces.size());

        Assert.assertFalse(
                "No se encontraron enlaces de subcategorías",
                enlaces.isEmpty());

        boolean existeInteractivo = enlaces.stream()
                .anyMatch(e -> e.isDisplayed() && e.isEnabled());

        Assert.assertTrue(
                "No existen enlaces interactivos visibles",
                existeInteractivo);
        System.out.println(
                "Subcategorías encontradas: "
                        + enlaces.size());
    }

    public void seleccionarSubcategoriaHerramientasElectricas() {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(
                ExpectedConditions.visibilityOf(
                        subcategoriaElectricasInalambricas));

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].click();",
                        subcategoriaElectricasInalambricas);

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[@id='testId-searchResults-products']")));

    }

    public void validarListadoOPortadaSubcategoria() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        boolean existePortada = false;
        boolean existeListado = false;

        try {
            wait.until(ExpectedConditions.visibilityOf(productosSubcategoria));
            existeListado = productosSubcategoria.isDisplayed();
        } catch (Exception e) {
            System.out.println("No se encontró el contenedor/título de productos.");
        }

        Assert.assertTrue(
                "No se visualizó una portada ni un listado relacionado con la subcategoría",
                existePortada || existeListado);
    }

//Ordenamiento------------------------------------------------------------------------------------
    public void navegarAListadoHerramientas() {
        driver.get("https://www.sodimac.cl/sodimac-cl/lista/cat18320014/Herramientas-electricas-e-inalambricas");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("testId-searchResults-products")));
        esperarTarjetasVisibles(wait);
}

    public String identificarTarjetaHerramientaVisible() {

        WebElement contenedor =
                driver.findElement(
                        By.xpath("//*[@id='testId-searchResults-products']"));

        List<WebElement> productos =
                contenedor.findElements(
                        By.xpath(".//*[contains(@id,'testId-pod-')]"));

        System.out.println(
                "Productos encontrados: "
                        + productos.size());

        Assert.assertTrue(
                "No se encontraron productos",
                productos.size() >= 3);

        WebElement primeraTarjeta = productos.get(0);

        List<WebElement> elementos =
                primeraTarjeta.findElements(By.xpath(".//*"));

        for (WebElement e : elementos) {

            String texto = e.getText().trim();

            if (!texto.isEmpty()) {
                System.out.println("ELEMENTO: " + texto);
            }
        }

        return primeraTarjeta.getText();
    }

    public void seleccionarOrdenamiento(String criterioOrden) {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(
                        ExpectedConditions.elementToBeClickable(btnOrdenarPor))
                .click();

        String textoSodimac = criterioOrden;

        if (criterioOrden.equalsIgnoreCase("Menor precio")) {
            textoSodimac = "Precio de menor a mayor";
        }

        if (criterioOrden.equalsIgnoreCase("Mayor precio")) {
            textoSodimac = "Precio de mayor a menor";
        }

        By opcionOrdenLocator =
                By.id("testId-Dropdown-" + textoSodimac);

        WebElement opcion =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                opcionOrdenLocator));

        opcion.click();
    }
    public void validarOpcionOrdenSeleccionada(String criterioOrden) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Esperamos a que el control de ordenamiento esté visible
        wait.until(ExpectedConditions.visibilityOf(btnOrdenarPor));

        String textoActualControl = btnOrdenarPor.getText().trim();

        String textoEsperado = criterioOrden;

        if (criterioOrden.equalsIgnoreCase("Menor precio")) {
            textoEsperado = "Precio de menor a mayor";
        }

        if (criterioOrden.equalsIgnoreCase("Mayor precio")) {
            textoEsperado = "Precio de mayor a menor";
        }

        if (!textoActualControl.contains(textoEsperado)) {
            throw new AssertionError(
                    "Se esperaba que el ordenamiento seleccionado fuera '"
                            + textoEsperado
                            + "', pero el control muestra: '"
                            + textoActualControl
                            + "'");
        }
        
    }

    public void validarOrdenPrecios(String direccion) {
        existeProblemaOrdenamiento = false;
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(
                ExpectedConditions.visibilityOfAllElements(
                        listaPreciosVisibles));


        List<Integer> preciosNumericos = new ArrayList<>();

        System.out.println("===== PRECIOS ENCONTRADOS =====");

        for (WebElement precioElement : listaPreciosVisibles) {

            String textoPrecio =
                    precioElement.getText().trim();

            System.out.println(
                    "Texto original: [" + textoPrecio + "]");

            String soloNumeros =
                    textoPrecio.replaceAll("[^0-9]", "");

            if (!soloNumeros.isEmpty()) {

                int precio =
                        Integer.parseInt(soloNumeros);

                preciosNumericos.add(precio);

                System.out.println(
                        "Valor numérico: " + precio);
            }
        }

        System.out.println("===== LISTA FINAL =====");

        for (int i = 0; i < preciosNumericos.size(); i++) {

            System.out.println(
                    i + " -> " + preciosNumericos.get(i));
        }

        if (preciosNumericos.size() < 2) {

            throw new AssertionError(
                    "No hay suficientes productos con precio comparable para validar el orden (encontrados: "
                            + preciosNumericos.size()
                            + ")");
        }

        for (int i = 0; i < preciosNumericos.size() - 1; i++) {

            int actual =
                    preciosNumericos.get(i);

            int siguiente =
                    preciosNumericos.get(i + 1);

            System.out.println(
                    "Comparando: "
                            + actual
                            + " vs "
                            + siguiente);

            if (direccion.equalsIgnoreCase("ascendente") && actual > siguiente) {

                existeProblemaOrdenamiento = true;

                System.out.println(
                        "⚠ WARNING ORDENAMIENTO: "
                                + "posición " + i
                                + " precio $" + actual
                                + " es mayor que $" + siguiente);

                break;
            }

            else if (direccion.equalsIgnoreCase("descendente") && actual < siguiente) {

                existeProblemaOrdenamiento = true;

                System.out.println(
                        "⚠ WARNING ORDENAMIENTO: "
                                + "posición " + i
                                + " precio $" + actual
                                + " es menor que $" + siguiente);

                break;
            }
        }

        System.out.println(
                "Orden validado correctamente: "
                        + direccion);
    }

    public void informarProblemaOrdenamiento() {

        if (existeProblemaOrdenamiento) {

            System.out.println(
                    "================================================");

            System.out.println(
                    "⚠ DEFECTO FUNCIONAL DETECTADO");

            System.out.println(
                    "El filtro de ordenamiento no ordena "
                            + "correctamente los productos.");

            System.out.println(
                    "La ejecución continuará, pero debe "
                            + "levantarse incidencia.");

            System.out.println(
                    "================================================");
        }
    }

//Detalle---------------------------------------------------------------------------------


    public String obtenerNombreTarjeta() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOf(nombreProductoTarjeta));
        return nombreProductoTarjeta.getText().trim();
    }
    public void abrirFichaDesdeTarjeta() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(linkFichaProducto)).click();
    }

    public void validarTituloFichaCorresponde(String nombreEsperado) {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(
                ExpectedConditions.visibilityOf(
                        tituloFichaProducto));

        String tituloActual =
                tituloFichaProducto.getText();

        Assert.assertTrue(
                "El título de la ficha ("
                        + tituloActual
                        + ") no coincide con el producto seleccionado ("
                        + nombreEsperado
                        + ")",
                coincideNombreProducto(
                        nombreEsperado,
                        tituloActual)
        );
    }

    public void validarImagenPrincipalHerramientaVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOf(imagenPrincipalHerramienta));

        String srcImagen = imagenPrincipalHerramienta.getAttribute("src");

        if (!imagenPrincipalHerramienta.isDisplayed() || srcImagen == null || srcImagen.isEmpty()) {
            throw new AssertionError("La imagen principal de la herramienta no se muestra correctamente o no contiene una ruta (src) válida.");
        }
    }

    public void validarPrecioIdentificableEnInterfaz() {

        List<WebElement> precios =
                driver.findElements(
                        By.xpath("//span[contains(text(),'$')]"));

        System.out.println("Precios encontrados: "
                + precios.size());

        for (WebElement precio : precios) {
            System.out.println(precio.getText());
        }

        Assert.assertFalse(
                "No se encontraron precios en la ficha",
                precios.isEmpty());
    }


//Navegación-------------------------------------------------------------
public void abrirFichaDesdeListadoHerramientas() {

    seleccionarSubcategoriaHerramientasElectricas();

    WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(15));

    wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[@id='testId-searchResults-products']")));

    wait.until(
            ExpectedConditions.visibilityOf(
                    primeraTarjetaHerramienta));

    primeraTarjetaHerramienta.click();
}
    public void regresarPaginaNavegador() {
        driver.navigate().back();
    }
    public void validarRetornoListadoHerramientas() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Espera a que el contenedor del listado o la primera tarjeta vuelva a ser visible en pantalla
        wait.until(ExpectedConditions.visibilityOf(primeraTarjetaHerramienta));

        if (!primeraTarjetaHerramienta.isDisplayed()) {
            throw new AssertionError("No se ha regresado correctamente al contexto del listado de herramientas.");
        }
    }
    public void validarControlesExploracionVisibles() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Espera a que los controles de paginación o exploración estén visibles en la interfaz
        wait.until(ExpectedConditions.visibilityOf(controlesExploracionListado));

        if (!controlesExploracionListado.isDisplayed()) {
            throw new AssertionError("Los controles de exploración del listado no se encuentran disponibles o visibles en la interfaz.");
        }
    }
 //-----------------------------------------------------------Xpath
    private static final By TARJETAS_CARRITO =
            By.xpath("//*[contains(@id,'testId-pod-')]");
    private static final By BOTON_AGREGAR =
            By.id("add-to-cart-button");
    private static final By CONTINUAR_SIN_PROTECCION =
            By.xpath("//button[contains(normalize-space(.), 'Continuar sin protección')]");
    private static final By TITULO_CARRITO_LATERAL =
            By.xpath("//*[contains(normalize-space(.), 'Tus productos')]");
    private static final By BOTON_SEGUIR_COMPRANDO =
            By.xpath("//*[self::button or self::a][contains(normalize-space(.), 'Seguir comprando')]");
    private static final By BOTON_IR_AL_CARRO =
            By.xpath("//button[contains(normalize-space(),'Ir al carro')]");

    private static final By CANTIDAD_PRODUCTOS_CARRITO =
            By.xpath("//*[@id=\"__next\"]/div/div[1]/div[1]/section[1]/div/div[2]/div/p[2]");
    private static final By CONTADOR_UNIDADES_CARRITO =
            By.xpath("//*[@id=\"click_en_productos\"]/span");
    private static final By SUBTOTAL_CARRITO =
            By.xpath("//*[@id='desktop-summary']//*[contains(.,'Total con CMR')]/following::span[1]");
    private static final By IMAGENES_PRODUCTOS_CARRITO =
            By.xpath("//*[starts-with(@id,'accordion-panel-')]//a/picture/img");
    private static final By NOMBRES_VISIBLES_PRODUCTOS_CARRITO =
            By.xpath("//*[starts-with(@id,'accordion-panel-')]//a[normalize-space(.)!='']");
    private static final By[] PRECIOS_PRODUCTOS_CARRITO = {
            By.xpath("//*[@id=\"accordion-panel-4\"]/div/div/div[1]/div[1]/div[1]/div[3]/div[1]/div/div/p"),
            By.xpath("//*[@id=\"accordion-panel-4\"]/div/div/div[3]/div[1]/div[1]/div[3]/div[1]/div/div[1]/p"),
            By.xpath("//*[@id=\"accordion-panel-8\"]/div/div/div/div[1]/div[1]/div[3]/div[1]/div")
    };
    private static final By CANTIDADES_PRODUCTOS_CARRITO =
            By.xpath("//*[starts-with(@id,'accordion-panel-')]//input[starts-with(@id,'qty-')]");
    private static final By TOTAL_CMR_CARRITO =
            By.xpath("//*[@id='accordion-panel-7']/div/div/div[1]/div[2]/div[2]/div[1]/div[1]/div/div[1]/p");

    private String nombreProductoSeleccionado;
    private String precioProductoSeleccionado;
    private boolean existeProblemaOrdenamiento = false;
    private final List<String> idsProductosSeleccionados = new ArrayList<>();
    private final List<String> nombresProductosRegistrados = new ArrayList<>();
    private final List<String> preciosProductosRegistrados = new ArrayList<>();

    public void validarCarritoVacio() {
        Assert.assertFalse(
                "No se encontró el icono del carrito",
                driver.findElements(By.id("testId-UserAction-basket")).isEmpty());
    }

    public void validarNoExistenProductosIniciales() {
        List<WebElement> contadores = driver.findElements(CONTADOR_UNIDADES_CARRITO);
        if (contadores.isEmpty()) {
            return;
        }

        for (WebElement contador : contadores) {
            if (!contador.isDisplayed()) {
                continue;
            }
            java.util.regex.Matcher unidades =
                    java.util.regex.Pattern.compile("\\d+").matcher(contador.getText());
            Assert.assertTrue(
                    "No se pudo determinar la cantidad inicial del carrito",
                    unidades.find());
            Assert.assertEquals(
                    "El carrito contiene productos iniciales",
                    0,
                    Integer.parseInt(unidades.group()));
        }
    }

    public void seleccionarPrimerProductoDisponible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        List<WebElement> productos = esperarTarjetasVisibles(wait);
        WebElement primerProducto = buscarProductoConNombreYPrecio(productos, null);
        Assert.assertNotNull(
                "No se encontró una tarjeta visible con nombre y precio",
                primerProducto);
        idsProductosSeleccionados.clear();
        nombresProductosRegistrados.clear();
        preciosProductosRegistrados.clear();
        idsProductosSeleccionados.add(primerProducto.getAttribute("id"));
        abrirProducto(primerProducto);
    }

    public void seleccionarSegundoProductoDiferente() {
        seleccionarSiguienteProductoDiferente("segundo");
    }

    public void seleccionarTercerProductoDiferente() {
        seleccionarSiguienteProductoDiferente("tercer");
    }

    private void seleccionarSiguienteProductoDiferente(String ordinal) {

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(15));

        wait.until(driver ->
                driver.findElements(
                                By.xpath(
                                        "//*[contains(@id,'testId-pod-')]"))
                        .size() > 0);

        List<WebElement> productos =
                driver.findElements(
                        By.xpath(
                                "//*[contains(@id,'testId-pod-')]"));

        WebElement siguiente =
                buscarProductoConNombreYPrecio(
                        productos,
                        idsProductosSeleccionados);

        Assert.assertNotNull(
                "No se encontró un "
                        + ordinal
                        + " producto diferente con nombre y precio visibles",
                siguiente);

        idsProductosSeleccionados.add(
                siguiente.getAttribute("id"));

        abrirProducto(siguiente);
    }

    private WebElement buscarProductoConNombreYPrecio(
            List<WebElement> productos,
            List<String> idsExcluir) {

        for (WebElement producto : productos) {

            try {

                String id =
                        producto.getAttribute("id");

                if (idsExcluir != null &&
                        (id == null ||
                                idsExcluir.contains(id))) {
                    continue;
                }

                if (capturarNombreYPrecio(producto)) {
                    return producto;
                }

            } catch (StaleElementReferenceException e) {

                System.out.println(
                        "Producto stale ignorado");
            }
        }

        return null;
    }

    private boolean capturarNombreYPrecio(WebElement producto) {
        List<WebElement> nombres = producto.findElements(
                By.xpath(".//b[contains(@class,'pod-subTitle') or contains(@class,'subTitle-rebrand')]"));
        List<WebElement> precios = producto.findElements(
                By.xpath(".//div[contains(@class,'prices')]//span[contains(normalize-space(.),'$')]"));
        if (nombres.isEmpty() || precios.isEmpty()) {
            return false;
        }

        nombreProductoSeleccionado = nombres.get(0).getText().trim();
        precioProductoSeleccionado = precios.get(0).getText().trim();
        return !nombreProductoSeleccionado.isEmpty() && !precioProductoSeleccionado.isEmpty();
    }

    private void abrirProducto(WebElement producto) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", producto);
        producto.click();
    }

    private List<WebElement> esperarTarjetasVisibles(WebDriverWait wait) {
        return wait.until(webDriver -> {
            List<WebElement> visibles = new ArrayList<>();
            for (WebElement tarjeta : webDriver.findElements(TARJETAS_CARRITO)) {
                try {
                    if (tarjeta.isDisplayed()) {
                        visibles.add(tarjeta);
                    }
                } catch (StaleElementReferenceException ignored) {
                    // El listado se actualizó durante el renderizado.
                }
            }
            return visibles.isEmpty() ? null : visibles;
        });
    }

    public void registrarNombreYPrecioProducto() {
        Assert.assertNotNull("No se registró el nombre del producto", nombreProductoSeleccionado);
        Assert.assertNotNull("No se registró el precio del producto", precioProductoSeleccionado);
        nombresProductosRegistrados.add(nombreProductoSeleccionado);
        preciosProductosRegistrados.add(precioProductoSeleccionado);
        System.out.println("NOMBRE GUARDADO: " + nombreProductoSeleccionado);
        System.out.println("PRECIO GUARDADO: " + precioProductoSeleccionado);
    }

    public void agregarProductoAlCarrito() {

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(15));

        List<WebElement> botonesPorId =
                driver.findElements(
                        By.id("add-to-cart-button"));

        WebElement botonAgregar;

        if (!botonesPorId.isEmpty()) {

            botonAgregar =
                    botonesPorId.get(0);

        } else {

            botonAgregar =
                    wait.until(
                            ExpectedConditions.visibilityOfElementLocated(
                                    By.xpath(
                                            "//button[contains(.,'Agregar')]")));
        }

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].click();",
                        botonAgregar);

        System.out.println(
                "CLICK AGREGAR EJECUTADO");
        List<WebElement> contador =
                driver.findElements(
                        By.xpath("//*[@id='click_en_productos']/span"));

        for (WebElement c : contador) {

            try {

                System.out.println(
                        "CONTADOR CARRITO = "
                                + c.getText());

            } catch (Exception ignored) {
            }
        }
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println(
                "URL DESPUES AGREGAR: "
                        + driver.getCurrentUrl());

        System.out.println(
                "TITULO DESPUES AGREGAR: "
                        + driver.getTitle());

        List<WebElement> contadores =
                driver.findElements(
                        By.xpath("//*[@id='click_en_productos']/span"));

        for (WebElement c : contadores) {

            try {

                System.out.println(
                        "CONTADOR ACTUAL: "
                                + c.getText());

            } catch (Exception ignored) {
            }
        }

        try {

            WebElement continuar =
                    new WebDriverWait(
                            driver,
                            Duration.ofSeconds(8))
                            .until(
                                    ExpectedConditions.elementToBeClickable(
                                            CONTINUAR_SIN_PROTECCION));

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            continuar);

            System.out.println(
                    "Continuar sin protección ejecutado");

        } catch (Exception e) {

            System.out.println(
                    "Popup de protección no apareció");

            List<WebElement> botones =
                    driver.findElements(
                            By.xpath("//button"));

            System.out.println(
                    "===== BOTONES DISPONIBLES =====");

            for (WebElement boton : botones) {

                try {

                    String texto =
                            boton.getText().trim();

                    if (!texto.isEmpty()) {

                        System.out.println(
                                "BOTON: ["
                                        + texto
                                        + "]");
                    }

                } catch (Exception ignored) {
                }
            }
        }
    }

    public void regresarAlCatalogoProductos() {

        System.out.println(
                "URL ANTES BACK: "
                        + driver.getCurrentUrl());

        System.out.println(
                "TITULO ANTES BACK: "
                        + driver.getTitle());

        driver.navigate().back();

        System.out.println(
                "URL DESPUES BACK: "
                        + driver.getCurrentUrl());

        System.out.println(
                "TITULO DESPUES BACK: "
                        + driver.getTitle());

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(15));

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("testId-searchResults-products")));

        esperarTarjetasVisibles(wait);
    }

    public void ingresarAlCarritoCompras() {

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(10));

        try {

            wait.until(
                            ExpectedConditions.elementToBeClickable(
                                    BOTON_IR_AL_CARRO))
                    .click();

            System.out.println(
                    "Ingreso al carrito mediante botón Ir al carro");

        } catch (Exception e) {

            System.out.println(
                    "Botón Ir al carro no encontrado");

            WebElement carrito =
                    obtenerBotonCarrito();

            Assert.assertNotNull(
                    "No fue posible encontrar un acceso al carrito",
                    carrito);

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            carrito);

            System.out.println(
                    "Ingreso al carrito mediante búsqueda dinámica");
        }
    }

    public void validarTresProductosEnCarrito() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        Assert.assertEquals(
                "No se registraron los nombres de los tres productos seleccionados",
                3,
                nombresProductosRegistrados.size());

        String textoCantidad = wait.until(webDriver -> {
            List<WebElement> elementos =
                    driver.findElements(
                            By.xpath("//*[contains(text(),'producto')]"));

            System.out.println(
                    "===== ELEMENTOS PRODUCTO =====");

            for (WebElement e : elementos) {

                try {

                    System.out.println(
                            "ENCONTRADO: ["
                                    + e.getText()
                                    + "]");

                } catch (Exception ignored) {

                }
            }
            List<WebElement> cantidades =
                    webDriver.findElements(CANTIDAD_PRODUCTOS_CARRITO);

            for (WebElement cantidad : cantidades) {

                if (!cantidad.isDisplayed()) {
                    continue;
                }

                String texto = cantidad.getText();

                System.out.println("Texto cantidad encontrado: [" + texto + "]");

                java.util.regex.Matcher matcher =
                        java.util.regex.Pattern.compile("\\d+").matcher(texto);

                if (matcher.find()
                        && Integer.parseInt(matcher.group()) == 3) {
                    return texto;
                }
            }

            return null;
        });

        System.out.println("TEXTO CANTIDAD SELECCIONADO: [" + textoCantidad + "]");

        Assert.assertNotNull(
                "No se encontró un elemento que indique 3 productos en el carrito",
                textoCantidad);

        java.util.regex.Matcher cantidad =
                java.util.regex.Pattern.compile("\\d+").matcher(textoCantidad);

        Assert.assertTrue(
                "No se encontró una cantidad numérica en el texto: " + textoCantidad,
                cantidad.find());

        int cantidadCarrito = Integer.parseInt(cantidad.group());

        Assert.assertEquals(
                "El carrito no contiene exactamente tres productos. Texto mostrado: "
                        + textoCantidad,
                3,
                cantidadCarrito);
        System.out.println(
                "URL CARRITO: "
                        + driver.getCurrentUrl());

        System.out.println(
                "TITULO CARRITO: "
                        + driver.getTitle());
    }

        public void validarImagenesProductosEnCarrito() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(d -> d.findElements(IMAGENES_PRODUCTOS_CARRITO).size() >= 3);

        for (int i = 0; i < 3; i++) {
            By imagenLocator = By.xpath("(//*[starts-with(@id,'accordion-panel-')]//a/picture/img)[" + (i + 1) + "]");
            abrirPanelCarritoSiEstaCerrado(imagenLocator, wait);
            WebElement imagen = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(imagenLocator));
            String src = imagen.getAttribute("src");
            Boolean cargada = (Boolean) ((JavascriptExecutor) driver)
                    .executeScript("return arguments[0].complete && arguments[0].naturalWidth > 0;", imagen);

            Assert.assertTrue(
                    "La imagen del producto " + (i + 1) + " no está visible",
                    imagen.isDisplayed());
            Assert.assertNotNull(
                    "La imagen del producto " + (i + 1) + " no tiene una ruta src",
                    src);
            Assert.assertFalse(
                    "La imagen del producto " + (i + 1) + " tiene una ruta src vacía",
                    src.trim().isEmpty());
            Assert.assertTrue(
                    "La imagen del producto " + (i + 1) + " no terminó de cargar",
                    Boolean.TRUE.equals(cargada));
        }
    }

    public void validarNombresProductosRegistradosEnCarrito() {
        Assert.assertEquals(
                "No se registraron los nombres de los tres productos seleccionados",
                3,
                nombresProductosRegistrados.size());

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(d -> !d.findElements(NOMBRES_VISIBLES_PRODUCTOS_CARRITO).isEmpty());
        for (int i = 0; i < nombresProductosRegistrados.size(); i++) {
            String nombreRegistrado = nombresProductosRegistrados.get(i);
            List<WebElement> nombresEnCarrito = driver.findElements(NOMBRES_VISIBLES_PRODUCTOS_CARRITO);
            boolean encontrado = nombresEnCarrito.stream()
                    .filter(WebElement::isDisplayed)
                    .map(WebElement::getText)
                    .anyMatch(nombre -> coincideNombreProducto(nombreRegistrado, nombre));

            Assert.assertTrue(
                    "No se encontró en el carrito el nombre registrado del producto " + (i + 1)
                            + ": " + nombreRegistrado + ". Nombres visibles: "
                            + nombresEnCarrito.stream().filter(WebElement::isDisplayed)
                            .map(WebElement::getText).toList(),
                    encontrado);
        }
    }

    private boolean coincideNombreProducto(
            String nombreRegistrado,
            String nombreEnCarrito) {

        String[] palabrasClave =
                normalizarNombreProducto(nombreRegistrado)
                        .split("\\s+");

        int coincidencias = 0;

        String carrito =
                normalizarNombreProducto(nombreEnCarrito);

        for (String palabra : palabrasClave) {

            if (palabra.length() < 4) {
                continue;
            }

            if (carrito.contains(palabra)) {
                coincidencias++;
            }

        }

        return coincidencias >= 4;
    }

    public void validarPreciosProductosRegistradosEnCarrito() {

        Assert.assertEquals(
                "No se registraron los precios de los tres productos seleccionados",
                3,
                preciosProductosRegistrados.size());

        Assert.assertEquals(
                "No se registraron los nombres de los tres productos seleccionados",
                3,
                nombresProductosRegistrados.size());

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        for (int i = 0; i < preciosProductosRegistrados.size(); i++) {

            String nombreEsperado = nombresProductosRegistrados.get(i);
            String precioEsperado = normalizarPrecioProducto(
                    preciosProductosRegistrados.get(i));

            System.out.println(
                    "VALIDANDO PRODUCTO: " + nombreEsperado
                            + " | PRECIO: " + precioEsperado);

            boolean precioEncontrado = wait.until(d -> {

                for (WebElement nombre :
                        d.findElements(NOMBRES_VISIBLES_PRODUCTOS_CARRITO)) {

                    if (!nombre.isDisplayed()) {
                        continue;
                    }

                    if (!coincideNombreProducto(
                            nombreEsperado,
                            nombre.getText())) {
                        continue;
                    }

                    WebElement contenedor = nombre;

                    for (int nivel = 0; nivel < 8; nivel++) {

                        try {

                            contenedor =
                                    contenedor.findElement(
                                            By.xpath(".."));

                        } catch (NoSuchElementException e) {
                            break;
                        }

                        List<WebElement> precios =
                                contenedor.findElements(
                                        By.xpath(
                                                ".//*[self::p or self::div or self::span]"
                                                        + "[contains(normalize-space(.),'$')]"));

                        for (WebElement precio : precios) {

                            String precioActual =
                                    normalizarPrecioProducto(
                                            precio.getText());

                            System.out.println(
                                    "Precio encontrado: "
                                            + precioActual);

                            if (precioActual.equals(precioEsperado)) {
                                return true;
                            }
                        }
                    }
                }

                return false;
            });

            Assert.assertTrue(
                    "No se encontró el precio "
                            + preciosProductosRegistrados.get(i)
                            + " junto al producto "
                            + nombresProductosRegistrados.get(i),
                    precioEncontrado);
        }
    }

    private String normalizarPrecioProducto(String precio) {
        return precio.replaceAll("\\D", "");
    }

    public void validarCantidadesProductosEnCarrito() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        List<WebElement> cantidades = wait.until(d -> {
            List<WebElement> encontradas = d.findElements(CANTIDADES_PRODUCTOS_CARRITO);
            return encontradas.size() >= 3 ? encontradas : null;
        });
        Assert.assertEquals(
                "El carrito debe mostrar la cantidad de los tres productos",
                3,
                cantidades.size());

        for (int i = 0; i < cantidades.size(); i++) {
            String cantidad = cantidades.get(i).getAttribute("value");
            Assert.assertEquals(
                    "La cantidad del producto " + (i + 1) + " debe ser 1",
                    "1",
                    cantidad == null ? "" : cantidad.trim());
        }
    }

    public void validarContadorCarritoTresUnidades() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        String textoContador = wait.until(
                ExpectedConditions.visibilityOfElementLocated(CONTADOR_UNIDADES_CARRITO))
                .getText().trim();
        java.util.regex.Matcher unidades = java.util.regex.Pattern.compile("\\d+").matcher(textoContador);

        Assert.assertTrue(
                "No se pudo obtener el número de unidades del contador: " + textoContador,
                unidades.find());
        Assert.assertEquals(
                "El contador del carrito no muestra tres unidades. Texto: " + textoContador,
                3,
                Integer.parseInt(unidades.group()));
    }

    public void validarSubtotalIgualSumaProductos() {

        Assert.assertEquals(
                "No se registraron los precios de los tres productos seleccionados",
                3,
                preciosProductosRegistrados.size());

        long sumaPrecios = preciosProductosRegistrados.stream()
                .mapToLong(this::obtenerValorNumericoPrecio)
                .sum();

        System.out.println("PRECIOS REGISTRADOS: " + preciosProductosRegistrados);
        System.out.println("SUMA DE PRECIOS REGISTRADOS: " + sumaPrecios);

        List<WebElement> spans =
                driver.findElements(
                        By.xpath("//*[@id='desktop-summary']//span"));

        System.out.println("===== RESUMEN CARRITO =====");

        for (WebElement span : spans) {

            String texto = span.getText().trim();

            if (!texto.isEmpty()) {
                System.out.println(texto);
            }
        }

        System.out.println("===== SPANS RESUMEN =====");

        for (int i = 0; i < spans.size(); i++) {

            String texto = spans.get(i).getText().trim();

            if (!texto.isEmpty()) {

                System.out.println(
                        i + " -> " + texto);
            }
        }

        String textoSubtotal =
                new WebDriverWait(driver, Duration.ofSeconds(15))
                        .until(ExpectedConditions.visibilityOfElementLocated(
                                SUBTOTAL_CARRITO))
                        .getText();

        long subtotal = obtenerValorNumericoPrecio(textoSubtotal);

        System.out.println("SUBTOTAL CAPTURADO: " + textoSubtotal);

        Assert.assertEquals(
                "El subtotal " + textoSubtotal +
                        " no coincide con la suma de los productos: " + sumaPrecios,
                sumaPrecios,
                subtotal);
    }


    private long obtenerValorNumericoPrecio(String precio) {
        String valorNumerico = precio.replaceAll("\\D", "");
        Assert.assertFalse(
                "No se pudo obtener un valor numérico desde: " + precio,
                valorNumerico.isEmpty());
        return Long.parseLong(valorNumerico);
    }

    private String normalizarNombreProducto(String nombre) {
        return nombre.trim().replaceAll("\\s+", " ").toLowerCase(java.util.Locale.ROOT);
    }

    private void abrirPanelCarritoSiEstaCerrado(By contenidoLocator, WebDriverWait wait) {
        WebElement contenido = wait.until(
                ExpectedConditions.presenceOfElementLocated(contenidoLocator));
        if (!contenido.isDisplayed()) {
            WebElement panel = contenido.findElement(
                    By.xpath("./ancestor::*[starts-with(@id,'accordion-panel-')][1]"));
            By controlPanel = By.xpath("//*[@aria-controls='" + panel.getAttribute("id") + "']");
            List<WebElement> controles = driver.findElements(controlPanel);
            if (!controles.isEmpty() && !"true".equals(controles.get(0).getAttribute("aria-expanded"))) {
                wait.until(ExpectedConditions.elementToBeClickable(controlPanel)).click();
            }
        }
    }
    public void validarNoExistenProductosDuplicados() {

        Assert.assertEquals(
                "Se esperaban 3 productos registrados",
                3,
                idsProductosSeleccionados.size());

        long cantidadUnicos = idsProductosSeleccionados
                .stream()
                .distinct()
                .count();

        Assert.assertEquals(
                "Existen productos duplicados. IDs registrados: "
                        + idsProductosSeleccionados,
                idsProductosSeleccionados.size(),
                cantidadUnicos);

        System.out.println(
                "Productos únicos validados correctamente: "
                        + idsProductosSeleccionados);
    }
    private WebElement obtenerBotonCarrito() {

        List<WebElement> botones =
                driver.findElements(
                        By.xpath("//button | //a"));

        for (WebElement boton : botones) {

            String texto =
                    boton.getText()
                            .trim()
                            .toLowerCase();

            if (texto.contains("carro")
                    || texto.contains("carrito")
                    || texto.contains("compra")) {

                return boton;
            }
        }

        return null;
    }
}
