package es.api.analistock.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import es.api.analistock.dto.stock.UpsertStockRequest;
import es.api.analistock.dto.stock.UpsertStockResponse;
import es.api.analistock.exception.DatabaseException;
import es.api.analistock.exception.stock.StockNotFoundException;
import es.api.analistock.model.Stock;
import es.api.analistock.repository.StockRepository;

@Service
public class StockService {

	private final StockRepository stockRepository;
	
	public StockService(StockRepository stockRepository) {
		this.stockRepository = stockRepository;
	}
	
	public Page<Stock> findAll(Integer pageNum, Integer pageSize) throws DatabaseException{
        try {
            Pageable pageable = PageRequest.of(pageNum -1, pageSize);
            return this.stockRepository.findAll(pageable);
        } catch (Exception e) {
            throw new DatabaseException();
        }
    }
	
	private Stock upsertStockRequestToStock(Stock stock, UpsertStockRequest infoStock) {
		
		stock.setPeRatio(infoStock.peRatio());
		stock.setPbRatio(infoStock.pbRatio());
		stock.setNetProfitMargin(infoStock.netProfitMargin());
		stock.setDebtEquity(infoStock.debtEquity());
		stock.setFreeCashFlow(infoStock.freeCashFlow());
		stock.setSolvencyRatio(infoStock.solvencyRatio());
		stock.setCurrencyRatio(infoStock.currentRatio());
		stock.setDividendYield(infoStock.dividendYield());
		stock.setDividendPayoutRatio(infoStock.dividendPayoutRatio());
		stock.setDate(infoStock.date());
		stock.setFinancialYear(infoStock.financialYear());
		stock.setSector(infoStock.sector());
		stock.setCompanyName(infoStock.companyName());
		stock.setCompanyTicket(infoStock.ticket());
		stock.setRiskScore(infoStock.riskScore());
		
		return stock;
	}
	
	public UpsertStockResponse StockToUpsertStockResponse(Stock stock) {
		
		return new UpsertStockResponse(stock.getIdStock(), stock.getPeRatio(), stock.getPbRatio(),
									   stock.getNetProfitMargin(), stock.getDebtEquity(),
									   stock.getFreeCashFlow(), stock.getSolvencyRatio(), 
									   stock.getCurrencyRatio(), stock.getDividendYield(),
									   stock.getDividendPayoutRatio(), stock.getDate(),
									   stock.getFinancialYear(), stock.getSector(),
									   stock.getCompanyName(), stock.getCompanyTicket(), stock.getRiskScore());

	}
	
	public Stock getStockById(Long id) {
		return this.stockRepository.findById(id).orElseThrow(() -> new StockNotFoundException(List.of("No se ha encontrado la acción con id : " + id)));
	}
	
	public Stock createStock (UpsertStockRequest infoStock) {
		
		Stock stock = new Stock();
		stock = this.upsertStockRequestToStock(stock, infoStock);
		return this.stockRepository.save(stock);
	}
	
	public Stock editStock(UpsertStockRequest infoStock, Long id) {
		
		Stock stock = this.getStockById(id);
		stock = this.upsertStockRequestToStock(stock, infoStock);
		return this.stockRepository.save(stock);
	}
	
	public void deleteStockById(Long id) {
		this.stockRepository.deleteById(id);
	}
}
