package com.mths0.capstone1.Service;

import com.mths0.capstone1.Model.Merchant;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class MerchantService {

    private ArrayList<Merchant> merchants = new ArrayList<>();


    public ArrayList<Merchant> getMerchants() {
        return merchants;
    }

    public void createMerchant(Merchant merchant) {
        merchants.add(merchant);
    }

    public boolean updateMerchant(String id, Merchant updatedMerchant) {
        for (Merchant merchant : merchants) {
            if (merchant.getId().equals(id)) {
                merchants.set(merchants.indexOf(merchant), updatedMerchant);
                return true;
            }
        }
        return false;
    }

    public boolean deleteMerchant(String id) {
        for (Merchant merchant : merchants) {
            if (merchant.getId().equals(id)) {
                merchants.remove(merchant);
                return true;
            }
        }
        return false;
    }

    public Merchant getMerchantById(String id) {
        for (Merchant merchant : merchants) {
            if (merchant.getId().equals(id)) {
                return merchant;
            }
        }
        return null;
    }

}
