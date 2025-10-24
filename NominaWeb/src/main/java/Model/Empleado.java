/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Raquel L A
 */
public class Empleado extends Persona {

    private int categoria;
    public int anyos;

    public Empleado(String nombre, String dni, String sexo, int categoria, int anyos) {
        super(nombre, dni, sexo);
        if (categoria < 1 || categoria > 10 || anyos < 0 || nombre == null || nombre == "" || dni == null || dni == ""
                || sexo == null || sexo == "") {
            System.out.println("No se pueden rllenar los datos");
        }
        this.categoria = categoria;
        this.anyos = anyos;
    }

    public Empleado(String nombre, String sexo, String dni) throws DatosNoCorrectosException {
        super(nombre, sexo, dni);
        if (nombre == null || nombre == "" || dni == null || dni == "" || sexo == null || sexo == "") {
            throw new DatosNoCorrectosException();
        }
        categoria = 1;
        anyos = 0;
    }

    public void setCategoria(int categoria) {
        this.categoria = categoria;
    }

    public int getCategoria() {
        return categoria;
    }

    public int getAnyos() {
        return anyos;
    }

    public void setAnyos(int anyos) {
        this.anyos = anyos;
    }

    public void incrAnyo() {
        anyos++;
    }

    /**
     * Imprime los datos del empleado
     */
    public void imprime() {
        System.out.println(
                "nombre: " + nombre + ", dni: " + dni + ",sexo: " + sexo + ", categoria: " + categoria + ", años:"
                        + anyos);
    }

}
