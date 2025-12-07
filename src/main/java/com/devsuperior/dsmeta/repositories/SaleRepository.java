package com.devsuperior.dsmeta.repositories;

import com.devsuperior.dsmeta.dto.SellerSaleSumDTO;
import com.devsuperior.dsmeta.projection.SumSaleSellerProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import  com.devsuperior.dsmeta.entities.Sale;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;


public interface SaleRepository extends JpaRepository<Sale, Long> {


    @Query(value = "SELECT  obj "
            + "FROM Sale obj "
            + "JOIN FETCH obj.seller "
            + "WHERE obj.date BETWEEN :minDate AND :maxDate ",
            countQuery = "SELECT COUNT(obj) FROM Sale obj "
                    + "WHERE obj.date BETWEEN :minDate AND :maxDate ")
    Page<Sale> reportSalesLastMonths(
            @Param("minDate") LocalDate minDate,
            @Param("maxDate") LocalDate maxDate,
            Pageable pageable);

    @Query(value = "SELECT  obj "
            + "FROM Sale obj "
            + "JOIN FETCH obj.seller "
            + "WHERE obj.date BETWEEN :minDate AND :maxDate "
            + "AND UPPER(obj.seller.name) LIKE :name",
            // Inclua a countQuery para paginação robusta!
            countQuery = "SELECT COUNT(obj) FROM Sale obj "
                    + "WHERE obj.date BETWEEN :minDate AND :maxDate "
                    //+ "AND UPPER(obj.seller.name) LIKE UPPER(CONCAT('%',:name,'%'))")
                    + "AND UPPER(obj.seller.name) LIKE :name")
    Page<Sale> reportSalesByDatePeriod(
            @Param("minDate") LocalDate minDate,
            @Param("maxDate") LocalDate maxDate,
            @Param("name") String name,Pageable pageable);

    @Query("SELECT obj.seller.name AS nameSeller, " +
            "SUM(obj.amount) AS totalAmount "
            + "FROM Sale obj "
            + "WHERE obj.date BETWEEN :minDate AND :maxDate "
            + "GROUP BY obj.seller.name")
    Page<SumSaleSellerProjection> sumSaleBySeller(
            @Param("minDate") LocalDate minDate,
            @Param("maxDate") LocalDate maxDate,
            Pageable pageable);

    @Query("SELECT obj.seller.name AS nameSeller, " +
            "SUM(obj.amount) AS totalAmount "
            + "FROM Sale obj "
            + "WHERE obj.date BETWEEN :minDate AND :maxDate "
            + "GROUP BY obj.seller.name")
    Page<SumSaleSellerProjection> sumSalesLastMonths(
            @Param("minDate") LocalDate minDate,
            @Param("maxDate") LocalDate maxDate,
            Pageable pageable);


}
