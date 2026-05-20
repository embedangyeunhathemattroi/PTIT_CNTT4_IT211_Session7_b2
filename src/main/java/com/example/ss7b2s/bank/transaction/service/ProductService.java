package com.example.ss7b2s.bank.transaction.service;

import org.springframework.stereotype.Service;

@Service

public class ProductService {
    //ko cho ng la tu y chay bang ham addProduct
    public boolean addProduct(String productName,double price) {
        // Nếu hệ thống bảo mật hoạt động đúng, dòng log này SẼ KHÔNG ĐƯỢC IN RA khi user không phải ADMIN
        System.out.println("Product-service:Thanh cong them san pham" + productName);
        return true;
    }
}
