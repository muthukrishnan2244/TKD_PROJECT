package com.example.stockinventorysystem.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.stockinventorysystem.dto.MaterialGradeDTO;
import com.example.stockinventorysystem.dto.MaterialGradeResponse;
import com.example.stockinventorysystem.dto.MaterialTypeRequest;
import com.example.stockinventorysystem.dto.MaterialTypeResponseDTO;
import com.example.stockinventorysystem.model.MaterialGrade;
import com.example.stockinventorysystem.model.MaterialType;
import com.example.stockinventorysystem.model.MaterialUnit;
import com.example.stockinventorysystem.repository.MaterialGradeRepository;
import com.example.stockinventorysystem.repository.MaterialTypeRepository;
import com.example.stockinventorysystem.repository.MaterialUnitRepository;

@Service
public class MaterialService {

	private final MaterialTypeRepository materialTypeRepo;
    private final MaterialGradeRepository gradeRepo;
    private final MaterialUnitRepository unitRepo;
    
	public MaterialService(MaterialTypeRepository materialTypeRepo, MaterialGradeRepository gradeRepo,
			MaterialUnitRepository unitRepo) {
		super();
		this.materialTypeRepo = materialTypeRepo;
		this.gradeRepo = gradeRepo;
		this.unitRepo = unitRepo;
	}
    @Transactional
	public void saveMaterialType(MaterialTypeRequest materialTypeRequest) {
		try {
			MaterialType materialType = new MaterialType();
			List<MaterialGrade> materialGrades = new ArrayList<>();
			List<MaterialUnit>  materialUnits = new ArrayList<>();
			materialType.setMaterialType(materialTypeRequest.getMaterialType());
			if(!materialTypeRequest.getMaterialGrade().equals("") && materialTypeRequest.getMaterialGrade() != null) {
				for(String matGrade:materialTypeRequest.getMaterialGrade()) {
					MaterialGrade materialGrade = new MaterialGrade();
					materialGrade.setGrade(matGrade);
					materialGrade.setMaterialType(materialType);
					materialGrades.add(materialGrade);
				}
			}
			if(!materialTypeRequest.getMaterialUnit().equals("") && materialTypeRequest.getMaterialUnit() != null) {
				for(String matUnit:materialTypeRequest.getMaterialUnit()) {
					MaterialUnit materialUnit = new MaterialUnit();
					materialUnit.setUnitName(matUnit);
					materialUnit.setMaterialType(materialType);
					materialUnits.add(materialUnit);
				}
			}
			materialType.setGrades(materialGrades);
			materialType.setUnits(materialUnits);
			System.out.println(materialTypeRequest.getType()+"===========materialTypeRequest.getType()");
			materialType.setType(materialTypeRequest.getType());
			materialTypeRepo.save(materialType);
		}catch(Exception e) {
			throw new RuntimeException(e);
		}
	}
    
    public List<MaterialGradeResponse> fetchMaterialsGradeByMatType(String materialType) {
    	try {
    		MaterialType materType = materialTypeRepo.findByMaterialType(materialType);
    		List<Object[]> materialGradeData = gradeRepo.getByMaterialId(materType.getMaterialId());
    		List<MaterialGradeResponse> responseList = materialGradeData.stream()
    		            .map(e -> new MaterialGradeResponse(
    		                    Long.valueOf(e[0].toString()), 
    		                    e[1].toString()
    		            ))
    		            .collect(Collectors.toList());

    		      return responseList;
    	}catch(Exception e) {
    		throw new RuntimeException(e);
    	}
    }
    
    public List<MaterialGradeResponse> fetchMaterialsGradeUnitByMatType(String materialType) {
    	try {
    		MaterialType materType = materialTypeRepo.findByMaterialType(materialType);
    		List<Object[]> materialGradeData = unitRepo.getByMaterialId(materType.getMaterialId());
    		List<MaterialGradeResponse> responseList = materialGradeData.stream()
    		            .map(e -> new MaterialGradeResponse(
    		                    Long.valueOf(e[0].toString()), 
    		                    e[1].toString()
    		            ))
    		            .collect(Collectors.toList());

    		      return responseList;
    	}catch(Exception e) {
    		throw new RuntimeException(e);
    	}
    }
    
    public List<MaterialGradeResponse> fetchAllMaterialType(){
    	try {
    		List<MaterialType> listMaterialTypes = materialTypeRepo.findAllList();
    		List<MaterialGradeResponse> listGradeResponses = listMaterialTypes.stream()
    			    .map(e -> {
    			        MaterialGradeResponse materialGradeResponse = new MaterialGradeResponse();
    			        materialGradeResponse.setGradeId(e.getMaterialId());
    			        materialGradeResponse.setGrade(e.getMaterialType());
    			        return materialGradeResponse; // ✅ must return this
    			    })
    			    .collect(Collectors.toList());

    		return listGradeResponses;
    	}catch(Exception e) {
    		throw new RuntimeException(e);
    	}
    }
    
    public List<MaterialTypeResponseDTO> fetchAllMaterialTypeByType(String type) {
System.out.println(type+"=======type");
        return materialTypeRepo.findByType(type)
                .stream()
                .map(mt -> {
                    MaterialTypeResponseDTO dto = new MaterialTypeResponseDTO();

                    dto.setMaterialType(mt.getMaterialType());

                    // ✅ FIX 1: Proper unit mapping with terminal operation
                    List<String> units = mt.getUnits()
                            .stream()
                            .map(u -> u.getUnitName())
                            .toList();
                    dto.setUnits(units);

                    // ✅ Grades mapped correctly (already fine)
                    List<MaterialGradeDTO> gradeDTOs = mt.getGrades()
                            .stream()
                            .map(g -> {
                                MaterialGradeDTO gd = new MaterialGradeDTO();
                                gd.setMaterialGradeId(g.getMaterialGradeId());
                                gd.setGrade(g.getGrade());
                                return gd;
                            })
                            .toList();

                    dto.setGrades(gradeDTOs);

                    return dto;
                })
                .toList();
    }


}
