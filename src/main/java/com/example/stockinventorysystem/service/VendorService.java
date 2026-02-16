package com.example.stockinventorysystem.service;

import java.util.List;
import java.util.function.Consumer;

import org.springframework.stereotype.Service;

import com.example.stockinventorysystem.dto.VendorRequest;
import com.example.stockinventorysystem.dto.VendorResponseDTO;
import com.example.stockinventorysystem.model.Vendor;
import com.example.stockinventorysystem.repository.VendorRepository;

import jakarta.transaction.Transactional;

@Service
public class VendorService {

    private final VendorRepository vendorRepository;

	public VendorService(VendorRepository vendorRepository) {
		super();
		this.vendorRepository = vendorRepository;
	}

    public VendorResponseDTO saveVendor(VendorRequest dto) {

        Vendor vendor = new Vendor();

        VendorResponseDTO vendorResponseDTO = new VendorResponseDTO();
        vendor.setDate(dto.getDate());
        vendor.setVendorName(dto.getVendorName());
        vendor.setContactName(dto.getContactName());
        vendor.setMaterialSupplied(dto.getMaterialSupplied());
        vendor.setSupplyType(dto.getSupplyType());
        vendor.setAdvance(dto.getAdvance());
        vendor.setTotalAmount(dto.getTotalAmount());
        vendor.setBalance(dto.getBalance());
        vendor.setInvoiceStatus(dto.getInvoiceStatus());
        vendor.setGstNumber(dto.getGstNumber());
        vendor.setModeOfPayment(dto.getModeOfPayment());
        vendor.setTransactionDetails(dto.getTransactionDetails());
        vendor.setTranscationId(dto.getTranscationId());
        vendor.setChequeNo(dto.getChequeNo());
        vendor.setBank(dto.getBank());
        vendor.setInvoiceNo(dto.getInvoiceNo());
        vendor.setContactNumber(dto.getContactNumber());
        vendor.setDateOfTranscation(dto.getDateOfTranscation());
        vendor.setAmount(dto.getAmount());
        vendor.setComments(dto.getComments());
        Vendor vendorData =vendorRepository.save(vendor);
        vendorResponseDTO.setDate(vendorData.getDate());
        vendorResponseDTO.setVendorName(vendorData.getVendorName());
        vendorResponseDTO.setContactName(vendorData.getContactName());
        vendorResponseDTO.setMaterialSupplied(vendorData.getMaterialSupplied());
        vendorResponseDTO.setSupplyType(vendorData.getSupplyType());
        vendorResponseDTO.setAdvance(vendorData.getAdvance());
        vendorResponseDTO.setTotalAmount(vendorData.getTotalAmount());
        vendorResponseDTO.setBalance(vendorData.getBalance());
        vendorResponseDTO.setInvoiceStatus(vendorData.getInvoiceStatus());
        vendorResponseDTO.setGstNumber(vendorData.getGstNumber());
        vendorResponseDTO.setModeOfPayment(vendorData.getModeOfPayment());
        vendorResponseDTO.setTransactionDetails(vendorData.getTransactionDetails());
        vendorResponseDTO.setTranscationId(vendorData.getTranscationId());
        vendorResponseDTO.setChequeNo(vendorData.getChequeNo());
        vendorResponseDTO.setBank(vendorData.getBank());
        vendorResponseDTO.setInvoiceNo(vendorData.getInvoiceNo());
        vendorResponseDTO.setContactNumber(vendorData.getContactNumber());
        vendorResponseDTO.setDateOfTranscation(vendorData.getDateOfTranscation());
        vendorResponseDTO.setAmount(vendorData.getAmount());
        vendorResponseDTO.setComments(vendorData.getComments());
        return vendorResponseDTO;
    }

    public List<VendorResponseDTO> getAllVendors() {
        List<Vendor> vendors = vendorRepository.getAllVendors();

        return vendors.stream()
                .map(this::mapToResponseDTO)
                .toList();
    }
    
