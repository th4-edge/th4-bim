package com.th4.edge.bim.pack.context;

import com.th4.edge.bim.cost.PriceCalculator;
import com.th4.edge.bim.pack.model.GiftPack;
import com.th4.edge.bim.pack.repository.GiftPackRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Component
public class GiftPackCalculator {

    private final GiftPackRepository giftPackRepository;

    private final PriceCalculator priceCalculator;

    public GiftPackCalculator(GiftPackRepository giftPackRepository, PriceCalculator priceCalculator) {
        this.giftPackRepository = giftPackRepository;
        this.priceCalculator = priceCalculator;
    }

    @Transactional
    public void calculate(GiftPack giftPack){
        giftPack.setCost(BigDecimal.ZERO);
        if(giftPack.getItems()!=null) {
            giftPack.getItems().forEach(giftItem -> {
                giftItem.getMaterials().forEach((material, measure) -> {
                    giftPack.setCost(giftPack.getCost().add(priceCalculator.cost(material.getPrice(),material.getPriceType(),measure)));
                });
                giftItem.getConstructions().forEach((construction, measure) -> {
                    giftPack.setCost(giftPack.getCost().add(priceCalculator.cost(construction.getPrice(),construction.getPriceType(),measure)));
                });
            });
        }
        //giftPack.setCost(giftPack.getCost().multiply(giftPack.getDiscount()));
        giftPackRepository.save(giftPack);
    }
}
