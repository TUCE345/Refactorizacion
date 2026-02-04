import java.util.*;

public class Facturador {
    
    static class Concierto {
        String nombre;
        String tipo;
        
        Concierto(String nombre, String tipo) {
            this.nombre = nombre;
            this.tipo = tipo;
        }
    }
    
    static class Actuacion {
        Concierto concierto;
        int asistentes;
        
        Actuacion(Concierto concierto, int asistentes) {
            this.concierto = concierto;
            this.asistentes = asistentes;
        }
    }
    
    public static void main(String[] args) {
        // Datos iniciales ahora p a g g p
        List<Concierto> catalogo = Arrays.asList(
            new Concierto("Tributo Robe", "heavy"),
            new Concierto("Homenaje Queen", "rock"),
            new Concierto("Magia Knoppler", "rock"),
            new Concierto("Demonios Rojos", "heavy")
        );
        
        List<Actuacion> actuaciones = Arrays.asList(
            new Actuacion(catalogo.get(0), 2000),
            new Actuacion(catalogo.get(2), 1200),
            new Actuacion(catalogo.get(0), 950),
            new Actuacion(catalogo.get(3), 1140)
        );
        
        generarFactura("Ayuntamiento de Badajoz", actuaciones);
    }
    
    static void generarFactura(String cliente, List<Actuacion> actuaciones) {
        double total = 0;
        int creditos = 0;
        
        System.out.println("FACTURA DE ACTUACIONES");
        System.out.println("Cliente: " + cliente);
        System.out.println("========================================");
        
        for(Actuacion act : actuaciones) {
            double precio = calcularPrecio(act.concierto.tipo, act.asistentes);
            int puntos = calcularCreditos(act.concierto.tipo, act.asistentes);
            
            total += precio;
            creditos += puntos;
            
            mostrarDetalle(act.concierto.nombre, act.asistentes, precio, puntos);
        }
        
        mostrarResumen(total, creditos);
    }
    
    static double calcularPrecio(String tipo, int asistentes) {
        if(tipo.equals("heavy")) {
            return 4000 + Math.max(20 * (asistentes - 500), 0);
        } else {
            return 3000 + Math.max(30 * (asistentes - 1000), 0);
        }
    }
    
    static int calcularCreditos(String tipo, int asistentes) {
        int puntos = Math.max(asistentes - 500, 0);
        if(tipo.equals("heavy")) {
            puntos += asistentes / 5;
        }
        return puntos;
    }
    
    static void mostrarDetalle(String nombre, int asistentes, double precio, int creditos) {
        System.out.println("\tConcierto: " + nombre);
        System.out.println("\t\tAsistentes: " + asistentes);
        System.out.println("\t\tImporte: " + String.format("%.2f", precio) + " euros");
        System.out.println("\t\tCréditos: " + creditos);
        System.out.println();
    }
    
    static void mostrarResumen(double total, int creditos) {
        double iva = total * 0.21;
        
        System.out.println("========================================");
        System.out.printf("BASE IMPONIBLE: %.2f euros\n", total);
        System.out.printf("IVA (21%%): %.2f euros\n", iva);
        System.out.printf("TOTAL FACTURA: %.2f euros\n", total + iva);
        System.out.println("Créditos totales: " + creditos);
    }
}

	
