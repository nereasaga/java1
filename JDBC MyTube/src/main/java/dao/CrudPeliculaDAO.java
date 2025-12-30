package dao;

import modelo.Pelicula;

import java.sql.SQLException;
import java.util.List;

public interface CrudPeliculaDAO<P> extends CrudDAO<Pelicula>{

    public List<Pelicula> listarPorGenero(long idgenero) throws SQLException;

}
