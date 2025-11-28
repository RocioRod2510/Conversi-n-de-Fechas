import java.time.LocalDate;
 import java.time.format.DateTimeFormatter;
 import java.time.format.DateTimeParseException;
 import java.util.Scanner;
 public class FechaConversion {
     public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
         DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
         while (true) {
             System.out.print("Ingresa una fecha en formato YYYY-MM-DD: ");
             String fechaStr = scanner.nextLine();
             try {
                 LocalDate fecha = LocalDate.parse(fechaStr, formatter);
                 LocalDate semanaDespues = fecha.plusWeeks(1);
                 LocalDate mesAntes = fecha.minusMonths(1);
                 System.out.println("Una semana después: " + semanaDespues.format(formatter));
                 System.out.println("Un mes antes: " + mesAntes.format(formatter));
                 break; // Sale del bucle si la fecha es válida
             } catch (DateTimeParseException e) {
                 System.out.println("Error: Formato de fecha incorrecto. Intenta de nuevo.");
             }
         }
         scanner.close();
     }
 }