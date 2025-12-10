package com.pluralsight.NorthwindTradersAPI.dao.impl;

import com.pluralsight.NorthwindTradersAPI.dao.interfaces.ICategoryDAO;
import com.pluralsight.NorthwindTradersAPI.model.Category;
import com.pluralsight.NorthwindTradersAPI.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class JDBCCategoryDAO implements ICategoryDAO {
    private DataSource dataSource;

    @Autowired
    public JDBCCategoryDAO(DataSource dataSource){
        this.dataSource = dataSource;
    }

    @Override
    public List<Category> getAll(){
        List<Category> categoryList = new ArrayList<>();
        try(Connection connection = dataSource.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM categories");
            ResultSet resultSet = preparedStatement.executeQuery()){
            if(resultSet.next()){
                do{
                    int categoryID = resultSet.getInt("CategoryID");
                    String categoryName = resultSet.getString("CategoryName");
                    categoryList.add(new Category(categoryID, categoryName));
                }
                while(resultSet.next());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return categoryList;
    }

    @Override
    public Category getById(int id){
        try(Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM categories WHERE CategoryID = ?")){
            preparedStatement.setInt(1, id);
            try(ResultSet resultSet = preparedStatement.executeQuery()){
                if(resultSet.next()) {
                    int categoryId = resultSet.getInt("CategoryID");
                    String categoryName = resultSet.getString("CategoryName");
                    return new Category(categoryId, categoryName);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Category insert(Category category){
        try(Connection connection = dataSource.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO categories (CategoryName) VALUES (?)", Statement.RETURN_GENERATED_KEYS)){
            preparedStatement.setString(1, category.getCategoryName());
            int rows = preparedStatement.executeUpdate();
            if(rows == 0) throw new SQLException("Creating a category failed, no rows affected.");
            try(ResultSet resultSet = preparedStatement.getGeneratedKeys()){
                if(resultSet.next()){
                    int generatedId = resultSet.getInt(1);
                    category.setCategoryId(generatedId);
                }
                else{
                    throw new SQLException("Creating category failed, no ID obtained.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return category;
    }

    @Override
    public void update(Category category, int id){
        try(Connection connection = dataSource.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("UPDATE categories SET CategoryName = ? WHERE CategoryID = ?")){
            preparedStatement.setString(1, category.getCategoryName());
            preparedStatement.setInt(2, id);
            preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id){
        try(Connection connection = dataSource.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM categories WHERE CategoryID = ?")){
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
