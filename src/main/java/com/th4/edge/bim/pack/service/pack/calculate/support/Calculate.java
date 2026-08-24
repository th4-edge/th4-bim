package com.th4.edge.bim.pack.service.pack.calculate.support;

import com.th4.edge.bim.pack.context.GiftPackCalculator;
import com.th4.edge.bim.pack.model.GiftPack;
import com.th4.edge.framework.core.ScopeTypes;
import com.th4.edge.framework.core.annotation.Note;
import com.th4.edge.framework.data.jackson.annotation.IgnoreProperties;
import com.th4.edge.framework.data.jackson.annotation.Properties;
import com.th4.edge.framework.data.jpa.inject.annotation.ModelLoadInject;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Properties(
        ignore = {
                @IgnoreProperties(model = GiftPack.class,properties = {"items","measures","criterions","cost"})
        }
)
@Note("套餐成本计算")
@Service("dr/bim/pack/pack/calculate")
@Scope(ScopeTypes.PROTOTYPE)
public class Calculate implements com.th4.edge.bim.pack.service.pack.calculate.Calculate {

    private final GiftPackCalculator giftPackCalculator;

    public Calculate(GiftPackCalculator giftPackCalculator) {
        this.giftPackCalculator = giftPackCalculator;
    }

    @Override
    public GiftPack call(@ModelLoadInject GiftPack giftPack) {
        giftPackCalculator.calculate(giftPack);
        return giftPack;
    }
}
