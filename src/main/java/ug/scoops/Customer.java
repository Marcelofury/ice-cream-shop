package ug.scoops;

public record Customer(String name, int phone) {
    public Customer (String name, int phone) {
       if(name == ""){
           throw new IllegalArgumentException("Customer name must not be blank");
       }
        this.name = name;
        this.phone = phone;

    }
}
