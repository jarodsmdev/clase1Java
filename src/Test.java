
import java.util.Scanner;



/**
 *
 * @author jarod
 */
public class Test {
    public static void main(String[] args) {
        Libro libro1 = new Libro();

        Libro libro2 = new Libro("123", "Casa de los espíritus", "Isabel Allende", true);
        
        Usuario usuario1 = new Usuario("41", "Jarod");
        Usuario usuario2 = new Usuario();
        
        usuario1.agregarLibro(libro2);
        usuario1.agregarLibro("74", "libroalkdsljfa", "autorb", true);
        usuario1.agregarLibro(libro2);
        usuario1.agregarLibro(new Libro("74", "libroalkdsljfa", "autorb", true));
        usuario1.mostrarLibrosPrestados();
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa tu nombre:");
        String nombre = sc.nextLine();
        System.out.println("Hola " + nombre);
        System.out.println("ingrea tu edad");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.println("edad " + edad);
    }
}
