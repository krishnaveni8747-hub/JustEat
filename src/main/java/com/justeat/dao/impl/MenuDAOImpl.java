package com.justeat.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.justeat.DBUtil.DBConnection;
import com.justeat.dao.MenuDAO;
import com.justeat.model.Menu;

/*
 * ==========================================================
 * Class Name : MenuDAOImpl
 * Purpose    : Implements all database operations of Menu
 * ==========================================================
 */
public class MenuDAOImpl implements MenuDAO {
    // ----------------------------------------------------
    // Add New Menu Item
    // ----------------------------------------------------
    @Override
    public int addMenu(Menu menu) {

        String query = "INSERT INTO menu(restaurant_id,item_name,description,category,price,image_url,is_available) VALUES(?,?,?,?,?,?,?)";

        int result = 0;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            preparedStatement.setInt(1, menu.getRestaurantId());
            preparedStatement.setString(2, menu.getItemName());
            preparedStatement.setString(3, menu.getDescription());
            preparedStatement.setString(4, menu.getCategory());
            preparedStatement.setDouble(5, menu.getPrice());
            preparedStatement.setString(6, menu.getImageUrl());
            preparedStatement.setBoolean(7, menu.isAvailable());

            result = preparedStatement.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return result;
    }
    // ----------------------------------------------------
    // Get Menu Item By ID
    // ----------------------------------------------------
    @Override
    public Menu getMenuById(int menuId) {

        String query = "SELECT menu_id,restaurant_id,item_name,description,category,price,image_url,is_available FROM menu WHERE menu_id=?";

        Menu menu = null;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            preparedStatement.setInt(1, menuId);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                menu = new Menu();

                menu.setMenuId(resultSet.getInt("menu_id"));
                menu.setRestaurantId(resultSet.getInt("restaurant_id"));
                menu.setItemName(resultSet.getString("item_name"));
                menu.setDescription(resultSet.getString("description"));
                menu.setCategory(resultSet.getString("category"));
                menu.setPrice(resultSet.getDouble("price"));
                menu.setImageUrl(resultSet.getString("image_url"));
                menu.setAvailable(resultSet.getBoolean("is_available"));
            }

            resultSet.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return menu;
    }
    // ----------------------------------------------------
    // Get Menu By Restaurant ID
    // ----------------------------------------------------
    @Override
    public List<Menu> getMenuByRestaurantId(int restaurantId) {

        String query = "SELECT menu_id,restaurant_id,item_name,description,category,price,image_url,is_available FROM menu WHERE restaurant_id=?";

        List<Menu> menuList = new ArrayList<>();

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            preparedStatement.setInt(1, restaurantId);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                Menu menu = new Menu();

                menu.setMenuId(resultSet.getInt("menu_id"));
                menu.setRestaurantId(resultSet.getInt("restaurant_id"));
                menu.setItemName(resultSet.getString("item_name"));
                menu.setDescription(resultSet.getString("description"));
                menu.setCategory(resultSet.getString("category"));
                menu.setPrice(resultSet.getDouble("price"));
                menu.setImageUrl(resultSet.getString("image_url"));
                menu.setAvailable(resultSet.getBoolean("is_available"));

                menuList.add(menu);
            }

            resultSet.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return menuList;
    }
    // ----------------------------------------------------
    // Get All Menu Items
    // ----------------------------------------------------
    @Override
    public List<Menu> getAllMenus() {

        String query = "SELECT menu_id,restaurant_id,item_name,description,category,price,image_url,is_available FROM menu";

        List<Menu> menuList = new ArrayList<>();

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                Menu menu = new Menu();

                menu.setMenuId(resultSet.getInt("menu_id"));
                menu.setRestaurantId(resultSet.getInt("restaurant_id"));
                menu.setItemName(resultSet.getString("item_name"));
                menu.setDescription(resultSet.getString("description"));
                menu.setCategory(resultSet.getString("category"));
                menu.setPrice(resultSet.getDouble("price"));
                menu.setImageUrl(resultSet.getString("image_url"));
                menu.setAvailable(resultSet.getBoolean("is_available"));

                menuList.add(menu);
            }

            resultSet.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return menuList;
    }
    // ----------------------------------------------------
    // Update Menu Item
    // ----------------------------------------------------
    @Override
    public int updateMenu(Menu menu) {

        String query = "UPDATE menu SET restaurant_id=?, item_name=?, description=?, category=?, price=?, image_url=?, is_available=? WHERE menu_id=?";

        int result = 0;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            preparedStatement.setInt(1, menu.getRestaurantId());
            preparedStatement.setString(2, menu.getItemName());
            preparedStatement.setString(3, menu.getDescription());
            preparedStatement.setString(4, menu.getCategory());
            preparedStatement.setDouble(5, menu.getPrice());
            preparedStatement.setString(6, menu.getImageUrl());
            preparedStatement.setBoolean(7, menu.isAvailable());
            preparedStatement.setInt(8, menu.getMenuId());

            result = preparedStatement.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return result;
    }
    // ----------------------------------------------------
    // Delete Menu Item
    // ----------------------------------------------------
    @Override
    public int deleteMenu(int menuId) {

        String query = "DELETE FROM menu WHERE menu_id=?";

        int result = 0;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            preparedStatement.setInt(1, menuId);

            result = preparedStatement.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return result;
    }

}

	
