package dao;

import java.sql.SQLException;
import java.util.List;

public interface DAO<T> {

    void inserir(T objeto) throws SQLException;

    List<T> listarTodos() throws SQLException;

    T buscarPorId(int id) throws SQLException;

    boolean atualizar(T objeto) throws SQLException;

    boolean excluir(int id) throws SQLException;
}