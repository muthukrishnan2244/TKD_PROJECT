package com.example.stockinventorysystem.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.stockinventorysystem.dto.StockDetailResponse;
import com.example.stockinventorysystem.dto.StockInRequest;
import com.example.stockinventorysystem.dto.StockInResponse;
import com.example.stockinventorysystem.model.MaterialGrade;
import com.example.stockinventorysystem.model.MaterialType;
import com.example.stockinventorysystem.model.MaterialUnit;
import com.example.stockinventorysystem.model.StockDetail;
import com.example.stockinventorysystem.model.StockIn;
import com.example.stockinventorysystem.model.StockOut;
import com.example.stockinventorysystem.model.StockOutRequestDTO;
import com.example.stockinventorysystem.model.StockOutResponseDTO;
import com.example.stockinventorysystem.model.Transport;
import com.example.stockinventorysystem.repository.MaterialGradeRepository;
import com.example.stockinventorysystem.repository.MaterialTypeRepository;
import com.example.stockinventorysystem.repository.MaterialUnitRepository;
import com.example.stockinventorysystem.repository.StockInRepository;
import com.example.stockinventorysystem.repository.StockOutRepository;
import com.example.stockinventorysystem.repository.TransportRepository;

@Service
public class StockInService {

	@Autowired
	private StockInRepository stockInRepository;
	@Autowired
	private StockOutRepository stockOutRepository;
	@Autowired
	private MaterialTypeRepository materialTypeRepository;
	@Autowired
	private MaterialGradeRepository materialGradeRepository;
	@Autowired
	private MaterialUnitRepository materialUnitRepository;
	@Autowired
	private TransportRepository transportRepository;
	@Transactional
	 public void createStock(StockInRequest request) {
		 try {
			 if(request.getPlant() != null && !request.getPlant().equals("")) {
				 Optional<StockIn> stoOptional = stockInRepository.findByPlant(request.getPlant());
				 if(stoOptional.isPresent()) {
					 
				 }
			 }
			 System.out.println(request.getSupervisor()+"============"+request.getPlant());
			 StockIn header = new StockIn();
		        header.setPlant(request.getPlant());
		        header.setMaterialType(request.getMaterialType());
		        header.setVendor(request.getVendor());
		        header.setTotalAmount(request.getTotalAmount());
		        header.setAdvance(request.getAdvance());
		        header.setBalance(request.getBalance());
		        header.setSupervisor(request.getSupervisor());
		        header.setDate(request.getDate());
		        header.setSiteType(request.getStockType());
		        header.setRate(request.getRate());
		        header.setQuantity(Long.valueOf(String.valueOf(request.getQuantity())));
		        header.setGrossWeight(request.getGrossWeight());
		        header.setTareWeight(request.getTareWeight());
		        header.setNetWeight(request.getNetWeight());
		        List<StockDetail> details = new ArrayList<>();
		        for (int i = 0; i < request.getMaterialGrade().size(); i++) {
		            StockDetail detail = new StockDetail();
		            detail.setGrade(request.getMaterialGrade().get(i));
		            detail.setQuantity(request.getMaterialUnit().get(i));
		            detail.setStockIn(header);
		            details.add(detail);
		        }

		        header.setStockDetails(details);
		        stockInRepository.save(header);
		 }catch(Exception e) {
			 throw new RuntimeException(e);
		 }
	       
	    } 
	
	
	@Transactional
	 public void createStockInSiteCode(StockInRequest request) {
		 try {
			 StockIn header = new StockIn();
		        header.setSiteCode(request.getSiteCode());
		        header.setMaterialType(request.getMaterialType());
		        header.setVendor(request.getVendor());
		        header.setTotalAmount(request.getTotalAmount());
		        header.setAdvance(request.getAdvance());
		        header.setBalance(request.getBalance());
		        header.setSupervisor(request.getSupervisor());
		        header.setDate(request.getDate());
		        header.setSiteType(request.getStockType());
		        header.setDeliveryChallan(request.getDeliveryChallan());
		        header.setRate(request.getRate());
		        header.setQuantity(Long.valueOf(String.valueOf(request.getQuantity())));
		        header.setGrossWeight(request.getGrossWeight());
		        header.setTareWeight(request.getTareWeight());
		        header.setNetWeight(request.getNetWeight());
		        List<StockDetail> details = new ArrayList<>();
		        for (int i = 0; i < request.getMaterialGrade().size(); i++) {
		            StockDetail detail = new StockDetail();
		            detail.setGrade(request.getMaterialGrade().get(i));
		            detail.setQuantity(request.getMaterialUnit().get(i));
		            detail.setStockIn(header);
		            details.add(detail);
		        }

		        header.setStockDetails(details);
		        stockInRepository.save(header);
		 }catch(Exception e) {
			 throw new RuntimeException(e);
		 }
	       
	    } 
	
	
	@Transactional
	public void updateStock(Long stockInId, StockInRequest request) {
System.out.println(stockInId+"=============stockInId");
	    StockIn stockIn = stockInRepository.findById(stockInId)
	            .orElseThrow(() ->
	                    new RuntimeException("Stock not found for id: " + stockInId));

	    // ===== Update header fields (PATCH-style) =====
	    if (request.getPlant() != null)
	        stockIn.setPlant(request.getPlant());
	    
	    if(request.getSiteCode() != null)
	    	stockIn.setSiteCode(request.getSiteCode());


	    if (request.getMaterialType() != null)
	        stockIn.setMaterialType(request.getMaterialType());

	    if (request.getVendor() != null)
	        stockIn.setVendor(request.getVendor());

	    if (request.getTotalAmount() != null)
	        stockIn.setTotalAmount(request.getTotalAmount());

	    if (request.getAdvance() != null)
	        stockIn.setAdvance(request.getAdvance());

	    if (request.getBalance() != null)
	        stockIn.setBalance(request.getBalance());

	    if (request.getSupervisor() != null)
	        stockIn.setSupervisor(request.getSupervisor());

	    if (request.getDate() != null)
	        stockIn.setDate(request.getDate());

	    if (request.getStockType() != null)
	        stockIn.setSiteType(request.getStockType());

	    // ===== Update Stock Details =====
	    if (request.getMaterialGrade() != null && request.getMaterialUnit() != null) {

	     

	    	 List<StockDetail> existingDetails = stockIn.getStockDetails();
	         existingDetails.clear(); // ✅ OK with orphanRemoval

	         for (int i = 0; i < request.getMaterialGrade().size(); i++) {
	             StockDetail detail = new StockDetail();
	             detail.setGrade(request.getMaterialGrade().get(i));
	             detail.setQuantity(request.getMaterialUnit().get(i));
	             detail.setStockIn(stockIn);

	             existingDetails.add(detail); // ✅ mutate existing collection
	         }
	    }

	    stockInRepository.save(stockIn);
	}

	
	
