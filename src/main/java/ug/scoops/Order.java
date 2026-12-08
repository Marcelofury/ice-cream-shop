package ug.scoops;

import java.math.BigDecimal;

public record Order(String id, OrderStatus status, BigDecimal total) { }
