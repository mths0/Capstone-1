package com.mths0.capstone1.Service;

import com.mths0.capstone1.Model.Merchant;
import com.mths0.capstone1.Model.MerchantStock;
import com.mths0.capstone1.Model.Product;
import com.mths0.capstone1.Model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class MerchantStockService {

    private final MerchantService merchantService;
    private final ProductService productService;
    private final UserService userService;

    private ArrayList<MerchantStock> merchantStocks = new ArrayList<>();


    public ArrayList<MerchantStock> getMerchantStocks() {
        return merchantStocks;
    }

    /*
     *  1 => MerchantStocks was created successfully
     * -1 => Merchant id does not exist
     * -2 => Product id does not exist
     *
     * */
    public int createMerchantStock(MerchantStock merchantStock) {
        Merchant merchant = merchantService.getMerchantById(merchantStock.getMerchantId());
        Product product = productService.getProductById(merchantStock.getProductId());

        if (merchant == null) {
            return -1;
        }
        if (product == null) {
            return -2;
        }
        if (merchantStock.getStock() < 10) {
            merchantStock.setStock(10); // to enforce stock to be at least 10 at start.
        }

        merchantStocks.add(merchantStock);
        return 1;
    }

    /*
     *  1 => MerchantStocks was created successfully
     * -1 => MerchantStocks was not found
     * -2 => Merchant id does not exist
     * -3 => Product id does not exist
     *
     * */
    public int updateMerchantStock(String id, MerchantStock updatedMerchantStock) {
        Merchant merchant = merchantService.getMerchantById(updatedMerchantStock.getMerchantId());
        Product product = productService.getProductById(updatedMerchantStock.getProductId());

        if (merchant == null) {
            return -2;
        }
        if (product == null) {
            return -3;
        }
        for (MerchantStock merchantStock : merchantStocks) {
            if (merchantStock.getId().equals(id)) {
                merchantStocks.set(merchantStocks.indexOf(merchantStock), updatedMerchantStock);
                return 1;
            }
        }
        return -1;
    }

    public boolean deleteMerchantStock(String id) {
        for (MerchantStock merchantStock : merchantStocks) {
            if (merchantStock.getId().equals(id)) {
                merchantStocks.remove(merchantStock);
                return true;
            }
        }
        return false;
    }

    /*
     *  1 => Merchant Stocks was updated successfully
     * -1 => MerchantStocks was not found
     * -2 => Merchant id does not exist
     * -3 => Product id does not exist
     * -4 => Merchant Stock amount should be positive number
     * */
    public int addStock(String merchantId, String productId, int amount) {
        Merchant merchant = merchantService.getMerchantById(merchantId);
        Product product = productService.getProductById(productId);

        if (amount <= 0) {
            return -4;
        }
        if (merchant == null) {
            return -2;
        }
        if (product == null) {
            return -3;
        }

        for (MerchantStock merchantStock : merchantStocks) {
            if (merchantStock.getMerchantId().equals(merchantId) && merchantStock.getProductId().equals(productId)) {
                merchantStock.setStock(merchantStock.getStock() + amount);
                return 1;
            }
        }
        return -1;
    }

    /*
     *  1 => Merchant Stocks was updated successfully
     * -1 => MerchantStocks was not found
     * -2 => Merchant id does not exist
     * -3 => Product id does not exist
     * -4 => Merchant Stock amount should be positive number
     * -5 => There are no enough stock
     * -6 => User does not have enough balance
     * */
    public int buyOneItem(String userId, String merchantId, String productId) {
        Merchant merchant = merchantService.getMerchantById(merchantId);
        Product product = productService.getProductById(productId);
        User user = userService.getUserById(userId);


        if (merchant == null) {
            return -2;
        }
        if (product == null) {
            return -3;
        }
        if (user == null) {
            return -4;
        }

        for (MerchantStock merchantStock : merchantStocks) {
            if (merchantStock.getMerchantId().equals(merchant.getId()) && merchantStock.getProductId().equals(product.getId())) {

                if (merchantStock.getStock() > 1) {
                    int paymentStatus = userService.payAmount(user.getId(), product.getPrice());

                    if (paymentStatus == -2) {
                        return -6;
                    }

                    merchantStock.setStock(merchantStock.getStock() - 1);
                    return 1;
                }
                return -5;

            }
        }
        return -1;

    }


}
