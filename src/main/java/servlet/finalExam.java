package servlet;
// Written by David Gonzalez, April 2020
// Modified by Jeff Offutt
// Built to deploy in github with Heroku

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.FileNotFoundException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.annotation.WebServlet;

import javax.script.ScriptEngineManager;
import javax.script.ScriptEngine;
import javax.script.ScriptException;

@WebServlet(name = "FinalExam", urlPatterns = {"/final"})
public class finalExam extends HttpServlet {
    static enum Data {P, OPER, Q, EVALUATIONSTRING};
    static String RESOURCE_FILE = "expressions.txt";
    static final String VALUE_SEPARATOR = ";";

    static String OperationEval = "Evaluate";

    static String Domain = "";
    static String Path = "/";
    static String Servlet = "final";


    // Other strings.

    /**
     * ****************************************************
     * Overrides HttpServlet's doPost().
     * Converts the values in the form, performs the operation
     * indicated by the submit button, and sends the results
     * back to the client.
     * ********************************************************
     */
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
//        String p = request.getParameter(Data.P.name());
//        String oper = request.getParameter(Data.OPER.name());
//        String q = request.getParameter(Data.Q.name()); //added for exercise
        String evaluationString = request.getParameter(Data.EVALUATIONSTRING.name()); //added for exercise

        String error = "";
//        boolean pBool;
//        boolean qBool;
//        if (p == null) {
//            error += "<li>P is required.<li>";
//            p = "";
//        } else if (oper == null) {
//            error += "<li>Operation is required.<li>";
//            q = "";
//        } else if (q == null) {
//            error += "<li>Q is required.<li>";
//            q = "";
//        }

