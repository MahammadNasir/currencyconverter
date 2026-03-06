package com.currencyconverter;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
public class Converter extends HttpServlet{
  protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException{
	  double amt=Double.parseDouble(req.getParameter("amount"));
	  String From=req.getParameter("FromCurrency");
	  String To=req.getParameter("ToCurrency");
	  double us=91.74;
	  double kuw=298.05;
	  if(From.equals(To)) {
		  res.getWriter().println(amt+" "+From+" equals to  "+amt+" "+To);
	  }
	  else if(From.equals("USD")&&To.equals("RS")) {
		  res.getWriter().println(amt+" "+From+" equals to  "+amt*us+" "+To);
	  }
	  else if(From.equals("USD")&&To.equals("KWD")) {
		  res.getWriter().println(amt+" "+From+" equals to  "+(amt*us)/kuw+" "+To);
	  }
	  else if(From.equals("RS")&&To.equals("KWD")) {
		  res.getWriter().println(amt+" "+From+" equals to  "+amt/kuw+" "+To);
	  } 
	  else if(From.equals("RS")&&To.equals("USD")) {
		  res.getWriter().println(amt+" "+From+" equals to  "+amt/us+" "+To);
	  }
	  else if(From.equals("KWD")&&To.equals("USD")) {
		  res.getWriter().println(amt+" "+From+" equals to  "+(amt*kuw)/us+" "+To);
	  }
	  else if(From.equals("KWD")&&To.equals("RS")) {
		  res.getWriter().println(amt+" "+From+" equals to  "+amt*kuw+" "+To);
		  
	  }
  }
}
