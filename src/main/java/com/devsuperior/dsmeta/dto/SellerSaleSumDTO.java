package com.devsuperior.dsmeta.dto;

public class SellerSaleSumDTO {

    private String sellerName;
    private Double sumAmount; // A soma dos valores (amount) das vendas

    public SellerSaleSumDTO() {
    }

    // Construtor obrigatório para a projeção da JPQL
    public SellerSaleSumDTO(String sellerName, Double sumAmount) {
        this.sellerName = sellerName;
        this.sumAmount = sumAmount;
    }

    public String getSellerName() {
        return sellerName;
    }

    public Double getSumAmount() {
        return sumAmount;
    }
}
