package com.th4.edge.bim.material.context;

import com.th4.edge.bim.material.model.Category;
import com.th4.edge.bim.material.model.Material;
import com.th4.edge.bim.material.repository.MaterialRepository;
import com.th4.edge.bim.material.repository.SeriesRepository;
import com.th4.edge.framework.context.Initializer;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionTemplate;

@Component
public class MaterialManager implements Initializer {

    private final MaterialRepository materialRepository;

    private final SeriesRepository seriesRepository;

    private final TransactionTemplate transactionTemplate;

    public MaterialManager(MaterialRepository materialRepository, SeriesRepository seriesRepository, TransactionTemplate transactionTemplate) {
        this.materialRepository = materialRepository;
        this.seriesRepository = seriesRepository;
        this.transactionTemplate = transactionTemplate;
    }


    @Override
    public void initialize() {
        transactionTemplate.executeWithoutResult(status -> {
            materialRepository.findAll().forEach(material -> {
                if(seriesRepository.countByBrand(material.getBrand())>1){
                    material.setName(material.getBrand().getName().concat(material.getSeries().getName()).concat(material.getSpec().getSpec()));
                }else {
                    material.setName(material.getBrand().getName().concat(material.getSpec().getSpec()));
                }
                materialRepository.save(material);
            });
        });
    }
}
