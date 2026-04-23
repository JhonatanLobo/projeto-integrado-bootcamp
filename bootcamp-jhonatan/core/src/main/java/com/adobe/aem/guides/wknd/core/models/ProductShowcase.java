package com.adobe.aem.guides.wknd.core.models;

import java.util.List;

public interface ProductShowcase {
    String getSectionTitle();
    // Referenciamos a interface interna simplesmente como Product
    List<Product> getProducts(); 
    boolean isEmpty();

    // Interface interna que define o contrato do produto [cite: 167, 189]
    interface Product {
        String getSku();
        String getName();
        double getPrice();
        String getFormattedPrice();
        String getType();
        String getDescription();
        boolean isHighlight();
        String getTechStack();
        String getImageUrl();
    }
}