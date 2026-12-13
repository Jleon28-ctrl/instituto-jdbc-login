package dao;
import conexiones.conectorMySQL;
import modelos.Estudiante;
import modelos.Materia;

import java.sql.*;

public class MateriaDAO {
    private conectorMySQL mysql = new conectorMySQL();

    public void consultarMateria(){
        String sql = "SELECT * FROM asignaturas;";

        try {
            Connection conexion = mysql.conectar();
            Statement sentencia = conexion.createStatement();
            ResultSet resultado = sentencia.executeQuery(sql);

            while(resultado.next()){
                System.out.println(resultado.getInt("id") + " | " + resultado.getString("codigo") + " | " + resultado.getString("nombre") + " | " + resultado.getInt("creditos") + " | " + resultado.getInt("horas"));
            }
            resultado.close();
            sentencia.close();
            conexion.close();

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public void insertarMateria(Materia materia){
        String sql = "INSERT INTO asignaturas" + "(codigo, nombre, creditos, horas)" + "VALUES (?,?,?,?)";
        try {
            Connection conexion = mysql.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql);
            sentencia.setString(1, materia.getCodigo());
            sentencia.setString(2, materia.getNombre());
            sentencia.setInt(3, materia.getCreditos());
            sentencia.setInt(4, materia.getHoras());

            sentencia.executeUpdate();

            sentencia.close();
            conexion.close();

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
