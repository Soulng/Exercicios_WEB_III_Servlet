package br.com.fatecmaua.dsm.exercicio04;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class DescontoServlet
 */
@WebServlet("/DescontoServlet")
public class DescontoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DescontoServlet() {
        super();
        // TODO Auto-generated constructor stub
    }


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        double valor = Double.parseDouble(request.getParameter("valor"));
        String tipoPagamento = request.getParameter("pagamento");
       
        Pagamento pagamento;

        if ("PIX".equalsIgnoreCase(tipoPagamento)) {
            pagamento = new Pix(valor);
        } else if ("DEBITO".equalsIgnoreCase(tipoPagamento)) {
            pagamento = new Debito(valor);
        } else {
            pagamento = new Credito(valor);
        }

        out.println("<html><body>");
        out.println("<h2>Resumo do Pagamento</h2>");
        out.println("<p><b>Forma Escolhida:</b> " + pagamento.getNomeForma() + "</p>");
        out.println("<p><b>Valor Original:</b> R$ " + String.format("%.2f", pagamento.getValorOriginal()) + "</p>");
        out.println("<p><b>Valor Final:</b> R$ " + String.format("%.2f", pagamento.calcularValorFinal()) + "</p>");
        out.println("<br><a href='desconto.html'>Voltar</a>");
        out.println("</body></html>");
    }
}
