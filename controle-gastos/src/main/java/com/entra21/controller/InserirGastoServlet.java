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

@WebServlet("/inserirGasto")
public class InserirGastoServlet extends HttpServlet {

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession();
        if (session == null || session.getAttribute("usuariologado") == null) {
            response.sendRedirect("login.jsp");

        }

        Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");

        // Pague as informações digitadas pelo usuario no inserir gasto.jsp
        String descricao = request.getParameter("descricao");
        double valor = Double.parseDouble(request.getParameter("valor"));
        LocalDate data = LocalDate.parse(request.getParameter("data"));
        String categoria = request.getParameter("categoria");
        int uId = usuario.getId();

        // Transformar as informações digitas em um novo objeto do tipo Gasto
        Gasto novoGasto = new Gasto(uId, descricao, valor, data, categoria);

        // Criem uma instância do GastoDao
        GastoDao dao = new GastoDao();

        // Chamar o método inserirGasto passando o objeto novoGasto
        boolean inserirGasto = dao.inserirGasto(novoGasto);

        // Redirecionar o usuario para painel
        if (inserirGasto) {
            response.sendRedirect("painel");

        } else {
            request.setAttribute("mensagemErro", "Ocorreu um erro");
            request.getRequestDispatcher("Inserir-gasto.jsp").forward(request, response);

        }
    }

}