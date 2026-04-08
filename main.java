import java.util.Scanner;
import java.util.Stack;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Metodos m = new Metodos();
        Stack<PaginaWeb> pila = new Stack<>();

        boolean seguir = true;

        while (seguir) {

            System.out.println("NAVEGADOR WEB");
            System.out.println("1. Visitar nueva pagina");
            System.out.println("2. Retroceder");
            System.out.println("3. Ver historial");
            System.out.println("4. Salir");

            int opt = m.validarEntero(sc);
            opt = m.validarRango(1, 4, opt, sc);

            switch (opt) {
                case 1:
                    pila = m.visitarPagina(pila, sc);
                    break;

                case 2:
                    pila = m.retroceder(pila);
                    break;

                case 3:
                    m.mostrarHistorial(pila);
                    break;

                case 4:
                    System.out.println("Cerrando navegador...*cargando*");
                    seguir = false;
                    break;
            }
        }
    }
}