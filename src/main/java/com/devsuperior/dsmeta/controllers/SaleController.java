package com.devsuperior.dsmeta.controllers;

import com.devsuperior.dsmeta.projection.SumSaleSellerProjection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import  com.devsuperior.dsmeta.dto.SaleMinDTO;
import  com.devsuperior.dsmeta.services.SaleService;

@RestController
@RequestMapping(value = "/sales")
public class SaleController {

	@Autowired
	private SaleService service;

	//  2.1 - Sumário de vendas por vendedor(Teste 1) no período informado
	@GetMapping(value = "/summary")
	public ResponseEntity<Page<SumSaleSellerProjection>> getSummary(
			@RequestParam(value = "minDate", required = false) String minDate,
			@RequestParam(value = "maxDate", required = false) String maxDate,
			Pageable pageable) {

		Page<SumSaleSellerProjection> page = service.sumSaleBySeller(
				minDate, maxDate, pageable);

		return ResponseEntity.ok(page);
	}

	//  2.2 - Sumário de vendas por vendedor(Teste 2) - Últimos 12 meses
	@GetMapping(value = "/summary", params = {"!minDate", "!maxDate", "!name"})
	public ResponseEntity<Page<SumSaleSellerProjection>> getSummaryLastMonths(
			Pageable pageable) {

		Page<SumSaleSellerProjection> page = service.sumSalesLastMonths(pageable);
		return ResponseEntity.ok(page);
	}

	//  2.3  -  Retornar relatório de vendas(Teste 1) - Ultimos 12 meses
	@GetMapping(value = "/report", params = {"!minDate", "!maxDate", "!name"})
	public ResponseEntity<Page<SaleMinDTO>> getReportLastMonths(
			Pageable pageable) {

		Page<SaleMinDTO> page = service.reportSalesLastMonths(pageable);
		return ResponseEntity.ok(page);
	}
	
	//  2.4  -  Relatório de Vendas(Teste 2) - Por Periodo e Vendedor
	@GetMapping(value = "/report")
	public ResponseEntity<Page<SaleMinDTO>> getReport(
			@RequestParam(value = "minDate", required = false) String minDate,
			@RequestParam(value = "maxDate", required = false) String maxDate,
			@RequestParam(value = "name", required = true) String name,
			Pageable pageable) {
		Page<SaleMinDTO> page = service.reportSalesByDatePeriod(
				minDate, maxDate, name, pageable);

		return ResponseEntity.ok(page);
	}	
	
	@GetMapping(value = "/{id}")
	public ResponseEntity<SaleMinDTO> findById(@PathVariable Long id) {
		SaleMinDTO dto = service.findById(id);
		return ResponseEntity.ok(dto);
	}
}
