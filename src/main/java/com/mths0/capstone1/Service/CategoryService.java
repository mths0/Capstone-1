package com.mths0.capstone1.Service;

import com.mths0.capstone1.Model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CategoryService {

    private ArrayList<Category> categories = new ArrayList<>();


    public ArrayList<Category> getCategories() {
        return categories;
    }

    public void addCategory(Category category) {
        categories.add(category);
    }

    public boolean updateCategory(String id, Category updatedCategory) {
        for (Category category : categories) {
            if (category.getId().equals(id)) {
                categories.set(categories.indexOf(category), updatedCategory);
                return true;
            }
        }
        return false;
    }

    public boolean deleteCategory(String id) {
        for (Category category : categories) {
            if (category.getId().equals(id)) {
                categories.remove(category);
                return true;
            }
        }
        return false;
    }

    public Category getCategoryById(String id) {
        for (Category category : categories) {
            if (category.getId().equals(id)) {
                return category;
            }
        }
        return null;
    }

    public Category getCategoryByTitle(String title) {
        for (Category category : categories) {
            if (category.getName().equalsIgnoreCase(title)) {
                return category;
            }
        }
        return null;
    }


}