    private VendorResponseDTO mapToResponseDTO(Vendor vendor) {
        VendorResponseDTO dto = new VendorResponseDTO();

        dto.setId(vendor.getId());
        dto.setVendorCode(vendor.getVendorCode());
        dto.setVendorName(vendor.getVendorName());
        dto.setContactName(vendor.getContactName());
        dto.setMaterialSupplied(vendor.getMaterialSupplied());
        dto.setSupplyType(vendor.getSupplyType());
        dto.setAdvance(vendor.getAdvance());
        dto.setTotalAmount(vendor.getTotalAmount());
        dto.setBalance(vendor.getBalance());
        dto.setInvoiceStatus(vendor.getInvoiceStatus());
        dto.setGstNumber(vendor.getGstNumber());

        dto.setModeOfPayment(
                vendor.getModeOfPayment() != null ? vendor.getModeOfPayment() : null
        );

        dto.setTransactionDetails(vendor.getTransactionDetails());
        dto.setBank(vendor.getBank());

        dto.setDate(
                vendor.getDate() != null ? vendor.getDate() : null
        );
        if(vendor.getChequeNo() !=null) {
            dto.setChequeNo(vendor.getChequeNo());
        }
        if(vendor.getTranscationId() !=null) {
            dto.setTranscationId(vendor.getTranscationId());
        }
        dto.setInvoiceNo(vendor.getInvoiceNo());
        dto.setContactNumber(vendor.getContactNumber());
        dto.setDateOfTranscation(vendor.getDateOfTranscation());
        dto.setAmount(vendor.getAmount());
        dto.setComments(vendor.getComments());
        return dto;
    }
    
    @Transactional
    public VendorResponseDTO updateVendor(VendorRequest dto) {

        // 1. Fetch existing Vendor
        Vendor vendor = vendorRepository.findById(dto.getId())
                .orElseThrow(() ->
                        new RuntimeException("Vendor not found with id: " + dto.getId())
                );

        // 2. Update only non-null fields
        setIfNotNull(dto.getDate(), vendor::setDate);
        setIfNotNull(dto.getVendorName(), vendor::setVendorName);
        setIfNotNull(dto.getContactName(), vendor::setContactName);
        setIfNotNull(dto.getMaterialSupplied(), vendor::setMaterialSupplied);
        setIfNotNull(dto.getSupplyType(), vendor::setSupplyType);
        setIfNotNull(dto.getAdvance(), vendor::setAdvance);
        setIfNotNull(dto.getTotalAmount(), vendor::setTotalAmount);
        setIfNotNull(dto.getBalance(), vendor::setBalance);
        setIfNotNull(dto.getInvoiceStatus(), vendor::setInvoiceStatus);
        setIfNotNull(dto.getGstNumber(), vendor::setGstNumber);
        setIfNotNull(dto.getModeOfPayment(), vendor::setModeOfPayment);
        setIfNotNull(dto.getTransactionDetails(), vendor::setTransactionDetails);
        setIfNotNull(dto.getBank(), vendor::setBank);
        setIfNotNull(dto.getChequeNo(), vendor::setChequeNo);
        setIfNotNull(dto.getTranscationId(), vendor::setTranscationId);

        setIfNotNull(dto.getInvoiceNo(), vendor::setInvoiceNo);

        setIfNotNull(dto.getContactNumber(), vendor::setTranscationId);
        setIfNotNull(dto.getDateOfTranscation(), vendor::setDateOfTranscation);
        setIfNotNull(dto.getAmount(), vendor::setAmount);
        setIfNotNull(dto.getComments(), vendor::setComments);

        // 3. Save updated entity
        Vendor updatedVendor = vendorRepository.save(vendor);

        // 4. Map to Response DTO
        return mapToVendorResponse(updatedVendor);
    }

    
    private VendorResponseDTO mapToVendorResponse(Vendor vendor) {

        VendorResponseDTO dto = new VendorResponseDTO();
        dto.setDate(vendor.getDate());
        dto.setVendorName(vendor.getVendorName());
        dto.setContactName(vendor.getContactName());
        dto.setMaterialSupplied(vendor.getMaterialSupplied());
        dto.setSupplyType(vendor.getSupplyType());
        dto.setAdvance(vendor.getAdvance());
        dto.setTotalAmount(vendor.getTotalAmount());
        dto.setBalance(vendor.getBalance());
        dto.setInvoiceStatus(vendor.getInvoiceStatus());
        dto.setGstNumber(vendor.getGstNumber());
        dto.setModeOfPayment(vendor.getModeOfPayment());
        dto.setTransactionDetails(vendor.getTransactionDetails());
        dto.setBank(vendor.getBank());
        if(vendor.getChequeNo() !=null) {
            dto.setChequeNo(vendor.getChequeNo());
        }
        if(vendor.getTranscationId() !=null) {
            dto.setTranscationId(vendor.getTranscationId());
        }
        dto.setInvoiceNo(vendor.getInvoiceNo());
        dto.setContactNumber(vendor.getContactNumber());
        dto.setDateOfTranscation(vendor.getDateOfTranscation());
        dto.setAmount(vendor.getAmount());
        dto.setComments(vendor.getComments());
        return dto;
    }

    
    
    private <T> void setIfNotNull(T value, Consumer<T> setter) {
        if (value != null) {
            setter.accept(value);
        }
    }


}