	public void createStockOutDetails(StockOutRequestDTO stockOutRequestDTO) {
		try {
			StockOut stockOut = new StockOut();
			stockOut.setDate(stockOutRequestDTO.getDate());
			stockOut.setStockOut(stockOutRequestDTO.getStockOut());
			stockOut.setDcNumber(stockOutRequestDTO.getDcNumber());
			stockOut.setTarWeight(stockOutRequestDTO.getTarWeight());
stockOut.setQuanity(stockOutRequestDTO.getQuanity());
			if(stockOutRequestDTO.getMaterialType() != null && !stockOutRequestDTO.getMaterialType().equals("")) {
				MaterialType materialType = materialTypeRepository.findByMaterialType(stockOutRequestDTO.getMaterialType());
				if(materialType.getMaterialType() != null) {
					stockOut.setMaterial(materialType.getMaterialType());
				}
				if(materialType.getMaterialId() != null) {
					List<Object[]> materialGrade = materialGradeRepository.getByMaterialId(Long.valueOf(materialType.getMaterialId()));
					stockOut.setGrade(materialGrade.get(0)[1].toString());
				}
			}
			stockOut.setGross(stockOutRequestDTO.getGross());
			stockOut.setNetwt(stockOutRequestDTO.getNetWeight());
			stockOut.setVechileNumber(stockOutRequestDTO.getVehicleNumber());
			stockOut.setVechileType(stockOutRequestDTO.getVehicleType());
//			System.out.println(stockOutRequestDTO.getTransporter()+"========stockOutRequestDTO.getTransporter()");
//			if(stockOutRequestDTO.getTransporter() != null) {
//				Optional<Transport> transport = transportRepository.findByTransportName(stockOutRequestDTO.getTransporter());
//				System.out.println(transport.get()+"========transport.get()");
//
//				if(transport.isPresent()) {
//					stockOut.setTransport(transport.get());
//				}
//			}
			
			System.out.println(stockOutRequestDTO.getTransporter()+"=======stockOutRequestDTO.getTransporter()");
			stockOut.setTransport(stockOutRequestDTO.getTransporter());

//			if(stockOutRequestDTO.getFromPlants() != null) {
//				Optional<StockIn> stocOptional = stockInRepository.findByPlantAndSiteType(stockOutRequestDTO.getFromPlants(), "plant");
//				if(stocOptional.isPresent()) {
//					stockOut.setStockInPlant(stocOptional.get());
//				}
//			}
			stockOut.setStockInPlant(stockOutRequestDTO.getFromPlants());

//			if(stockOutRequestDTO.getToSites() != null) {
//				Optional<StockIn> stocOptional1 = stockInRepository.findBySiteCodeAndSiteType(stockOutRequestDTO.getToSites(), "site");
//				if(stocOptional1.isPresent()) {
//					stockOut.setStockInSite(stocOptional1.get());
//				}
//			}
			stockOut.setStockInSite(stockOutRequestDTO.getToSites());

			stockOut.setAdvToDriver(Double.valueOf(stockOutRequestDTO.getAdvanceToDriver().toString()));
			stockOut.setBalanceAmount(Double.valueOf(stockOutRequestDTO.getBalanceAmount().toString()));
			stockOutRepository.save(stockOut);
		}catch(Exception e) {
			throw new RuntimeException(e);
		}
	}
	
