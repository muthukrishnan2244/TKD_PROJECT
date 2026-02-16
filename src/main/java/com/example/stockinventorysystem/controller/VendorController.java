package com.example.stockinventorysystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockinventorysystem.dto.MessageResponse;
import com.example.stockinventorysystem.dto.VendorRequest;
import com.example.stockinventorysystem.dto.VendorResponseDTO;
import com.example.stockinventorysystem.repository.VendorRepository;
import com.example.stockinventorysystem.service.VendorService;

@CrossOrigin
@RestController
@RequestMapping("/api/vendor")
public class VendorController {
	
	@Autowired
	private VendorService vendorService;
	@Autowired
	private VendorRepository vendorRepository;
	

	@PostMapping("/save")
	public ResponseEntity<VendorResponseDTO> saveVendor(@RequestBody VendorRequest dto) {
	    return ResponseEntity.ok(vendorService.saveVendor(dto));
	}
	
	@PutMapping("/update")
	public ResponseEntity<VendorResponseDTO> updateVendor(@RequestBody VendorRequest dto) {
	    return ResponseEntity.ok(vendorService.updateVendor(dto));
	}

	
	 @GetMapping
	    public ResponseEntity<List<VendorResponseDTO>> getAllVendors() {
	        return ResponseEntity.ok(vendorService.getAllVendors());
	    }
	 
	 @DeleteMapping("/{id}")
	    //@PreAuthorize("hasRole('ADMIN')")
	    public ResponseEntity<?> deleteVendor(@PathVariable Long id) {
	        return vendorRepository.findById(id)
	                .map(vendor -> {
	                	vendorRepository.delete(vendor);
	                    return ResponseEntity.ok(new MessageResponse("Vendor record deleted successfully"));
	                })
	                .orElse(ResponseEntity.notFound().build());
	    }
}
