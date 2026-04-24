package es.api.analistock.dto.stock;

public record GetAllStocksResponse(String companyName, String ticket,Long idStock, Double riskScore) {

}
