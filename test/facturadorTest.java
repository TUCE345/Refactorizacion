import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class facturadorTest {

   @Test
   @DisplayName("Test constructor valido")
   public void testConstructorValido() {
	   Facturador facturador = new Facturador();
	   assertNotNull(facturador, "El constructor devuelve null.");
   }

   @Test
   @DisplayName("Test cabecera correcta")
   public void testCabeceraCorrecta() {
      PrintStream salidaConsola = System.out;
      ByteArrayOutputStream baos = new ByteArrayOutputStream();
      PrintStream salidaTest = new PrintStream(baos);
      System.setOut(salidaTest);
      try {
         Facturador.main(null);
      } catch(Exception e) {
         fail("Excepcion inesperada.");
      }
      System.setOut(salidaConsola);
      assertTrue(baos.toString().contains("FACTURA DE ACTUACIONES"), "La salida no contiene la cabecera esperada.");
   }

   @Test
   public void testRegresionSalidaFacturador() {
      ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
      PrintStream originalOut = System.out;
      System.setOut(new PrintStream(outputStream));
      
      try {
         Facturador.main(new String[]{});
         String salida = outputStream.toString();
         
         assertTrue(salida.contains("72800.0"));
         assertTrue(salida.contains("15288.00"));
         assertTrue(salida.contains("88088.00"));
         assertTrue(salida.contains("4108"));
             
      } catch(Exception e) {
         fail("Excepcion inesperada.");
      } finally {
         System.setOut(originalOut);
      }
   }
}
    

    