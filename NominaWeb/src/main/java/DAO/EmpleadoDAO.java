package DAO;

import Conexion.DBUtils;
import Model.Empleado;
import Model.Nomina;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmpleadoDAO {

    public static List<Empleado> mostrarTodaLaInformacion() {

        List<Empleado> empleados= new ArrayList<Empleado>();

        try (Connection con = DBUtils.getConnection();
             PreparedStatement ps = con.prepareStatement("select * from empleados");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String nombre = rs.getString("nombre");
                String dni = rs.getString("dni");
                String sexo = rs.getString("sexo");
                Integer categoria = rs.getInt("categoria");
                Integer anyos = rs.getInt("anos");

                Empleado e = new Empleado(nombre,dni,sexo,categoria,anyos);
                empleados.add(e);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return empleados;
    }

    public static double sueldoPorDni(String dni) {
        double sueldo = 0;
        String sql = "SELECT salario FROM nominas WHERE dni = ?";

        try (Connection con = DBUtils.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, dni);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    sueldo = rs.getDouble("salario");
                }
            }catch (Exception e){
                System.out.println(e.getMessage());
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return sueldo;
    }

    public static Empleado empleadoPorDni(String dni) {
        Empleado emp=null;
        String sql = "SELECT * FROM empleados WHERE dni = ?";

        try (Connection con = DBUtils.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, dni);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String nombre = rs.getString("nombre");
                    String sexo = rs.getString("sexo");
                    Integer categoria = rs.getInt("categoria");
                    Integer anyos = rs.getInt("anos");

                    emp = new Empleado(nombre,dni,sexo,categoria,anyos);
                }
            }catch (Exception e) {
                System.out.println(e.getMessage());
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return emp;
    }

    public static void modificarPorDni(Empleado emp) {
        String sentencia = "update empleados set nombre=?, sexo=?, anos = ?, categoria=? where dni = ?;";
        try (Connection con = DBUtils.getConnection();
             PreparedStatement ps = con.prepareStatement(sentencia);) {

            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getSexo());
            ps.setInt(3, emp.getAnyos());
            ps.setInt(4, emp.getCategoria());
            ps.setString(5, emp.getDni());

            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void actualizarSueldo(String dni){
        String select = "select nombre, sexo, dni, categoria, anos from empleados WHERE dni = ?;";
        String insert = "update nominas set salario = ? WHERE dni =?;";

        try (Connection con = DBUtils.getConnection();
             PreparedStatement ps = con.prepareStatement(select);
             ) {

            ps.setString(1, dni);

            try(ResultSet rs = ps.executeQuery();
                PreparedStatement psInsert = con.prepareStatement(insert)){

            Nomina n = new Nomina();

            if (rs.next()) {
                Empleado e = new Empleado(rs.getString("nombre"), rs.getString("sexo"), rs.getString("dni"),
                        rs.getInt("categoria"), rs.getInt("anos"));
                int sueldo = n.sueldo(e);

                psInsert.setInt(1, sueldo);
                psInsert.setString(2, dni);
                psInsert.executeUpdate();
            }
            }catch(Exception e){
            System.out.println(e.getMessage());
        }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
