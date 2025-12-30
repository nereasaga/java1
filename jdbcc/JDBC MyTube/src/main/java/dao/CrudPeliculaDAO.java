package dao;

import modelo.Pelicula;

import java.sql.SQLException;
import java.util.List;

public interface CrudPeliculaDAO extends CrudDAO<Pelicula> {
    List<Pelicula> listarPorGenero(long idGenero) throws SQLException;
}