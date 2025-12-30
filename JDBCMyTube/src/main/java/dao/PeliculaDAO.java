package dao;

import modelo.Genero;
import modelo.Pelicula;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PeliculaDAO implements CrudDAO<Pelicula>  {

    private Connection con;

    public PeliculaDAO(Connection connection) {this.con = connection;}

    @Override
    public List<Pelicula> listar() throws SQLException {
        List<Pelicula> peliculas = new ArrayList<>();
        CrudDAO<Genero> generoDAO = new GeneroDAO(con);
        String sql = "SELECT idpelicula, titulo, idgenero, adulto, anyo, visionados FROM peliculas";
        try(Statement st = con.createStatement()) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Pelicula pelicula = new Pelicula();
                pelicula.setId(rs.getLong("idpelicula"));
                pelicula.setTitulo(rs.getString("titulo"));
                pelicula.setAdulto(rs.getBoolean("adulto"));
                pelicula.setAnyo(rs.getInt("anyo"));
                pelicula.setVisionados(rs.getInt("visionados"));
                Genero genero = generoDAO.obtener(rs.getLong("idgenero"));
                pelicula.setGenero(genero);
                peliculas.add(pelicula);
            }
        }
        return peliculas;
    }

    @Override
    public Pelicula obtener(Long id) throws SQLException {
        Pelicula pelicula = new Pelicula();
        CrudDAO<Genero> generoDAO = new GeneroDAO(con);
        String sql = "SELECT idpelicula, titulo, idgenero, adulto, anyo, visionados FROM peliculas WHERE idpelicula = ?";
        try(PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setLong(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                pelicula = new Pelicula();
                pelicula.setId(rs.getLong("idpelicula"));
                pelicula.setTitulo(rs.getString("titulo"));
                pelicula.setAdulto(rs.getBoolean("adulto"));
                pelicula.setAnyo(rs.getInt("anyo"));
                pelicula.setVisionados(rs.getInt("visionados"));
                Genero genero = generoDAO.obtener(rs.getLong("idgenero"));
                pelicula.setGenero(genero);
            }
        }
        return pelicula;
    }

    @Override
    public void alta(Pelicula elemento) throws SQLException {

    }

    @Override
    public void actualizar(Pelicula elemento) throws SQLException {

    }

    @Override
    public void eliminar(Pelicula elemento) throws SQLException {

    }
}
