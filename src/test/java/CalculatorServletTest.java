import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import static org.assertj.core.api.Assertions.assertThat;

import org.mockito.junit.jupiter.MockitoExtension;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CalculatorServletTest {
    @Mock
    private HttpServletResponse response;
    @Mock
    private HttpServletRequest request;
    @Mock
    private Calculator calculator;
    @InjectMocks
    private CalculatorServlet calculatorServlet;

    @Test
    void doGetTest() throws IOException, ServletException {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);

        when(response.getWriter()).thenReturn(printWriter);

        calculatorServlet.doGet(request, response);

        assertThat(stringWriter.toString()).contains("<h2>Hello from my servlet</h2>");
        verify(response).setContentType("text/html");
    }

    @Test
    void doPostTest() throws IOException {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);

        when(calculator.findResult("add", "5", "3")).thenReturn(8.0);
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getParameter("option")).thenReturn("add");
        when(request.getParameter("firstnumber")).thenReturn("5");
        when(request.getParameter("secondnumber")).thenReturn("3");

        calculatorServlet.doPost(request, response);

        assertThat(stringWriter.toString())
                .contains("numbers: 5; 3")
                .contains("Option: add")
                .contains("Result: 8");
        verify(calculator).findResult("add", "5", "3");
    }

    @Test
    void shouldRoundResult() throws IOException {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);

        when(response.getWriter()).thenReturn(printWriter);
        when(request.getParameter("option")).thenReturn("divide");
        when(request.getParameter("firstnumber")).thenReturn("10");
        when(request.getParameter("secondnumber")).thenReturn("7");
        when(calculator.findResult("divide", "10", "7")).thenReturn(1.428571);

        calculatorServlet.doPost(request, response);

        assertThat(stringWriter.toString()).contains("Result: 1,43");
    }
}
