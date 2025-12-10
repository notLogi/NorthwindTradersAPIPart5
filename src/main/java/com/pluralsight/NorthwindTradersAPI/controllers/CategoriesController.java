package com.pluralsight.NorthwindTradersAPI.controllers;

import com.pluralsight.NorthwindTradersAPI.dao.interfaces.ICategoryDAO;
import com.pluralsight.NorthwindTradersAPI.model.Category;
import com.pluralsight.NorthwindTradersAPI.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CategoriesController {
   private final ICategoryDAO categoryDAO;

    @Autowired
    public CategoriesController(ICategoryDAO categoryDAO){
        this.categoryDAO = categoryDAO;
    }

    @RequestMapping(path = "/category", method = RequestMethod.GET)
    public List<Category> getCategoryList(){
       return categoryDAO.getAll();
    }

    @RequestMapping(path = "/category/{categoryId}", method = RequestMethod.GET)
    public Category getCategoryByID(@PathVariable int categoryId){
        return categoryDAO.getById(categoryId);
    }

    @RequestMapping(path = "/category", method = RequestMethod.POST)
    @ResponseStatus(value = HttpStatus.CREATED)
    public Category addCategory(@RequestBody Category category) {
        return categoryDAO.insert(category);
    }

    @RequestMapping(path = "/category/{categoryId}", method = RequestMethod.PUT)
    public void updateProduct(@RequestBody Category category, @PathVariable Integer categoryId){
        categoryDAO.update(category, categoryId);
    }

    @RequestMapping(path="/category/{id}",method=RequestMethod.DELETE)
    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public void deleteEmployee (@PathVariable int id)
    {
        categoryDAO.delete(id);
    }

}
