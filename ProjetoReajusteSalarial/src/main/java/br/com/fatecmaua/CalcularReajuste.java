package br.com.fatecmaua;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class CalcularReajuste
 */
@WebServlet("/CalcularReajuste")
public class CalcularReajuste extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public CalcularReajuste() {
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
		Double salario = Double.parseDouble(request.getParameter("salario_bruto"));
		Double reajuste = new Salario(salario).reajuste(salario);
		Double novoSalario = new Salario(salario).calcularReajuste(salario);
			
		out.print("<html lang=\"pt-br\">"
			+ "<head><title>Reajuste Salarial</title><meta charset=\"UTF-8\"></head>"
			+ "<body><div style=\"text-align: center;\"><b>"
			+ "<h1>Salário Bruto: " + new DecimalFormat("R$#,##0.00").format(salario) +"</h1>"
			+ "<h1>Percentual Aplicado: " + (salario <= 2000 ? "10%" : (salario >= 2000.01 && salario <= 5000) ? "7%" : "5%") +  "</h1>"
			+ "<h1>Reajuste: " + new DecimalFormat("R$#,##0.00").format(reajuste) + "</h1>"
			+ "<h1>Novo Salário: "+ new DecimalFormat("R$#,##0.00").format(novoSalario) + "</div>"
			+ "</body></html>"); 
	}

}
