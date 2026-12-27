package com.mths0.capstone1.Service;

import com.mths0.capstone1.Model.Category;
import com.mths0.capstone1.Model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final CategoryService categoryService;
    private ArrayList<Product> products = new ArrayList<>();


    public ArrayList<Product> getProducts() {
        return products;
    }

    /*
     * true  => product was added
     * false => category was not found
     * */
    public boolean createProduct(Product product) {
        Category category = categoryService.getCategoryById(product.getCategoryId());
        if (category != null) {
            products.add(product);
            return true;
        }
        return false;
    }

    /*
     *  1 => product was updated successfully
     * -1 => product was not found
     * -2 => category does not exist
     * */
    public int updateProduct(String id, Product updatedProduct) {
        Category category = categoryService.getCategoryById(updatedProduct.getCategoryId());

        for (Product product : products) {
            if (product.getId().equals(id)) {
                if (category == null) {
                    return -2;
                }
                products.set(products.indexOf(product), updatedProduct);
                return 1;
            }
        }
        return -1;
    }

    public boolean deleteProduct(String id) {
        for (Product product : products) {
            if (product.getId().equals(id)) {
                products.remove(product);
                return true;
            }
        }
        return false;
    }

    public Product getProductById(String id) {
        for (Product product : products) {
            if (product.getId().equals(id)) {
                return product;
            }
        }
        return null;
    }




}
