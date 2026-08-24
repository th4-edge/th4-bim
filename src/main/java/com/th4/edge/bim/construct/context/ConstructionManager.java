package com.th4.edge.bim.construct.context;

import com.th4.edge.bim.construct.model.Construction;
import com.th4.edge.bim.construct.model.Modular;
import com.th4.edge.bim.construct.repository.ConstructionRepository;
import com.th4.edge.bim.construct.repository.ModularRepository;
import com.th4.edge.framework.context.Initializer;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.ArrayList;
import java.util.stream.Collectors;

@Component
public class ConstructionManager implements Initializer {

    private final ConstructionRepository constructionRepository;

    private final ModularRepository modularRepository;

    private final TransactionTemplate transactionTemplate;


    public ConstructionManager(ConstructionRepository constructionRepository, ModularRepository modularRepository, TransactionTemplate transactionTemplate) {
        this.constructionRepository = constructionRepository;
        this.modularRepository = modularRepository;
        this.transactionTemplate = transactionTemplate;
    }


    @Override
    public void initialize() {
        transactionTemplate.executeWithoutResult(status -> {
            try {
                Modular modular = modularRepository.findById(14L).get();
                if(modular!=null){
                    if(!constructionRepository.existsByModular(modular)){
                        Modular m=new Modular();
                        m.setModId(9L);
                        constructionRepository.findByModular(m).forEach(item -> {
                            Construction construction=new Construction();
                            construction.setModular(modular);
                            construction.setName(item.getName());
                            construction.setCode(item.getCode());
                            construction.setCriterions(new java.util.ArrayList<>(item.getCriterions()));
                            construction.setImages(new java.util.ArrayList<>(item.getImages()));
                            construction.setPrice(item.getPrice());
                            construction.setPriceType(item.getPriceType());
                            construction.setSpaceTypes(new java.util.HashSet<>(item.getSpaceTypes()));
                            construction.setTips(new ArrayList<>(item.getTips()));
                            construction.setUnit(item.getUnit());
                            construction.setUpgrades(new ArrayList<>(item.getUpgrades()));
                            constructionRepository.save(construction);
                        });
                    }
                }
            }catch (Exception e){
                //
            }
        });
    }
}
