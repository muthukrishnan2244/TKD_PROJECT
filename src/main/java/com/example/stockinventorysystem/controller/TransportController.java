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
import com.example.stockinventorysystem.dto.TransportDTO;
import com.example.stockinventorysystem.dto.TransportResponseDTO;
import com.example.stockinventorysystem.model.Transport;
import com.example.stockinventorysystem.repository.TransportRepository;
import com.example.stockinventorysystem.service.TransportService;

@CrossOrigin
@RestController
@RequestMapping("/api/transports")
public class TransportController {

    private final TransportService transportService;
    @Autowired
    private TransportRepository transportRepository;

    public TransportController(TransportService transportService) {
        this.transportService = transportService;
    }
    
    @PostMapping
    public Transport createTransport(@RequestBody TransportDTO dto) {
        return transportService.saveTransport(dto);
    }
    
    @PutMapping
    public Transport updateTransport(@RequestBody TransportDTO dto) {
        return transportService.updateTransport(dto);
    }

    @GetMapping
    public List<TransportResponseDTO> getAllTransports() {
        return transportService.getAllTransports();
    }
    
    @DeleteMapping("/{id}")
    //@PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
        return transportRepository.findByTransportId(id)
                .map(transport -> {
                	transportRepository.delete(transport);
                    return ResponseEntity.ok(new MessageResponse("Transport record deleted successfully"));
                })
                .orElse(ResponseEntity.notFound().build());
    }

}
