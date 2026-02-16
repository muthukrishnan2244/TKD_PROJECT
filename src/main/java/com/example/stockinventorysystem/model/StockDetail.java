package com.example.stockinventorysystem.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "stock_detail")
public class StockDetail {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long detailId;

	    private String grade;
	    private String quantity;
	    
	    public Long getDetailId() {
			return detailId;
		}

		public void setDetailId(Long detailId) {
			this.detailId = detailId;
		}

		public String getGrade() {
			return grade;
		}

		public void setGrade(String grade) {
			this.grade = grade;
		}

		public String getQuantity() {
			return quantity;
		}

		public void setQuantity(String quantity) {
			this.quantity = quantity;
		}

		public StockIn getStockIn() {
			return stockIn;
		}

		public void setStockIn(StockIn stockIn) {
			this.stockIn = stockIn;
		}

		@ManyToOne
	    @JoinColumn(name = "stock_id", nullable = false)
	    private StockIn stockIn;
}
