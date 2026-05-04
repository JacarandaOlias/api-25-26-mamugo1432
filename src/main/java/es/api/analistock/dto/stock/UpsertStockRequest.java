package es.api.analistock.dto.stock;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

public record UpsertStockRequest(
		
		
		@NotNull(message="El P/E Ratio no puede ser nulo")
		@Schema(description="Price to Earnings Ratio", example="10.5")
		Double peRatio,		

		@NotNull(message="El P/B Ratio no puede ser nulo")
		@Schema(description="Price to Book Ratio", example="5.5")
		Double pbRatio,
		
		@NotNull(message="El Net Profit Margin no puede ser nulo")
		@Schema(description="Net Profit Margin Ratio", example="0.3")
		Double netProfitMargin,
		
		@NotNull(message="El Debt/Equity no puede ser nulo")
		@Schema(description="Debt To Equity Ratio", example="0.7")
		Double debtEquity,
		
		@NotNull(message="El Free Chash Flow per Share no puede ser nulo")
		@Schema(description="Free Cash FlowPerShare", example="3.0")
		Double freeCashFlow,
		
		@NotNull(message="El Solvency Ratio no puede ser nulo")
		@Schema(description="Free Cash FlowPerShare", example="0.20")
		Double solvencyRatio,
		
		@NotNull(message="El Current Ratio no puede ser nulo")
		@Schema(description="Current Ratio", example="0.015")
		Double currentRatio,
		
		@NotNull(message="El Dividend Yield no puede ser nulo")
		@Schema(description="Dividend Yield", example="0")
		Double dividendYield,
		
		@NotNull(message="El Dividend Payout Ratio no puede ser nulo")
		@Schema(description="Dividend Payout Ratio", example="0.015")
		Double dividendPayoutRatio,
		
		@NotNull(message="La fecha introducida no puede ser nula")
		@PastOrPresent(message="La fecha no puede ser mayor al día de hoy")
		@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
		@Schema(description="Fecha de los datos de la acción", example="2026-09-08")
		LocalDate date,
		
		@NotNull(message="El Financial Year no puede ser nulo")
		@Min(value=0, message="El año fiscal no puede ser negativo")
		@Schema(description="Año fiscal", example="2026")
		Integer financialYear,
		
		@NotBlank(message="El sector no puede ser ni nulo, ni estar vacío")
		@Schema(description="Sector de la empresa", example="Tecnología")
		String sector,
		
		@NotBlank(message="El nombre de la empresa no puede ser ni nulo, ni estar vacío")
		@Schema(description="Nombre de la empresa", example="ManusCorp")
		String companyName,
		
		@NotBlank(message="El ticket de la empresa no puede ser ni nulo, ni estar vacío")
		@Schema(description="Ticket de la empresa", example="MANC")
		String ticket,
		
		@NotNull(message="El Risk Score no puede ser nulo")
		@Schema(description="Puntuación de riesgo de la empresa", example="0.5")
		Double riskScore
		) {

}
