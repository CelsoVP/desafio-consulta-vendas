package com.devsuperior.dsmeta.services;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeParseException;
import java.util.Optional;

import com.devsuperior.dsmeta.projection.SumSaleSellerProjection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.devsuperior.dsmeta.dto.SaleMinDTO;
import com.devsuperior.dsmeta.entities.Sale;
import com.devsuperior.dsmeta.repositories.SaleRepository;

@Service
public class SaleService {

	@Autowired
	private SaleRepository repository;
	
	public SaleMinDTO findById(Long id) {
		Optional<Sale> result = repository.findById(id);
		Sale entity = result.get();
		return new SaleMinDTO(entity);
	}

	//  2.1 - Sumário de vendas por vendedor(Teste 1) no período informado
	public Page<SumSaleSellerProjection> sumSaleBySeller(
			String minDate, String maxDate, Pageable pageable) {

		LocalDate dtAtual =  LocalDate.ofInstant(Instant.now(), ZoneId.systemDefault());
		LocalDate dataFinal;
		try {
			dataFinal = (maxDate != null && !maxDate.trim().isEmpty())
					? LocalDate.parse(maxDate) : dtAtual;
		}catch (DateTimeParseException e) {
			throw new IllegalArgumentException("Formato inválido para " +
					"data final. Use o padrão ISO 8601: yyyy-MM-dd");
		}
		if (dataFinal.isAfter(dtAtual)) {
			dataFinal = dtAtual;
		}

		LocalDate dataInicial;
		try {
			if (minDate != null && !minDate.trim().isEmpty()) {
				dataInicial = LocalDate.parse(minDate);
			}
			else {
				dataInicial = dataFinal.minusYears(1L);
			}
		} catch (DateTimeParseException e) {
			throw new IllegalArgumentException("Formato inválido para data" +
					" inicial. Use o padrão ISO 8601: yyyy-MM-dd");
		}

		if (dataInicial.isAfter(dataFinal)) {
			throw new IllegalArgumentException("A data inicial não pode " +
					"ser posterior à data final");
		}

		Page<SumSaleSellerProjection> pageSales = repository.sumSaleBySeller(
				dataInicial, dataFinal, pageable);
		return pageSales;
	}

	//  2.2 - Sumário de vendas por vendedor(Teste 2) - Últimos 12 meses
	public Page<SumSaleSellerProjection> sumSalesLastMonths(Pageable pageable) {

		LocalDate dtAtual =  LocalDate.ofInstant(Instant.now(), ZoneId.systemDefault());

		LocalDate vdataInicial = dtAtual.minusYears(1L);
		LocalDate vdataFinal = dtAtual;

		//Page<Sale> pageSales = repository.sumSalesLastMonths(
		Page<SumSaleSellerProjection> pageSales = repository.sumSalesLastMonths(
				vdataInicial, vdataFinal,  pageable);

		// A conversão ocorre aqui, e a ordem dos campos será definida pelo DTO
		//Page<SaleMinDTO> pageDTO = pageSales.map(SaleMinDTO::new);

		return pageSales;  //pageDTO;
	}

	//  2.3  -  Relatório de Vendas(Teste 1) - Ultimos 12 meses
	public Page<SaleMinDTO> reportSalesLastMonths(Pageable pageable) {

		LocalDate dtAtual =  LocalDate.ofInstant(Instant.now(), ZoneId.systemDefault());
		//LocalDate dtAtual =  LocalDate.parse("2023-01-01");

		LocalDate vdataInicial = dtAtual.minusYears(1L);
		LocalDate vdataFinal = dtAtual;

		Page<Sale> pageSales = repository.reportSalesLastMonths(
				vdataInicial, vdataFinal,  pageable);
		Page<SaleMinDTO> pageDTO = pageSales.map(SaleMinDTO::new);
		return pageDTO;
	}

	public Page<SaleMinDTO> reportSalesByDatePeriod(
			String minDate,String maxDate,String name,Pageable pageable) {

		LocalDate dtAtual =  LocalDate.ofInstant(Instant.now(), ZoneId.systemDefault());

		String nameFormatado;
		if (name == null || name.trim().isEmpty()) {
			nameFormatado = "%";
		} else {
			nameFormatado = "%" + name.toUpperCase().trim() + "%";
		}

		LocalDate dataFinal;
		try {
			dataFinal = (maxDate != null && !maxDate.trim().isEmpty())
					? LocalDate.parse(maxDate) : dtAtual;
		}catch (DateTimeParseException e) {
			throw new IllegalArgumentException("Formato inválido para " +
					"data final. Use o padrão ISO 8601: yyyy-MM-dd");
		}
		if (dataFinal.isAfter(dtAtual)) {
			dataFinal = dtAtual;
		}
		LocalDate dataInicial;
		try {
			if (minDate != null && !minDate.trim().isEmpty()) {
				dataInicial = LocalDate.parse(minDate);
			}
			else {
				dataInicial = dataFinal.minusYears(1L);
			}
		} catch (DateTimeParseException e) {
			throw new IllegalArgumentException("Formato inválido para data" +
					" inicial. Use o padrão ISO 8601: yyyy-MM-dd");
		}
		if (dataInicial.isAfter(dataFinal)) {
			throw new IllegalArgumentException("A data inicial não pode " +
					"ser posterior à data final");
		}

		Page<Sale> pageSales = repository.reportSalesByDatePeriod(
				dataInicial, dataFinal, nameFormatado, pageable);
		Page<SaleMinDTO> pageDTO = pageSales.map(SaleMinDTO::new);
		return pageDTO;
	}


}
