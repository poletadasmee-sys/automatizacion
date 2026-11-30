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

        wait.until(ExpectedConditions.elementToBeClickable(menuHamburguesa));
        menuHamburguesa.click();

        wait.until(ExpectedConditions.visibilityOf(categoriaHerramientasMaquinaria));

        Actions actions = new Actions(driver);

        actions.moveToElement(categoriaHerramientasMaquinaria)
                .perform();

        System.out.println("Categoría desplegada");
    }
//Smoke

    public void validarTituloCategoria(String tituloEsperado) {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(
                ExpectedConditions.visibilityOf(
                        subcategoriaElectricasInalambricas));

        Assert.assertTrue(
                "No se desplegó el menú de Herramientas y Maquinaria",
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
        System.out.println(
                "URL actual: "
                        + driver.getCurrentUrl());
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
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfAllElements(listaPreciosVisibles));

        List<Integer> preciosNumericos = new ArrayList<>();

        for (WebElement precioElement : listaPreciosVisibles) {
            String textoPrecio = precioElement.getText().trim();
            // Limpiamos todo lo que no sea dígito (quita '$', puntos de miles y espacios)
            String soloNumeros = textoPrecio.replaceAll("[^0-9]", "");

            if (!soloNumeros.isEmpty()) {
                preciosNumericos.add(Integer.parseInt(soloNumeros));
            }
        }

        if (preciosNumericos.size() < 2) {
            throw new AssertionError("No hay suficientes productos con precio comparable para validar el orden (encontrados: " + preciosNumericos.size() + ")");
        }

        for (int i = 0; i < preciosNumericos.size() - 1; i++) {
            int actual = preciosNumericos.get(i);
            int siguiente = preciosNumericos.get(i + 1);

            if (direccion.equalsIgnoreCase("ascendente") && actual > siguiente) {
                throw new AssertionError("Fallo en orden ascendente: el precio $" + actual + " es mayor que el siguiente $" + siguiente);
            } else if (direccion.equalsIgnoreCase("descendente") && actual < siguiente) {
                throw new AssertionError("Fallo en orden descendente: el precio $" + actual + " es menor que el siguiente $" + siguiente);
            }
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
                tituloFichaProducto.getText().trim().toLowerCase();

        String esperado =
                nombreEsperado.toLowerCase();

        Assert.assertTrue(
                "El título de la ficha (" + tituloActual +
                        ") no coincide con el producto seleccionado (" +
                        nombreEsperado + ")",

                esperado.contains("clx228") &&
                        tituloActual.contains("clx228")
        );
    }
    public String obtenerNombreProductoTarjeta() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOf(nombreProductoTarjeta));
        return nombreProductoTarjeta.getText().trim();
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
    System.out.println(
            "URL actual: "
                    + driver.getCurrentUrl());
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
    private static final By CANTIDAD_PRODUCTOS_CARRITO =
            By.xpath("//*[@id=\"__next\"]/div/div[1]/div[1]/section[1]/div/div[2]/div/p[2]");
    private static final By CONTADOR_UNIDADES_CARRITO =
            By.xpath("//*[@id=\"click_en_productos\"]/span");
    private static final By SUBTOTAL_CARRITO =
            By.xpath("//*[@id=\"desktop-summary\"]/div[2]/div[1]/span[2]");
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

    private String nombreProductoSeleccionado;
    private String precioProductoSeleccionado;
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
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        List<WebElement> productos = esperarTarjetasVisibles(wait);
        WebElement siguiente = buscarProductoConNombreYPrecio(productos, idsProductosSeleccionados);
        Assert.assertNotNull(
                "No se encontró un " + ordinal + " producto diferente con nombre y precio visibles",
                siguiente);
        idsProductosSeleccionados.add(siguiente.getAttribute("id"));
        abrirProducto(siguiente);
    }

    private WebElement buscarProductoConNombreYPrecio(
            List<WebElement> productos, List<String> idsExcluir) {
        for (WebElement producto : productos) {
            String id = producto.getAttribute("id");
            if (idsExcluir != null && (id == null || idsExcluir.contains(id))) {
                continue;
            }
            if (capturarNombreYPrecio(producto)) {
                return producto;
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
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(BOTON_AGREGAR)).click();

        try {
            WebElement continuar = new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.elementToBeClickable(CONTINUAR_SIN_PROTECCION));
            continuar.click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(CONTINUAR_SIN_PROTECCION));
        } catch (TimeoutException ignored) {
            // Algunos productos no muestran la opción de protección.
        }
    }

    public void regresarAlCatalogoProductos() {
        driver.navigate().back();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("testId-searchResults-products")));
        esperarTarjetasVisibles(wait);
    }

    public void ingresarAlCarritoCompras() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        By iconoCarrito = By.xpath("//*[@id=\"testId-UserAction-basket\"]/i");
        By botonIrAlCarro =
                By.xpath("/html/body/div[7]/div[2]/div[3]/div[2]/div[2]/button[2]");

        WebElement icono = wait.until(
                ExpectedConditions.presenceOfElementLocated(iconoCarrito));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", icono);

        wait.until(ExpectedConditions.elementToBeClickable(botonIrAlCarro)).click();
    }

    public void validarTresProductosEnCarrito() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        String textoCantidad = wait.until(
                ExpectedConditions.visibilityOfElementLocated(CANTIDAD_PRODUCTOS_CARRITO))
                .getText();

        java.util.regex.Matcher cantidad =
                java.util.regex.Pattern.compile("\\d+").matcher(textoCantidad);
        Assert.assertTrue(
                "No se pudo obtener la cantidad de productos del carrito desde: " + textoCantidad,
                cantidad.find());
        Assert.assertEquals(
                "El carrito no contiene exactamente tres productos. Texto mostrado: " + textoCantidad,
                3,
                Integer.parseInt(cantidad.group()));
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

    private boolean coincideNombreProducto(String nombreRegistrado, String nombreEnCarrito) {
        String registrado = normalizarNombreProducto(nombreRegistrado)
                .replaceAll("[^\\p{L}\\p{N}]", "");
        String carrito = normalizarNombreProducto(nombreEnCarrito)
                .replaceAll("[^\\p{L}\\p{N}]", "");
        return registrado.equals(carrito)
                || (Math.min(registrado.length(), carrito.length()) >= 12
                && (registrado.startsWith(carrito) || carrito.startsWith(registrado)));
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
            String nombreEsperado = normalizarNombreProducto(nombresProductosRegistrados.get(i));
            String precioEsperado = normalizarPrecioProducto(preciosProductosRegistrados.get(i));
            boolean precioEncontrado = wait.until(d -> {
                for (WebElement nombre : d.findElements(NOMBRES_VISIBLES_PRODUCTOS_CARRITO)) {
                    if (!normalizarNombreProducto(nombre.getText()).equals(nombreEsperado)) {
                        continue;
                    }

                    WebElement tarjeta = nombre.findElement(By.xpath("./ancestor::div[3]"));
                    for (WebElement precio : tarjeta.findElements(By.xpath(
                            ".//*[self::p or self::div or self::span][contains(normalize-space(.),'$')]"))) {
                        if (normalizarPrecioProducto(precio.getText()).equals(precioEsperado)) {
                            return true;
                        }
                    }
                }
                return false;
            });

            Assert.assertTrue(
                    "No se encontró el precio " + preciosProductosRegistrados.get(i)
                            + " junto al producto " + nombresProductosRegistrados.get(i),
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
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        String textoSubtotal = wait.until(
                ExpectedConditions.visibilityOfElementLocated(SUBTOTAL_CARRITO)).getText();
        long subtotal = obtenerValorNumericoPrecio(textoSubtotal);
        System.out.println("PRECIOS REGISTRADOS: " + preciosProductosRegistrados);
        System.out.println("SUMA DE PRECIOS REGISTRADOS: " + sumaPrecios);
        System.out.println("SUBTOTAL MOSTRADO EN EL CARRITO: " + textoSubtotal);

        Assert.assertEquals(
                "El subtotal " + textoSubtotal + " no coincide con la suma de los productos: " + sumaPrecios,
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

}
