import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.Before;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

/**
 * Pruebas de la funcionalidad Producto (casos CP01 a CP07).
 */
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ProductoTest {

    private Producto producto;

    @Before
    public void crearProducto() {
        producto = new Producto("P001", "Teclado", 350, 10);
    }

    /** Ejecuta mostrarInformacion() y regresa lo que imprimio en pantalla. */
    private String capturarSalida(Producto p) {
        PrintStream original = System.out;
        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        System.setOut(new PrintStream(salida));
        try {
            p.mostrarInformacion();
        } finally {
            System.setOut(original);
        }
        return salida.toString();
    }

    @Test
    public void CP01_crearProducto() {
        assertNotNull(producto);
    }

    @Test
    public void CP02_mostrarCodigo() {
        assertEquals("P001", producto.getCodigo());
        assertTrue(capturarSalida(producto).contains("P001"));
    }

    @Test
    public void CP03_mostrarNombre() {
        assertEquals("Teclado", producto.getNombre());
        assertTrue(capturarSalida(producto).contains("Teclado"));
    }

    @Test
    public void CP04_mostrarPrecio() {
        assertEquals(350, producto.getPrecio(), 0.001);
        String salida = capturarSalida(producto);
        assertTrue("El precio mostrado no es 350. Salida obtenida:\n" + salida,
                salida.contains("$350.00") || salida.contains("$350,00"));
    }

    @Test
    public void CP05_mostrarExistencia() {
        assertEquals(10, producto.getExistencia());
        assertTrue("No se muestra la existencia 10 unidades", capturarSalida(producto).contains("10 unidades"));
    }

    @Test
    public void CP06_mostrarInformacionCompleta() {
        String salida = capturarSalida(producto);
        assertTrue("Falta el codigo", salida.contains("Codigo:     P001"));
        assertTrue("Falta el nombre", salida.contains("Nombre:     Teclado"));
        assertTrue("Falta el precio", salida.contains("Precio:     $350"));
        assertTrue("Falta la existencia", salida.contains("Existencia: 10 unidades"));
    }

    @Test
    public void CP07_crearSegundoProducto() {
        Producto segundo = new Producto("P002", "Mouse", 180, 5);
        assertEquals("P002", segundo.getCodigo());
        assertEquals("Mouse", segundo.getNombre());
        assertEquals(180, segundo.getPrecio(), 0.001);
        assertEquals(5, segundo.getExistencia());
        assertEquals("Teclado", producto.getNombre());
    }
}
