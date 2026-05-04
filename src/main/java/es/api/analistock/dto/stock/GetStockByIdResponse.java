package es.api.analistock.dto.stock;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

public record GetStockByIdResponse(
		
		@NotNull(message="El id de la acción no puede ser nulo")
		Long idStock,
		
		@NotNull(message="El indicador de riesgo no puede ser nulo")
		Double riskScore,
		
		@NotNull(message="El P/E Ratio no puede ser nulo")
		Double peRatio,		

		@NotNull(message="El P/B Ratio no puede ser nulo")
		Double pbRatio,
		
		@NotNull(message="El Net Profit Margin no puede ser nulo")
		Double netProfitMargin,
		
		@NotNull(message="El Debt/Equity no puede ser nulo")
		Double debtEquity,
		
		@NotNull(message="El Free Chash Flow per Share no puede ser nulo")
		Double freeCashFlow,
		
		@NotNull(message="El Solvency Ratio no puede ser nulo")
		Double solvencyRatio,
		
		@NotNull(message="El Current Ratio no puede ser nulo")
		Double currentRatio,
		
		@NotNull(message="El Dividend Yield no puede ser nulo")
		Double dividendYield,
		
		@NotNull(message="El Dividend Payout Ratio no puede ser nulo")
		Double dividendPayoutRatio,
		
		@NotNull(message="La fecha introducida no puede ser nula")
		@PastOrPresent(message="La fecha no puede ser mayor al día de hoy")
		@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
		LocalDate date,
		
		@NotNull(message="El Financial Year no puede ser nulo")
		@Min(value=0, message="El año fiscal no puede ser negativo")
		Integer financialYear,
		
		@NotBlank(message="El sector no puede ser ni nulo, ni estar vacío")
		String sector,
		
		@NotBlank(message="El nombre de la empresa no puede ser ni nulo, ni estar vacío")
		String companyName,
		
		@NotBlank(message="El ticket de la empresa no puede ser ni nulo, ni estar vacío")
		String ticket
		) {

}
