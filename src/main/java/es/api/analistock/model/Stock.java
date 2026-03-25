package es.api.analistock.model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="Accion")
public class Stock {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="idAccion")
	private Long idStock;
	
	@Column(name="PERatio")
	private Double peRatio;
	
	@Column(name="PBRatio")
	private Double pbRatio;
	
	@Column(name="NetProfitMargin")
	private Double netProfitMargin;
	
	@Column(name="DebtEquity")
	private Double debtEquity;
	
	@Column(name="FreeCashFlow")
	private Double freeCashFlow;
	
	@Column(name="SolvencyRatio")
	private Double solvencyRatio;
	
	@Column(name="CurrentRatio")
	private Double currencyRatio;
	
	@Column(name="DividendYield")
	private Double dividendYield;
	
	@Column(name="DividendPayoutRatio")
	private Double dividendPayoutRatio;
	
	@Column(name="Date")
	private LocalDate date;
	
	@Column(name="FinancialYear")
	private Integer financialYear;
	
	@Column(name="Sector")
	private String sector;
	
	@Column(name="Nombre_Empresa")
	private String companyName;
	
	@Column(name="Ticket")
	private String companyTicket;
	
	@Column(name="puntuacionRiesgo")
	private Double riskScore;
	
	public Double getRiskScore() {
		return riskScore;
	}

	public void setRiskScore(Double riskScore) {
		this.riskScore = riskScore;
	}

	@OneToMany(mappedBy="stock")
	List<FavoritesStocksUser> favoritesStocksUser;

	public Long getIdStock() {
		return idStock;
	}

	public void setIdStock(Long idStock) {
		this.idStock = idStock;
	}

	public Double getPeRatio() {
		return peRatio;
	}

	public void setPeRatio(Double peRatio) {
		this.peRatio = peRatio;
	}

	public Double getPbRatio() {
		return pbRatio;
	}

	public void setPbRatio(Double pbRatio) {
		this.pbRatio = pbRatio;
	}

	public Double getNetProfitMargin() {
		return netProfitMargin;
	}

	public void setNetProfitMargin(Double netProfitMargin) {
		this.netProfitMargin = netProfitMargin;
	}

	public Double getDebtEquity() {
		return debtEquity;
	}

	public void setDebtEquity(Double debtEquity) {
		this.debtEquity = debtEquity;
	}

	public Double getFreeCashFlow() {
		return freeCashFlow;
	}

	public void setFreeCashFlow(Double freeCashFlow) {
		this.freeCashFlow = freeCashFlow;
	}

	public Double getSolvencyRatio() {
		return solvencyRatio;
	}

	public void setSolvencyRatio(Double solvencyRatio) {
		this.solvencyRatio = solvencyRatio;
	}

	public Double getCurrencyRatio() {
		return currencyRatio;
	}

	public void setCurrencyRatio(Double currencyRatio) {
		this.currencyRatio = currencyRatio;
	}

	public Double getDividendYield() {
		return dividendYield;
	}

	public void setDividendYield(Double dividendYield) {
		this.dividendYield = dividendYield;
	}

	public Double getDividendPayoutRatio() {
		return dividendPayoutRatio;
	}

	public void setDividendPayoutRatio(Double dividendPayoutRatio) {
		this.dividendPayoutRatio = dividendPayoutRatio;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public Integer getFinancialYear() {
		return financialYear;
	}

	public void setFinancialYear(Integer financialYear) {
		this.financialYear = financialYear;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getCompanyTicket() {
		return companyTicket;
	}

	public void setCompanyTicket(String companyTicket) {
		this.companyTicket = companyTicket;
	}

	public List<FavoritesStocksUser> getFavoritesStocksUser() {
		return favoritesStocksUser;
	}

	public void setFavoritesStocksUser(List<FavoritesStocksUser> favoritesStocksUser) {
		this.favoritesStocksUser = favoritesStocksUser;
	}
	
	
	
	
}
