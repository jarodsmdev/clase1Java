
import java.util.List;


/**
 *
 * @author jarod
 */
public class Libro {
    // Atributos
    private String idLibro;
    private String titulo;
    private String autor;
    private boolean disponible;
    
    // Constructor
    public Libro(String idLibro, String titulo, String autor, boolean disponible) {
        this.idLibro = idLibro;
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = disponible;
      
    }

    public Libro() {
    }

    public Libro(String idLibro) {
        this.idLibro = idLibro;
    }

    public String getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(String idLibro) {
        this.idLibro = idLibro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String mostrarDatos(){
        return "Titulo: " + this.getTitulo() + " Autor:" + this.autor;
    }
    
}
