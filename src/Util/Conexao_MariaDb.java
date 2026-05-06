/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Util;

import java.sql.*;

/**
 *
 * @author joaov
 */
public class Conexao_MariaDb {
    public Connection conexao;
    
    public Connection conectarBanco(){
        try {
            Class.forName("org.mariadb.jdbc.Driver").newInstance();
        }
        catch (ClassNotFoundException | InstantiationException | IllegalAccessException cnfe){
            System.out.println("Erro de conexão de Classe! "+cnfe.getMessage());
        } try{
            return conexao = DriverManager.getConnection("jdbc:mariadb://localhost:3306/sistema","root","sauble");
        } catch (SQLException e){
            System.out.println("Erro de conexão fonte de dados! "+e.getMessage());
        }
        return null;
    }
    
}
