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
            product.setNumberOfSells(0);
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
                updatedProduct.setNumberOfSells(product.getNumberOfSells());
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

    public ArrayList<Product> getProductsByCategory(String categoryId) {
        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {
            if (product.getCategoryId().equals(categoryId)) {
                result.add(product);
            }
        }
        return result;
    }

    /*
     * null => category does not exist
     * empty => there are no match
     * result => result
     * */
    public ArrayList<Product> getProductsByCategoryTitle(String title) {
        Category category = categoryService.getCategoryByTitle(title);
        ArrayList<Product> result = new ArrayList<>();
        if (category == null) {
            return null;
        }

        for (Product product : products) {
            if (product.getCategoryId().equals(category.getId())) {
                result.add(product);
            }
        }
        return result;
    }

    /*
     * null => category does not exist or price is invalid
     * empty => there are no match
     * result => result
     * */
    public ArrayList<Product> getProductsByCategoryTitleAndPriceRange(String title, double price) {
        Category category = categoryService.getCategoryByTitle(title);
        ArrayList<Product> result = new ArrayList<>();
        if (category == null || price <= 0) {
            return null;
        }

        for (Product product : products) {
            if (product.getCategoryId().equals(category.getId()) && product.getPrice() <= price) {
                result.add(product);
            }
        }
        return result;
    }

    public Product getLowestPriceProduct() {
        if (products.isEmpty()) {
            return null;
        }
        Product cheapest = products.get(0);
        for (Product product : products) {
            if (product.getPrice() < cheapest.getPrice()) {
                cheapest = product;
            }
        }
        return cheapest;
    }

    public Product getHighestPriceProduct() {
        if (products.isEmpty()) {
            return null;
        }
        Product highestPricedProduct = products.get(0);
        for (Product product : products) {
            if (product.getPrice() > highestPricedProduct.getPrice()) {
                highestPricedProduct = product;
            }
        }
        return highestPricedProduct;
    }

    public ArrayList<Product> getProductsByPriceRange(double highestPrice) {

        if (highestPrice <= 0) {
            return null;
        }

        ArrayList<Product> result = new ArrayList<>();
        for (Product product : products) {
            if (product.getPrice() <= highestPrice) {
                result.add(product);
            }
        }
        return result;
    }

    public ArrayList<Product> getTopProducts(int numberOfProducts) {
        ArrayList<Product> sortedProducts = this.sortProducts(products);

        if (sortedProducts == null) {
            return null;
        }
        ArrayList<Product> result = new ArrayList<>();

        if (numberOfProducts > sortedProducts.size()) {
            return sortedProducts;
        }

        for (int i = 0; i < numberOfProducts; i++) {
            result.add(sortedProducts.get(i));
        }
        return result;
    }

    public void increaseNumberOfSales(Product product, int quantity) {
        product.setNumberOfSells(product.getNumberOfSells() + quantity);
    }

    private ArrayList<Product> sortProducts(ArrayList<Product> array) {
        if (array.isEmpty()) {
            return null;
        }
        ArrayList<Product> result = new ArrayList<>();
        for (Product product : array) {
            int insertIndex = result.size();
            for (int j = 0; j < result.size(); j++) {
                if (product.getNumberOfSells() > result.get(j).getNumberOfSells()) {
                    insertIndex = j;
                    break;
                }
            }
            result.add(insertIndex, product);
        }
        return result;
    }


}
