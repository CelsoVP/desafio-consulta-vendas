package com.devsuperior.dsmeta.dto;

import java.time.LocalDate;

import com.devsuperior.dsmeta.entities.Sale;

public class SaleMinDTO {

	private Long id;
	private LocalDate date;
	private Double amount;
	private String nameSeller;

	public SaleMinDTO() {
	}

	public SaleMinDTO(Long id, Double amount, LocalDate date,
					  String nameSeller) {
		this.id = id;
		this.amount = amount;
		this.date = date;
		this.nameSeller = nameSeller;
	}

	public SaleMinDTO(Sale entity) {
		id = entity.getId();
		date = entity.getDate();
		amount = entity.getAmount();
		nameSeller = entity.getSeller().getName();
	}

	public Long getId() {
		return id;
	}

	public Double getAmount() {
		return amount;
	}

	public LocalDate getDate() {
		return date;
	}

	public String getNameSeller() {
		return nameSeller;
	}
}
