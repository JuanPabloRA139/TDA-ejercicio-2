import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;


public class App {
    public static void main(String[] args) throws Exception {
        Deque<String> historial = new ArrayDeque<>();
        Scanner sc = new Scanner(System.in);

        historial.add("www.google.com");
        historial.add("www.youtube.com");
        historial.add("www.twitch.com");
        
        System.out.println("Páginas web: "+historial);

        String paginaAnterior = historial.pop();
        System.out.println("La página anterior es: "+paginaAnterior);

        String paginaActual = historial.peek();
        System.out.println("Página actual: "+ paginaActual);

        System.out.println("Ingresa una página: ");
        String paginaNueva = sc.nextLine();

        historial.add(paginaNueva);
        System.out.println("Página agregada: "+paginaNueva);

        System.out.println("Páginas totales: "+historial);

        
    }
}
