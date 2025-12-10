package com.pluralsight.NorthwindTradersAPI.controllers;

import com.pluralsight.NorthwindTradersAPI.dao.interfaces.IProductDAO;
import com.pluralsight.NorthwindTradersAPI.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.ArrayList;

@RestController
public class ProductsController {
    private final IProductDAO productDAO;

    @Autowired
    public ProductsController(IProductDAO productDAO){
        this.productDAO = productDAO;
    }

    @RequestMapping(path = "/product", method = RequestMethod.GET)
    public List<Product> getProductList(){
       return productDAO.getAll();
    }

    @RequestMapping(path = "/product/{productId}", method = RequestMethod.GET)
    public Product getProductByID(@PathVariable int productId) {
        return productDAO.getById(productId);
    }

    @RequestMapping(path = "/product", method = RequestMethod.POST)
    @ResponseStatus(value = HttpStatus.CREATED)
    public Product addProduct(@RequestBody Product product) {
        return productDAO.insert(product);
    }

    @RequestMapping(path = "/product/{productId}", method = RequestMethod.PUT)
    public void updateProduct(@RequestBody Product product, @PathVariable Integer productId){
        productDAO.update(product, productId);
    }

    @RequestMapping(path="/product/{id}",method=RequestMethod.DELETE)
    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public void deleteProduct (@PathVariable int id)
    {
        productDAO.delete(id);
    }
}
