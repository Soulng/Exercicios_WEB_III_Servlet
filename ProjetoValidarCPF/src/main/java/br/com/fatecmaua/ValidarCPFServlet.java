package br.com.fatecmaua;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class ValidarCPFServlet
 */
@WebServlet("/ValidarCPFServlet")
public class ValidarCPFServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ValidarCPFServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		String cpfDigitado = request.getParameter("cpf");
		
		
		 out.print("<html lang=\"pt-br\">"
				+ "<head><meta charset=\"UTF-8\"></head>"
				+ "<body><div style=\"text-align: center;\"><b>"
				+ "<h1>O CPF " + cpfDigitado + " é " + new CPF(request.getParameter("cpf")).validacao(cpfDigitado) + "</h1></div>"
				+ "</body></html>"); 
	}

}
