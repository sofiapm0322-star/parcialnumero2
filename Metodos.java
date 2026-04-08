import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.Stack;

public class Metodos {

    public int validarEntero(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Por favor digite un numero que sea valido porque es importante");
            sc.nextLine();
        }
        return sc.nextInt();
    }

    public String validarTexto(Scanner sc) {
        String texto = "";
        while (texto.trim().isEmpty()) {
            System.out.println("Ingrese un texto que porfa sea valido que es importante:");
            texto = sc.nextLine();
        }
        return texto;
    }

    public int validarRango(int min, int max, int num, Scanner sc) {
        while (num < min || num > max) {
            System.out.println("porfa ingrese un numero entre " + min + " y " + max);
            num = validarEntero(sc);
        }
        return num;
    }


    public Stack<PaginaWeb> visitarPagina(Stack<PaginaWeb> pila, Scanner sc) {
        sc.nextLine(); 

        PaginaWeb p = new PaginaWeb();

        System.out.println("porfa ingrese la URL:");
        p.setUrl(validarTexto(sc));

        System.out.println("porfa ingrese el titulo:");
        p.setTitulo(validarTexto(sc));

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        p.setFechaAcceso(LocalDateTime.now().format(formato));

        pila.push(p);

        System.out.println("Pagina agregada correctamente");
        return pila;

    }

    public Stack<PaginaWeb> retroceder(Stack<PaginaWeb> pila) {
        if (pila.isEmpty()) {
            System.out.println("No hay paginas en el historial");
        } else {
            PaginaWeb eliminada = pila.pop();
            System.out.println("Retrocediendo desde: " + eliminada.getTitulo());

            if (!pila.isEmpty()) {
                PaginaWeb actual = pila.peek();
                System.out.println("Pagina actual: " + actual.getTitulo());
            } else {
                System.out.println("No hay paginas disponibles");
            }
        }
        return pila;
    }

    public void mostrarHistorial(Stack<PaginaWeb> pila) {
        if (pila.isEmpty()) {
            System.out.println("El historial esta vacio");
        } else {
            System.out.println(" HISTORIAL ");
              for (PaginaWeb p : pila) {
                System.out.println("Titulo: " + p.getTitulo());
                System.out.println("URL: " + p.getUrl());
                System.out.println("Fecha: " + p.getFechaAcceso());
                System.out.println("- - -");
            }
        }
    }
}