        try {
//            if (p.toLowerCase() == "true" || p.toLowerCase() == "false") {
//                error += "<li>P must be either true or false.</li>";
//                p = "";
//            } else if (q.toLowerCase() == "true" || q.toLowerCase() == "false") {
//                error += "<li>Q must be either true or false.</li>";
//                q = "";
//            }
//            pBool = Boolean.parseBoolean(p);
//            qBool = Boolean.parseBoolean(q);
        } catch (Exception e) {
            error += "<li>p and q must be either true or false.</li>";
            evaluationString = "";
        }

//        //added in for exercise
//        if (oper == null) {
//            error += "<li>Operation is required.<li>";
//            oper = "";
//        }
        //~~~~~~

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        if (error.length() == 0) {
            PrintWriter entriesPrintWriter = new PrintWriter(new FileWriter(RESOURCE_FILE, true), true);
            entriesPrintWriter.println(evaluationString);
            entriesPrintWriter.close();
            String[] allValues = evaluationString.split("-");
            Integer[] truthValues = new Integer[allValues.length / 2 + 1];
            out.println(" <table>");
            out.println("  <tr>");
            for(int x = 1; x < allValues.length; x += 2) {
                if(allValues[x].toLowerCase().equals("xor")) {
                    allValues[x] = "^";
                }
            }
            for(int x = 0; x < allValues.length; x += 2) {
                allValues[x] = allValues[x].replace("(","");
                allValues[x] = allValues[x].replace(")","");
                out.println("   <th>" + allValues[x] + "</th>");
            }
            out.println("<th> Evaluated </th>");
            out.println("  </tr>");
            printTruthTable(out, allValues.length / 2 + 1, 0, truthValues, allValues);
            out.println("</table>");
            PrintHead(out);
            PrintResponseBody(out, RESOURCE_FILE);
            PrintTail(out);
        } else {
            PrintHead(out);
            PrintBody(out, evaluationString, error);
            PrintTail(out);
        }
    }

    /**
     * ****************************************************
     * Overrides HttpServlet's doGet().
     * Prints an HTML page with a blank form.
     * ********************************************************
     */
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        PrintHead(out);
        PrintBody(out, "", "");
        PrintTail(out);
    }

    /**
     * ****************************************************
     * Prints the <head> of the HTML page, no <body>.
     * ********************************************************
     */
    private void PrintHead(PrintWriter out) {
        out.println("<html>");
        out.println("");
        out.println("<head>");
        out.println("<title>File Persistence Example</title>");
        // Put the focus in the name field
//        out.println("<script>");
//        out.println("  function setFocus(){");
//        out.println("    document.finalExamForm.entireString.focus();");
//        out.println("  }");
//        out.println("</script>");
        out.println("</head>");
        out.println("");
    }

    /**
     * ****************************************************
     * Prints the <BODY> of the HTML page
     * ********************************************************
     */
    private void PrintBody(PrintWriter out, String evaluationString, String error) {
//        out.println("<body onLoad=\"setFocus()\">");
        out.println("<p>");
        out.println("Please surround logical operators with - (like a-||-b). Also, the symbols must be used, not the words for evaluation to properly work. It works with xor, ^ (xor), &&, ||, &, |, (, ).");
        out.println("</p>");

        if (error != null && error.length() > 0) {
            out.println("<p style=\"color:red;\">Please correct the following and resubmit.</p>");
            out.println("<ol>");
            out.println(error);
            out.println("</ol>");
        }

        out.print("<form name=\"finalExamForm\" method=\"post\"");
        out.println(" action=\"" + Domain + Path + Servlet + "\">");
        out.println("");
        out.println(" <table>");
        out.println("  <tr>");
//        out.println("   <td>P:</td>");
//        out.println("   <td><input type=\"text\" name=\"" + Data.P.name()
//                + "\" value=\"" + p + "\" required></td>");
//        out.println("  </tr>");
//        out.println("  <tr>");
//        out.println("   <td>Operation:</td>");
//        out.println("   <td><input type=\"text\"  name=\"" + Data.OPER.name()
//                + "\" oninput=\"this.value=this.value.replace(/[^&|\\|]/g,'');\" value=\""
//                + oper + "\" size=3 required></td>");
//        out.println("  </tr>");
//
//        out.println("  <tr>"); //added in for exercise
//        out.println("   <td>Q:</td>");
//        out.println("   <td><input type=\"text\" name=\"" + Data.Q.name()
//                + "\" value=\"" + q + "\" required></td>");
        out.println("   <td>Evaluation String:</td>");
        out.println("   <td><input type=\"text\" name=\"" + Data.EVALUATIONSTRING.name()
                + "\" value=\"" + evaluationString + "\" size=10 required></td>");
        out.println("  </tr>"); //~~~~~

        out.println(" </table>");
        out.println(" <br>");
        out.println(" <br>");
        out.println(" <input type=\"submit\" value=\"" + OperationEval
                + "\" name=\"Operation\">");
        out.println(" <input type=\"reset\" value=\"Reset\" name=\"reset\">");
        out.println("</form>");
        out.println("");
        out.println("</body>");
    }

    /**
     * ****************************************************
     * Prints the <BODY> of the HTML page
     * ********************************************************
     */
    private void PrintResponseBody(PrintWriter out, String resourcePath) {
//        out.println("<body onLoad=\"setFocus()\">");
        out.println("<p>");
        out.println("</p>");
        out.println("");
        out.println(" <table>");

        try {
            out.println("  <tr>");
//            out.println("   <th>P</th>");
//            out.println("   <th>Operation</th>");
//            out.println("   <th>Q</th>"); //added in for exercise
            out.println("   <th>Entire String</th>");
            out.println("  </tr>");
            File file = new File(resourcePath);
            if (!file.exists()) {
                out.println("  <tr>");
                out.println("   <td>No entries persisted yet.</td>");
                out.println("  </tr>");
                return;
            }

            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String[] entry = line.split(VALUE_SEPARATOR);
                out.println("  <tr>");
                for (String value : entry) {
                    out.println("   <td>" + value + "</td>");
                }
                out.println("  </tr>");
            }
            bufferedReader.close();
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        out.println(" </table>");
        out.println("");
        out.println("<a href=\"https://swe432finaltomcat.herokuapp.com/final\">Return</a>");
        out.println("</body>");
    }

    /**
     * ****************************************************
     * Prints the bottom of the HTML page.
     * ********************************************************
     */
    private void PrintTail(PrintWriter out) {
        out.println("");
        out.println("</html>");
    }

    private void printTruthTable(PrintWriter out, Integer N, Integer index, Integer truthVals[], String allValues[]) {
        int i = 0;
        if (index == N) {
            out.println("<tr>");
            for (i = 0; i < N; i++) {
                out.println("<td> " + truthVals[i] + "</td>");
            }

            String s = "";
            for(int x = 0; x < allValues.length; x += 2) {
                allValues[x] = "" + truthVals[x / 2];
            }

            for(int x = 0; x < allValues.length; x++) {
                s = s + allValues[x];
            }
            ScriptEngineManager sem = new ScriptEngineManager();
            ScriptEngine se = sem.getEngineByName("JavaScript");

            try {
                out.println("<td> " + se.eval(s) + "</td>");
            } catch (ScriptException e) {
                out.println("<td> Error Evaluating </td> ");
                e.printStackTrace();
            }
            out.println("</tr>");
        } else {
            for (i = 0; i < 2; i++) {
                truthVals[index] = i;
                printTruthTable(out, N, index + 1, truthVals, allValues);
            }
        }
    }
}
