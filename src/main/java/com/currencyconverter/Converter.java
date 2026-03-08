package com.currencyconverter;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Converter extends HttpServlet {

 protected void doGet(HttpServletRequest req, HttpServletResponse res) 
         throws ServletException, IOException {

     double amt = Double.parseDouble(req.getParameter("amount"));
     String From = req.getParameter("FromCurrency");
     String To = req.getParameter("ToCurrency");

     double us = 91.74;
     double kuw = 298.05;

     double result = 0;

     if(From.equals(To)) {
         result = amt;
     }
     else if(From.equals("USD") && To.equals("RS")) {
         result = amt * us;
     }
     else if(From.equals("USD") && To.equals("KWD")) {
         result = (amt * us) / kuw;
     }
     else if(From.equals("RS") && To.equals("KWD")) {
         result = amt / kuw;
     }
     else if(From.equals("RS") && To.equals("USD")) {
         result = amt / us;
     }
     else if(From.equals("KWD") && To.equals("USD")) {
         result = (amt * kuw) / us;
     }
     else if(From.equals("KWD") && To.equals("RS")) {
         result = amt * kuw;
     }

     // send values to JSP
     req.setAttribute("amount", amt);
     req.setAttribute("from", From);
     req.setAttribute("to", To);
     req.setAttribute("result", result);

     // forward to result.jsp
     RequestDispatcher rd = req.getRequestDispatcher("result.jsp");
     rd.forward(req, res);
 }
}
