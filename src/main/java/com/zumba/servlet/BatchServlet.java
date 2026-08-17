package com.zumba.servlet;
import com.zumba.dao.BatchDAO;import com.zumba.model.Batch;import jakarta.servlet.*;import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import java.io.*;
@WebServlet("/batches") public class BatchServlet extends HttpServlet{
 BatchDAO dao=new BatchDAO();
 protected void doGet(HttpServletRequest q,HttpServletResponse r)throws ServletException,IOException{try{q.setAttribute("batches",dao.findAll());q.getRequestDispatcher("/batches.jsp").forward(q,r);}catch(Exception e){throw new ServletException(e);}}
 protected void doPost(HttpServletRequest q,HttpServletResponse r)throws IOException{try{String a=q.getParameter("action");if("delete".equals(a))dao.delete(Integer.parseInt(q.getParameter("id")));else{Batch b=new Batch(0,q.getParameter("name"),q.getParameter("timing"),Integer.parseInt(q.getParameter("capacity")));if("update".equals(a)){b.setId(Integer.parseInt(q.getParameter("id")));dao.update(b);}else dao.save(b);}r.sendRedirect("batches");}catch(Exception e){throw new IOException(e);}}
}