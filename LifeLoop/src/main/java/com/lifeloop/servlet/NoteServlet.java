package com.lifeloop.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.lifeloop.connection.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/NoteServlet")
public class NoteServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String note = request.getParameter("note");

        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO notes(note) VALUES(?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, note);

            ps.executeUpdate();

            out.println("Note saved successfully in MySQL!");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            out.println("Error saving note!");
        }
    }

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM notes";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            PrintWriter out = response.getWriter();

            while (rs.next()) {
                out.println(rs.getString("note"));
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}