package com.justeat.controller;

import java.io.IOException;
import java.util.List;

import com.justeat.dao.MenuDAO;
import com.justeat.dao.impl.MenuDAOImpl;
import com.justeat.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    MenuDAO menuDAO = new MenuDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("restaurantId");

        if(id == null){

            response.sendRedirect(request.getContextPath()+"/restaurants");
            return;
        }

        int restaurantId = Integer.parseInt(id);

        List<Menu> menuList =
                menuDAO.getMenuByRestaurantId(restaurantId);

        request.setAttribute("menuList", menuList);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/menu.jsp");

        dispatcher.forward(request,response);

    }

}