package servicio;

import dao.ClienteDAO;
import dao.CrudDAO;
import dao.CuentaDAO;
import datasource.Database;
import modelo.Cliente;
import modelo.Cuenta;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;
import java.util.stream.Collectors;

public class ServicioImpl implements Servicio{
    @Override
    public List<Cliente> listarClientes() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        try(Connection con = Database.getConnection()) {
            CrudDAO<Cliente> claseDAO = new ClienteDAO(con);
            clientes = claseDAO.listar();
        }
        return clientes;
    }

    @Override
    public void altaCliente(Cliente objCliente) throws SQLException {
        try (Connection con = Database.getConnection()) {
            CrudDAO<Cliente> clienteDAO = new ClienteDAO(con);
            clienteDAO.insertar(objCliente);
        }
    }

    @Override
    public void altaCuenta(Cuenta objCuenta) throws SQLException {
        try (Connection con = Database.getConnection()) {
            CrudDAO<Cuenta> cuentaDAO = new CuentaDAO(con);
            cuentaDAO.insertar(objCuenta);
        }
    }

    @Override
    public void actualizarCuenta(Cuenta objCuenta) throws SQLException {
        try (Connection con = Database.getConnection()) {
            CrudDAO<Cuenta> cuentaDAO = new CuentaDAO(con);
            cuentaDAO.actualizar(objCuenta);
        }
    }

    @Override
    public List<Cuenta> listarCuentas() throws SQLException {
        List<Cuenta> cuentas = new ArrayList<>();
        try(Connection con = Database.getConnection()) {
            CrudDAO<Cuenta> cuentaDAO = new CuentaDAO(con);
            cuentas = cuentaDAO.listar();
        }
        return cuentas;
    }

    @Override
    public void transferencia(Cuenta origen, Cuenta destino, float saldo) throws SQLException {
        try (Connection con = Database.getConnection()) {
            CrudDAO<Cuenta> cuentaDAO = new CuentaDAO(con);
            // Cálculos
            origen.setSaldo(origen.getSaldo()-saldo);
            destino.setSaldo(destino.getSaldo()+saldo);
            // Actualizar bbdd
            cuentaDAO.actualizar(origen);
            cuentaDAO.actualizar(destino);
        }

    }

    @Override
    public void bajaCuenta(Cuenta cuenta) throws SQLException {
        try (Connection con = Database.getConnection()) {
            CrudDAO<Cuenta> cuentaDAO = new CuentaDAO(con);
            cuentaDAO.eliminar(cuenta);
        }
    }

    @Override
    public Map<String, Double> saldoMedioCliente() throws SQLException {
        Map<String, Double> saldoMedio = new TreeMap<>();
        try(Connection con = Database.getConnection()) {
            CrudDAO<Cuenta> cuentaDAO = new CuentaDAO(con);
            saldoMedio = cuentaDAO.listar().stream()
                    .collect(Collectors.groupingBy(c -> c.getCliente().getNombre(),
                            Collectors.averagingDouble(c -> c.getSaldo())));
        }
        return saldoMedio;
    }
}
