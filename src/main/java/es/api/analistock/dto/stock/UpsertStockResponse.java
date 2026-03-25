package es.api.analistock.dto.stock;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

public record UpsertStockResponse(
		
		Long idStock,
		
		Double peRatio,		

		Double pbRatio,

		Double netProfitMargin,

		Double debtEquity,

		Double freeChashFlow,

		Double solvencyRatio,

		Double currentRatio,

		Double dividendYield,

		Double dividendPayoutRatio,

		LocalDate date,
		
		Integer financialYear,

		String sector,

		String companyName,

		String ticket,

		Double riskScore
		) {

}
