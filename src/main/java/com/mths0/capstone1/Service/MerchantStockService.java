package com.mths0.capstone1.Service;

import com.mths0.capstone1.Model.Merchant;
import com.mths0.capstone1.Model.MerchantStock;
import com.mths0.capstone1.Model.Product;
import com.mths0.capstone1.Model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.UUID;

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
     * -4 => User was not found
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

                if (merchantStock.getStock() >= 1) {
                    double discount = 1;
                    if (user.getIsPremium()) {
                        discount = 0.85; // apply 15% discount
                    }
                    int paymentStatus = userService.payAmount(user.getId(), product.getPrice() * discount);

                    if (paymentStatus == -2) {
                        return -6;
                    }

                    merchantStock.setStock(merchantStock.getStock() - 1);
                    productService.increaseNumberOfSales(product, 1);
                    userService.addToHistory(user.getId(), UUID.randomUUID().toString(), "Type=Purchase, Product name=" + product.getName() + ", Merchant id=" + merchant.getId() + ", Merchant Stock id=" + merchantStock.getId() + ", Quantity=" + 1 + ", Price=" + (product.getPrice() * discount));
                    return 1;
                }
                return -5;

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

    public int buyItems(String userId, String merchantId, String productId, int quantity) {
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
        if (quantity <= 0) {
            return -7;
        }

        for (MerchantStock merchantStock : merchantStocks) {
            if (merchantStock.getMerchantId().equals(merchant.getId()) && merchantStock.getProductId().equals(product.getId())) {

                if (merchantStock.getStock() >= quantity) {
                    double discount = 1;
                    if (user.getIsPremium()) {
                        discount = 0.85; // apply 15% discount
                    }
                    int paymentStatus = userService.payAmount(user.getId(), quantity * product.getPrice() * discount);

                    if (paymentStatus == -2) {
                        return -6;
                    }

                    merchantStock.setStock(merchantStock.getStock() - quantity);
                    productService.increaseNumberOfSales(product, quantity);
                    userService.addToHistory(user.getId(), UUID.randomUUID().toString(), "Type=Purchase, Product name=" + product.getName() + ", Merchant id=" + merchant.getId() + ", Merchant Stock id=" + merchantStock.getId() + ", Quantity=" + quantity + ", Price=" + (quantity * product.getPrice() * discount));
                    return 1;
                }
                return -5;

            }
        }
        return -1;
    }

    public int getTotalQuantityOfProductStockByProductId(String id) {
        int total = 0;
        int stores = 0;
        for (MerchantStock merchantStock : merchantStocks) {
            if (merchantStock.getProductId().equals(id)) {
                total += merchantStock.getStock();
                stores++;
            }
        }
        return total;
    }

    /*
     *  1 => Merchant Stocks was updated successfully
     * -1 => MerchantStocks was not found
     * -2 => Merchant id does not exist
     * -3 => Product id does not exist
     * -4 => User was not found
     * -5 => There are no enough stock
     * -6 => User does not have enough balance
     * -7 => Friend id does not exist
     * */
    public int buyItemAsGift(String userId, String friendId, String merchantId, String productId) {
        Merchant merchant = merchantService.getMerchantById(merchantId);
        Product product = productService.getProductById(productId);
        User buyer = userService.getUserById(userId);
        User reciver = userService.getUserById(friendId);


        if (merchant == null) {
            return -2;
        }
        if (product == null) {
            return -3;
        }
        if (buyer == null) {
            return -4;
        }
        if (reciver == null) {
            return -7;
        }

        for (MerchantStock merchantStock : merchantStocks) {
            if (merchantStock.getMerchantId().equals(merchant.getId()) && merchantStock.getProductId().equals(product.getId())) {

                if (merchantStock.getStock() >= 1) {
                    double discount = 1;
                    if (buyer.getIsPremium()) {
                        discount = 0.85; // apply 15% discount
                    }
                    int paymentStatus = userService.payAmount(buyer.getId(), product.getPrice() * discount);

                    if (paymentStatus == -2) {
                        return -6;
                    }

                    merchantStock.setStock(merchantStock.getStock() - 1);
                    productService.increaseNumberOfSales(product, 1);
                    userService.addToHistory(buyer.getId(), UUID.randomUUID().toString(), "Type=Purchase, Product name=" + product.getName() + ", Friend=" + reciver.getId() + ", Quantity=1, Price=" + (product.getPrice() * discount));
                    userService.addToHistory(reciver.getId(), UUID.randomUUID().toString(), "Type=Gift, Product name=" + product.getName() + ", Friend=" + buyer.getId() + ", Quantity=1, Price=" + (product.getPrice() * discount));
                    return 1;
                }
                return -5;
            }
        }
        return -1;

    }

    /*
     *  1 => Merchant Stocks was updated successfully
     * -1 => MerchantStocks was not found
     * -2 => Merchant id does not exist
     * -3 => Product id does not exist
     * -4 => User was not found
     * -5 => There are no enough stock
     * -6 => User does not have enough balance
     * -7 => Friend id does not exist
     * -8 => Friend does not have enough balance
     * */
    public int split(String userId, String friendId, String merchantId, String productId) {
        Merchant merchant = merchantService.getMerchantById(merchantId);
        Product product = productService.getProductById(productId);
        User user = userService.getUserById(userId);
        User friend = userService.getUserById(friendId);


        if (merchant == null) {
            return -2;
        }
        if (product == null) {
            return -3;
        }
        if (user == null) {
            return -4;
        }
        if (friend == null) {
            return -7;
        }

        for (MerchantStock merchantStock : merchantStocks) {
            if (merchantStock.getMerchantId().equals(merchant.getId()) && merchantStock.getProductId().equals(product.getId())) {

                if (merchantStock.getStock() >= 1) {
                    double discount = 1;
                    if (user.getIsPremium() || friend.getIsPremium()) {
                        discount = 0.85; // apply 15% discount
                    }
                    double amount = product.getPrice() * discount;
                    double halfPrice = amount / 2;

                    if (user.getBalance() < halfPrice) {
                        return -6;
                    }
                    if (friend.getBalance() < halfPrice) {
                        return -8;
                    }


                    userService.payAmount(user.getId(), halfPrice);
                    userService.payAmount(friend.getId(), halfPrice);


                    merchantStock.setStock(merchantStock.getStock() - 1);
                    productService.increaseNumberOfSales(product, 1);
                    userService.addToHistory(user.getId(), UUID.randomUUID().toString(), "Type=Split, Product name=" + product.getName() + ", Friend=" + friend.getId() + ", Quantity=1, Price=" + (product.getPrice() * discount));
                    userService.addToHistory(friend.getId(), UUID.randomUUID().toString(), "Type=Split, Product name=" + product.getName() + ", Friend=" + user.getId() + ", Quantity=1, Price=" + (product.getPrice() * discount));
                    return 1;
                }
                return -5;
            }
        }
        return -1;

    }


}
