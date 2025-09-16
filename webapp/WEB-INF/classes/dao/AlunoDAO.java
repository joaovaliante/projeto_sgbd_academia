package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import model.Aluno;

public class AlunoDAO {
    private static final String URL = "jdbc:mysql://db:3306/academia";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public void salvar(Aluno aluno) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            String sql = "INSERT INTO alunos (nome, cpf, email, telefone, plano, data_matricula, ativo) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getCpf());
            stmt.setString(3, aluno.getEmail());
            stmt.setString(4, aluno.getTelefone());
            stmt.setString(5, aluno.getPlano());
            stmt.setString(6, aluno.getDataMatricula());
            stmt.setBoolean(7, aluno.isAtivo());
            stmt.executeUpdate();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
