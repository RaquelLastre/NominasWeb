package Controller;

import DAO.EmpleadoDAO;
import Model.Empleado;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import javax.servlet.annotation.WebServlet;

/**
 * Controller.Servlet implementation class Controller.Servlet
 */
@WebServlet("/empresa")
public class Servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public Servlet() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pagina = request.getParameter("pagina");

        switch (pagina) {
            case "informacion":
                System.out.println("Usted ha presionado la opcion informacion");
                List<Empleado> lista = EmpleadoDAO.mostrarTodaLaInformacion();
                request.setAttribute("empleados",lista);
                request.getRequestDispatcher("views/informacion.jsp").forward(request, response);
                break;
            case "salario":
                System.out.println("Usted ha presionado la opcion salario");
                request.getRequestDispatcher("views/salario.jsp").forward(request, response);
                break;
            case "empleado":
                System.out.println("Usted ha presionado la opcion empleado");
                request.getRequestDispatcher("views/empleado.jsp").forward(request, response);
                break;
        }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pagina = request.getParameter("pagina");
        String dni="";
        Empleado emp = null;

        switch (pagina) {
            case "salario":
                dni = request.getParameter("dni");
                double sueld = EmpleadoDAO.sueldoPorDni(dni);
                request.setAttribute("sueldo", sueld);
                request.getRequestDispatcher("views/salario.jsp").forward(request, response);
                break;

            case "empleado":
                dni = request.getParameter("dni");
                emp = EmpleadoDAO.empleadoPorDni(dni);
                request.setAttribute("empleado", emp);
                request.getRequestDispatcher("views/empleado.jsp").forward(request, response);
                break;

            case "empleado_modificar":
                Empleado empOriginal = EmpleadoDAO.empleadoPorDni(request.getParameter("dni"));
                String nombre = request.getParameter("nombre");
                String sexo = request.getParameter("sexo");
                String categoria = request.getParameter("categoria");
                String anyos = request.getParameter("anyos");

                if(nombre==null||nombre.isEmpty()){
                    nombre = empOriginal.getNombre();
                }
                if(sexo==null||sexo.isEmpty()){
                    sexo = empOriginal.getSexo();
                }
                int cat=0;
                if(categoria==null||categoria.isEmpty()){
                    cat = empOriginal.getCategoria();
                }else{
                    cat = Integer.parseInt(categoria);
                }
                int any=0;
                if(anyos==null||anyos.isEmpty()){
                    any = empOriginal.getAnyos();
                }else{
                    any = Integer.parseInt(anyos);
                }

                emp = new Empleado(nombre, request.getParameter("dni"), sexo, cat, any );
                EmpleadoDAO.modificarPorDni(emp);
                EmpleadoDAO.actualizarSueldo(request.getParameter("dni"));

                request.getRequestDispatcher("views/empleado.jsp").forward(request, response);
                break;

            default:
                doGet(request, response);
                break;
        }
    }

}