	public List<StockInResponse> fetchAllStocks() {
        List<StockIn> stockHeaders = stockInRepository.findAll();

        return stockHeaders.stream().map(stock -> {
            List<StockDetailResponse> detailResponses = stock.getStockDetails().stream()
                    .map(d -> new StockDetailResponse(d.getGrade(), d.getQuantity()))
                    .collect(Collectors.toList());

            return new StockInResponse(
                    stock.getStockInId(),
                    stock.getPlant(),
                    stock.getMaterialType(),
                    stock.getVendor(),
                    stock.getTotalAmount(),
                    stock.getAdvance(),
                    stock.getBalance(),
                    stock.getSupervisor(),
                    stock.getDate(),
                    stock.getSiteCode(),
                    detailResponses
            );
        }).collect(Collectors.toList());
    }
	
	public List<StockInResponse> fetchAllStocksBySiteType(String siteType) {
		List<StockIn> stockHeaders = new ArrayList<>();
		
		if(siteType.equals("") || siteType == null) {
			throw new RuntimeException("SiteType is required");
		}
		if(siteType.equalsIgnoreCase("site")) {
			stockHeaders = stockInRepository.findAllWithSiteCode();
		}else if(siteType.equalsIgnoreCase("plant")) {
			stockHeaders = stockInRepository.findAllWithPlant();
		}

        return stockHeaders.stream().map(stock -> {
            List<StockDetailResponse> detailResponses = stock.getStockDetails().stream()
                    .map(d -> new StockDetailResponse(d.getGrade(), d.getQuantity()))
                    .collect(Collectors.toList());
            int quantity = stock.getQuantity() != null 
                    ? stock.getQuantity().intValue() 
                    : 0;

            return new StockInResponse(
                    stock.getStockInId(),
                    stock.getPlant(),
                    stock.getMaterialType(),
                    stock.getVendor(),
                    stock.getTotalAmount(),
                    stock.getAdvance(),
                    stock.getBalance(),
                    stock.getSupervisor(),
                    stock.getDate(),
                    stock.getSiteCode(),
                    detailResponses,stock.getGrossWeight(),stock.getTareWeight(),stock.getNetWeight(),quantity,stock.getRate()
            );
        }).collect(Collectors.toList());
    }
	
	public List<StockOutResponseDTO> fetchAllStocksOut() {
        List<StockOut> stockHeaders = stockOutRepository.findAll();
        List<StockOutResponseDTO>  lisOutResponseDTOs = stockHeaders.stream().map(stock -> {
        	StockOutResponseDTO stockOutResponseDTO = new StockOutResponseDTO();
        	stockOutResponseDTO.setStockOutId(stock.getStockOutId());
        	stockOutResponseDTO.setAdvanceToDriver(BigDecimal.valueOf(stock.getAdvToDriver()));
        	stockOutResponseDTO.setBalanceAmount(BigDecimal.valueOf(stock.getBalanceAmount()));
        	stockOutResponseDTO.setStockOut(stock.getStockOut());
        	stockOutResponseDTO.setGrade(stock.getGrade());
        	stockOutResponseDTO.setGross(stock.getGross());
        	stockOutResponseDTO.setDate(stock.getDate());
        	stockOutResponseDTO.setDcNumber(stock.getDcNumber());
        	stockOutResponseDTO.setMaterialType(stock.getMaterial());
        	stockOutResponseDTO.setNetWeight(stock.getNetwt());
        	stockOutResponseDTO.setVehicleNumber(stock.getVechileNumber());
        	stockOutResponseDTO.setVehicleType(stock.getVechileType());
        	stockOutResponseDTO.setTarWeight(stock.getTarWeight());
        	stockOutResponseDTO.setQuanity(stock.getQuanity());
//        	Optional<Transport> optionalTrans = transportRepository.findByTransportId(Long.valueOf(stock.getTransport().getTransportId().toString()));
//        	stockOutResponseDTO.setTransporter(optionalTrans.get().getTransporterName());
        	stockOutResponseDTO.setTransporter(stock.getTransport());
        	stockOutResponseDTO.setFromPlants(stock.getStockInPlant());
        	stockOutResponseDTO.setToSites(stock.getStockInSite());
        	return stockOutResponseDTO;
        }).collect(Collectors.toList());
        return lisOutResponseDTOs;
    }
}
