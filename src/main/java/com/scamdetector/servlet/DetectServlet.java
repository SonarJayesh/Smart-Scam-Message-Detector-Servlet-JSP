package com.scamdetector.servlet;

import com.scamdetector.model.Analyzer;
import com.scamdetector.dao.DBConnection;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class DetectServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String message = request.getParameter("message");

        int score = Analyzer.calculateScore(message);
        String result = Analyzer.getResult(score);

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO messages(message, score, result) VALUES (?, ?, ?)"
            );

            ps.setString(1, message);
            ps.setInt(2, score);
            ps.setString(3, result);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("score", score);
        request.setAttribute("result", result);

        RequestDispatcher rd = request.getRequestDispatcher("result.jsp");
        rd.forward(request, response);
    }
}