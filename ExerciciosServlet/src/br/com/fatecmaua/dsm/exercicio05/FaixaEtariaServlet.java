package br.com.fatecmaua.dsm.exercicio05;
import java.io.PrintWriter;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class FaixaEtariaServlet
 */
@WebServlet("/FaixaEtariaServlet")
public class FaixaEtariaServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public FaixaEtariaServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // 1. Recebe a idade informada na tela
        int idade = Integer.parseInt(request.getParameter("idade"));

        // 2. Instancia o objeto Pessoa (POO)
        Pessoa pessoa = new Pessoa(idade);

        // 3. Imprime a resposta
        out.println("<html><body>");
        out.println("<h2>Resultado da Classificação</h2>");
        out.println("<p><b>Idade informada:</b> " + pessoa.getIdade() + " anos</p>");
        out.println("<p><b>Classificação:</b> " + pessoa.getClassificacaoFaixaEtaria() + "</p>");
        out.println("<br><a href='faixa_etaria.html'>Voltar</a>");
        out.println("</body></html>");
    }
}
