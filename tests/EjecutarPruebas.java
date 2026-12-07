import org.junit.runner.Description;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;

import java.util.HashMap;
import java.util.Map;

/**
 * Ejecuta las pruebas y muestra un reporte con el resultado de cada caso.
 */
public class EjecutarPruebas {

    public static void main(String[] args) {
        JUnitCore junit = new JUnitCore();
        Map<String, String> fallidas = new HashMap<>();
        System.out.println("RESULTADOS DE LAS PRUEBAS");
        System.out.println();
        junit.addListener(new RunListener() {
            @Override
            public void testFailure(Failure f) {
                String detalle = f.getMessage();
                if (detalle == null || detalle.isEmpty()) {
                    detalle = "el resultado obtenido no coincide con el esperado";
                }
                fallidas.put(f.getDescription().getMethodName(), detalle);
            }

            @Override
            public void testFinished(Description d) {
                String metodo = d.getMethodName();
                String nombre = metodo.replace("_", " - ");
                if (fallidas.containsKey(metodo)) {
                    System.out.println(String.format("%-40s %s", nombre, "FALLO"));
                    for (String linea : fallidas.get(metodo).split("\\R")) {
                        System.out.println("      " + linea);
                    }
                } else {
                    System.out.println(String.format("%-40s %s", nombre, "CORRECTO"));
                }
            }
        });
        Result r = junit.run(ProductoTest.class);
        int correctas = r.getRunCount() - r.getFailureCount();
        System.out.println();
        System.out.println("Resultado: " + correctas + " de " + r.getRunCount() + " pruebas satisfactorias.");
        System.exit(r.wasSuccessful() ? 0 : 1);
    }
}
