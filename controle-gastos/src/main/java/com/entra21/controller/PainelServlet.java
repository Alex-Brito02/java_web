package com.entra21.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.LocalDate;

import com.entra21.db.GastoDao;
import com.entra21.db.UsuarioDAO;
import com.entra21.model.Gasto;
import com.entra21.model.Usuario;

@WebServlet("/painel")
public class PainelServlet extends HttpServlet {

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession();
        if (session == null || session.getAttribute("usuariologado") == null) {
            response.sendRedirect("login.jsp");

        }

        Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");

        GastoDao dao = new GastoDAO();
        ArrayList<Gasto> listaGastos = dao.listarGastosDoUsuario(usuario.getId());
        
        request.setAttribute("listaGasto", listaGastos
            request.setAttribute("nomeUsuario", usuario.getNome());

            request.get
        );

  
    }


}