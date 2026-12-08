package ug.scoops;

import java.math.BigDecimal;

public class Flavour {

    private final String name;
    private final BigDecimal price;

    Flavour(String name, String price){
        this.name = name;
        this.price = new BigDecimal(price);
    }

    public String getname(){
        return name;
    }

    public BigDecimal getPrice(){
        return price;
    }

}
