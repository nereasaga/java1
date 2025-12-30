package es.ipartek.EjercicioGenericos2.modelo;

public interface IBolsaRepositorio <T>{
    public void agregar( T elemento ) throws PesoException, CapacidadException;
    public T[] listado( Class<T> tipo);
    public double calcularPeso();
    public double calcularImporte();
    public T obtenerMasPesado();
    public T obtenerMasCaro();

}
