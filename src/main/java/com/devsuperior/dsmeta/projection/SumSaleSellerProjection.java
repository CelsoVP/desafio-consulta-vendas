package com.devsuperior.dsmeta.projection;

public interface SumSaleSellerProjection {

    // O nome do metodo deve seguir o padrão getNomeDoCampo (ex: getNomeDoVendedor)
    String getNameSeller();

    // O nome do metodo deve corresponder ao campo agregado na sua JPQL
    Double getTotalAmount(); // Representa a soma (SUM) dos amounts

}
