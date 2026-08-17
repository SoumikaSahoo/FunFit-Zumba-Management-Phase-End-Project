package com.zumba.servlet;
import com.zumba.dao.*;import jakarta.servlet.*;import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import java.io.*;
@WebServlet("/query") public class QueryServlet extends HttpServlet{
 protected void doGet(HttpServletRequest q,HttpServletResponse r)throws ServletException,IOException{try{q.setAttribute("batches",new BatchDAO().findAll());String id=q.getParameter("batchId");if(id!=null&&!id.isBlank())q.setAttribute("results",new ParticipantDAO().findByBatch(Integer.parseInt(id)));q.getRequestDispatcher("/query.jsp").forward(q,r);}catch(Exception e){throw new ServletException(e);}}
}