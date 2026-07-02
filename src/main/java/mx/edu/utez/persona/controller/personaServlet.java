package mx.edu.utez.persona.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mx.edu.utez.persona.model.dao.personaDao;
import mx.edu.utez.persona.model.persona;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "personaServlet", value = "/persona")
public class personaServlet extends HttpServlet {

    private  final personaDao personaDao = new personaDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<persona> lista = personaDao.getAll();
        request.setAttribute("listapersonas", lista);
        request.getRequestDispatcher("gestion-personas.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            String nombre = request.getParameter("nombre");
            String apellido = request.getParameter("apellido");
            int edad = Integer.parseInt(request.getParameter("edad"));
            String matricula = request.getParameter("matricula");
            String correo = request.getParameter("correo");
            String sexo = request.getParameter("sexo");

            persona nuevapersona = new persona();
            nuevapersona.setNombre(nombre);
            nuevapersona.setApellidos(apellido);
            nuevapersona.setEdad(edad);
            nuevapersona.setMatricula(matricula);
            nuevapersona.setCorreoElectronico(correo);
            nuevapersona.setSexo(sexo);

            personaDao.create(nuevapersona);
        } catch (NumberFormatException e) {
            System.err.println("Error al transformar datos numéricos en el registro: " + e.getMessage());
            e.printStackTrace();
        }

        response.sendRedirect("persona");
    }
}
