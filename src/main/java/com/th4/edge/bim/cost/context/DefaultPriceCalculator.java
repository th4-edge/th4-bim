package com.th4.edge.bim.cost.context;

import com.th4.edge.bim.cost.PriceCalculator;
import com.th4.edge.bim.cost.configure.PriceType;
import com.th4.edge.bim.cost.model.Price;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DefaultPriceCalculator implements PriceCalculator {
    @Override
    public BigDecimal calculate(Price price, PriceType priceType, BigDecimal measure) {
        if(priceType!=null&&price!=null&&measure!=null){
            if(PriceType.Part.equals(priceType)){
                return measure.multiply(price.getMaterial().add(price.getManual()));
            }
            if(PriceType.Total.equals(priceType)){
                return measure.multiply(price.getTotal());
            }
        }
        return BigDecimal.ZERO;
    }

    @Override
    public BigDecimal cost(Price price, PriceType priceType, BigDecimal measure) {
        if(priceType!=null&&price!=null&&measure!=null&&measure.compareTo(BigDecimal.ZERO)>0){
            return price.getCost().multiply(measure);
        }
        return BigDecimal.ZERO;
    }
}
