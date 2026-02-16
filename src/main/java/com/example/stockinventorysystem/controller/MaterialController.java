package com.example.stockinventorysystem.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockinventorysystem.dto.AttendanceRequest;
import com.example.stockinventorysystem.dto.MaterialGradeResponse;
import com.example.stockinventorysystem.dto.MaterialTypeRequest;
import com.example.stockinventorysystem.dto.MaterialTypeResponseDTO;
import com.example.stockinventorysystem.model.MaterialType;
import com.example.stockinventorysystem.service.MaterialService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin
@RequestMapping("/api/material")
public class MaterialController {

	private final MaterialService materialService;
	
	
	
    public MaterialController(MaterialService materialService) {
		super();
		this.materialService = materialService;
	}


    @PostMapping
	public ResponseEntity<?> createMaterialType(@Valid @RequestBody MaterialTypeRequest materialTypeRequest) {
	    materialService.saveMaterialType(materialTypeRequest);
	    Map<String, Object> response = new HashMap<>();
	    response.put("status", "success");
	    response.put("message", "Material Type created successfully");
	   return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping("/grade")
    public ResponseEntity<?> fetchMaterialsGradeByMatType(@RequestParam String materialType){
       List<MaterialGradeResponse> materialGrade = materialService.fetchMaterialsGradeByMatType(materialType);
 	   return ResponseEntity.status(HttpStatus.OK).body(materialGrade);
    }
    
    @GetMapping("/gradeUnit")
    public ResponseEntity<?> fetchMaterialsGradeUnitByMatType(@RequestParam String materialType){
       List<MaterialGradeResponse> materialGrade = materialService.fetchMaterialsGradeUnitByMatType(materialType);
 	   return ResponseEntity.status(HttpStatus.OK).body(materialGrade);
    }
    
    @GetMapping
    public ResponseEntity<?> fetchAllMaterialType(){
       List<MaterialGradeResponse> materialGrade = materialService.fetchAllMaterialType();
 	   return ResponseEntity.status(HttpStatus.OK).body(materialGrade);
    }
    
    @GetMapping("/bytype")
    public ResponseEntity<?> fetchAllMaterialTypeByType(@RequestParam String type){
       List<MaterialTypeResponseDTO> materialGrade = materialService.fetchAllMaterialTypeByType(type);
 	   return ResponseEntity.status(HttpStatus.OK).body(materialGrade);
    }
    

}
