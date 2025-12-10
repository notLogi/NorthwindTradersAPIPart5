package com.pluralsight.NorthwindTradersAPI.dao.interfaces;


import com.pluralsight.NorthwindTradersAPI.model.Category;

import java.util.List;

public interface ICategoryDAO {

    List<Category> getAll();

    Category getById(int id);

    Category insert(Category category);

    void update(Category category, int id);

    void delete(int id);

}
