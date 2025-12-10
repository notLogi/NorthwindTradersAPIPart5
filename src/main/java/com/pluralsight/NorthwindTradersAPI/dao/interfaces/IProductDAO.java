package com.pluralsight.NorthwindTradersAPI.dao.interfaces;

import com.pluralsight.NorthwindTradersAPI.model.Product;

import java.util.List;

public interface IProductDAO {
    List<Product> getAll();

    Product getById(int productId);

    Product insert(Product product);

    void update(Product product, int id);

    void delete(int id);
}
