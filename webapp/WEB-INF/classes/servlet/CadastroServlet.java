package servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import model.Aluno;
import dao.AlunoDAO;

public class CadastroServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Aluno aluno = new Aluno();
        aluno.setNome(request.getParameter("nome"));
        aluno.setCpf(request.getParameter("cpf"));
        aluno.setEmail(request.getParameter("email"));
        aluno.setTelefone(request.getParameter("telefone"));
        aluno.setPlano(request.getParameter("plano"));
        aluno.setDataMatricula(request.getParameter("data_matricula"));
        aluno.setAtivo(request.getParameter("ativo") != null);

        AlunoDAO dao = new AlunoDAO();
        dao.salvar(aluno);

        response.sendRedirect("cadastrar.html");
    }
}
