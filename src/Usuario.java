
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author jarod
 */
public class Usuario {
    private String idUsuario;
    private String nombre;
    //private ArrayList<Libro> librosPrestados;
    private List<Libro> librosPrestados = new ArrayList<Libro>(); // DECLARACIÓN E INICIALIZACIÓN crud
    
    public Usuario() {
        
    }

    public Usuario(String idUsuario, String nombre) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

   //Metodo agregarLibro
    public boolean agregarLibro(String id, String titulo, String autor, boolean disponible){
        Libro libro = new Libro(id, titulo, autor, disponible);
        return this.librosPrestados.add(libro);
    }
    
    public boolean agregarLibro(Libro libro){
        return this.librosPrestados.add(libro);
    }
    
    public void mostrarLibrosPrestados(){
        for(Libro i: librosPrestados){
            System.out.println(i.mostrarDatos());
    }
    }
    
    //Metodo buscarLibro
    
    //Metodo eliminarLibro
    

}
