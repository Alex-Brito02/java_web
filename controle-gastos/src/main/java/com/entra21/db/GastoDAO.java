package com.entra21.db;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.util.ArrayList;

import com.entra21.model.Gasto;
import com.entra21.db.ConexaoDB;

public class GastoDAO {

    public boolean inserirGasto(Gasto gasto) {

        String sql = "INSERT INTO gastos (usuario_id, descricao, valor, data_gasto, categoria) VALUES   (?, ?, ?, ?, ?)";

        try (
                Connection conexao = ConexaoDB.conectar();
                PreparedStatement comando = conexao.prepareStatement(sql)

        ) {

            comando.setInt(1, gasto.getUsuarioId());
            comando.setString(2, gasto.getDescricao());
            comando.setDouble(3, gasto.getValor());
            comando.setDate(4, Date.valueOf(gasto.getDataGasto()));
            comando.setString(5, gasto.getCategoria());

            int linhasAfetada = comando.executeUpdate();
            return linhasAfetada > 0;

        } catch (Exception e) {

            System.out.println(e.getMessage());
            return false;

        }
    }

    public ArrayList listarGastosDoUsuario(int usuarioId) {

        String sql = "SELECT " FROM gastos WERE usuario_id = ? ORDER BY data_gasto DESC";
        ArrayLista<Gasto> listaGastos = new ArrayLista<>();


        try (
        Connection conexao = ConexaoDB 
    ) {
        
    comando.setInt(1, usuarioId);
    resuultado resultado = comando.executeQuery();

    while(resultado.next()) {

    Gasto gasto = new Gasto(
    usuarioId,
    resultado.getString("discricao"),
    resultado.getDouble("valor"),
    resultado.getDate("data_gasto").toLocalIdate(),
    resultado.getString("categoria")

    );

    gasto.setId(resltadi.getInt("id"));
    listaGastos.add(gasto);
    

        
    } catch (Exception e) {
     throw new RuntimeException
    }

    }

}
