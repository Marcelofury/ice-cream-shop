package ug.scoops;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        try{
            Customer customer = new Customer("", 123);
        }
        catch (Exception e){
            System.out.println("Could not create customer: " + e.getMessage());

        }
        List<Order> orders = List.of(
                new Order("O1", OrderStatus.PAID, new BigDecimal("12000")),
                new Order("O2", OrderStatus.NEW, new BigDecimal("5000")),
                new Order("O3", OrderStatus.PAID, new BigDecimal("8500")),
                new Order("O4", OrderStatus.CANCELLED, new BigDecimal("3000")),
                new Order("O5", OrderStatus.PAID, new BigDecimal("4500"))
        );

        BigDecimal totalPaid = orders.stream().filter(order -> order.status() == OrderStatus.PAID)
                .map(Order::total)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("Paid Total:"+ totalPaid);

        Map<OrderStatus, Long> countByStatus = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::status,
                        Collectors.counting()
                ));

        System.out.println("Total Paid:"+ countByStatus.get(OrderStatus.PAID));

    Flavour vanilla = new Flavour("biskwi", "2000");
        System.out.println(vanilla.getname() + " costs " + vanilla.getPrice());

        Cone cone = new Cone();
        Tub tub = new Tub();

        System.out.println(cone.name() + " costs " + cone.price());
        System.out.println(tub.name() + " costs " + tub.price());
    }
}
