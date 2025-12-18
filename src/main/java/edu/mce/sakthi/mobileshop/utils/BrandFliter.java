package edu.mce.sakthi.mobileshop.utils;

import edu.mce.sakthi.mobileshop.models.Mobile;

import java.util.function.Predicate;

public class BrandFliter implements Predicate<Mobile> {
    private String brand;
    public BrandFliter(String brand){
        this.brand=brand;
    }


    @Override
    public boolean test(Mobile mobile) {
        return !(mobile.getBrand().equals(this.brand));
    }
}
