package repository;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Repository;

import model.Libro;
import java.util.ArrayList;
import java.util.List;

@Repository
public class LibroRepository {
    private List <Libro> listaLibros = new ArrayList<>();


    public List<Libro> obtenerLibros(){
        return listaLibros;
    }

    public Libro buscarPorId(int id){
        for(Libro libro:listaLibros){
            if(libro.getId()==id){

            
                return libro;
            }
        }
        return null;
    }

    public Libro buscarPorIsbn(String isbn){
        for(Libro libro:listaLibros){
            if(libro.getIsbn()==isbn){

            
                return libro;
            }
        }
        return null;
    }

    public Libro guardar(Libro lib){
        listaLibros.add(lib);
        return lib;
    }

    public Libro actualizar(Libro lib){
        int id=0;
        int idPosicion=0;
        for (int i = 0; i <listaLibros.size();i++){
            id= lib.getId();
            idPosicion=1;
        }
        Libro libro = new Libro();
        libro.setId(id);
        libro.setTitulo(lib.getTitulo());
        libro.setAutor(lib.getAutor());
        libro.setFechaPublicacion(lib.getFechaPublicacion());
        libro.setEditorial(lib.getEditorial());
        libro.setIsbn(lib.getIsbn());

        listaLibros.set(idPosicion, libro);
        return libro; 
    }
    public void eliminar(int id){
        Libro libro  = buscarPorId(id);
        if (libro != null) {
            listaLibros.remove(id);
            
        }
    }

    

    

}
