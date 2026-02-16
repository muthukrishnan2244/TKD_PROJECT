package com.example.stockinventorysystem.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockinventorysystem.dto.MessageResponse;
import com.example.stockinventorysystem.dto.StockInRequest;
import com.example.stockinventorysystem.dto.StockInResponse;
import com.example.stockinventorysystem.model.StockIn;
import com.example.stockinventorysystem.model.StockOut;
import com.example.stockinventorysystem.model.StockOutRequestDTO;
import com.example.stockinventorysystem.model.StockOutResponseDTO;
import com.example.stockinventorysystem.repository.StockInRepository;
import com.example.stockinventorysystem.repository.StockOutRepository;
import com.example.stockinventorysystem.service.StockInService;

@CrossOrigin
@RestController
@RequestMapping("/api/stockIn")
public class StockInController {

	    @Autowired
	    private StockInService stockService;
	    @Autowired
	    private StockInRepository stockInRepository;
	    
	    @Autowired
	    private StockOutRepository stockOutRepository;
	 
	    @PostMapping("/create/plant")
	    public ResponseEntity<?> createStockInPlant(@RequestBody StockInRequest stockRequest) {
	//    	 if(stockRequest.getPlant() != null && !stockRequest.getPlant().equals("")) {
//				 Optional<StockIn> stoOptional = stockInRepository.findByPlant(stockRequest.getPlant());
//				 if(stoOptional.isPresent()) {
//					  return ResponseEntity
//			                     .badRequest()
//			                     .body(new MessageResponse("Error: StockIn Plant Already Exists")); 
//				 }
//			 }
	        stockService.createStock(stockRequest);
	        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
	                "message", "Stock created successfully"
	        ));
	    }
	    
	    @PostMapping("/create/site")
	    public ResponseEntity<?> createStockInSite(@RequestBody StockInRequest stockRequest) {
//	    	 if(stockRequest.getSiteCode() != null && !stockRequest.getSiteCode().equals("")) {
//				 Optional<StockIn> stoOptional = stockInRepository.findBySiteCode(stockRequest.getSiteCode());
//				 if(stoOptional.isPresent()) {
//					  return ResponseEntity
//			                     .badRequest()
//			                     .body(new MessageResponse("Error: StockIn Site Already Exists")); 
//				 }
//			 }
	        stockService.createStockInSiteCode(stockRequest);
	        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
	                "message", "Stock created successfully"
	        ));
	    }
	    
	    @PutMapping("/stock")
	    public ResponseEntity<?> updateStock(
	            @RequestBody StockInRequest request) {

	        stockService.updateStock(request.getStockInId(), request);
	        return ResponseEntity.ok("Stock updated successfully");
	    }

	    
	    @PostMapping("/create/stockout")
	    public ResponseEntity<?> createStockout(@RequestBody StockOutRequestDTO stockRequest) {
	        stockService.createStockOutDetails(stockRequest);
	        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
	                "message", "Stock created successfully"
	        ));
	    }
	 
	    @GetMapping
	    public ResponseEntity<List<StockInResponse>> getAllStocks() {
	        List<StockInResponse> stocks = stockService.fetchAllStocks();
	        return ResponseEntity.ok(stocks);
	    }
	    
	    @GetMapping("/bySiteType")
	    public ResponseEntity<List<StockInResponse>> getAllStocksBySiteType(@RequestParam String siteType) {
	    	System.out.println(siteType+"=======siteType");
	        List<StockInResponse> stocks = stockService.fetchAllStocksBySiteType(siteType);
	        return ResponseEntity.ok(stocks);
	    }
	    
	    
	    @GetMapping("/stockout")
	    public ResponseEntity<List<StockOutResponseDTO>> getAllStocksOut() {
	        List<StockOutResponseDTO> stocks = stockService.fetchAllStocksOut();
	        
	        return ResponseEntity.ok(stocks);
	    }
	    
	    @DeleteMapping("/stockIn/{id}")
	    //@PreAuthorize("hasRole('ADMIN')")
	    public ResponseEntity<?> deleteStockIn(@PathVariable Long id) {
	        return stockInRepository.findByStockInId(id)
	                .map(stock -> {
	                	stockInRepository.delete(stock);
	                    return ResponseEntity.ok(new MessageResponse("StockData record deleted successfully"));
	                })
	                .orElse(ResponseEntity.notFound().build());
	    }
	    
	    @DeleteMapping("/stockOut/{id}")
	    //@PreAuthorize("hasRole('ADMIN')")
	    public ResponseEntity<?> deleteStockOut(@PathVariable Long id) {
	        return stockOutRepository.findByStockOutId(id)
	                .map(stock -> {
	                	stockOutRepository.delete(stock);
	                    return ResponseEntity.ok(new MessageResponse("StockData record deleted successfully"));
	                })
	                .orElse(ResponseEntity.notFound().build());
	    }
}
