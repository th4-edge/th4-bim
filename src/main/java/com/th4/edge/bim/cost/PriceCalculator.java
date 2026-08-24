package com.th4.edge.bim.cost;

import com.th4.edge.bim.cost.configure.PriceType;
import com.th4.edge.bim.cost.model.Price;

public interface PriceCalculator {

    /***
     * 计价
     * @param price 价格
     * @param priceType 类型
     * @param measure 计量
     * @return 价格
     */
    java.math.BigDecimal calculate(Price price, PriceType priceType, java.math.BigDecimal measure);


    /***
     * 成本
     * @param price 价格
     * @param priceType 类型
     * @param measure 计量
     * @return 价格
     */
    java.math.BigDecimal cost(Price price, PriceType priceType, java.math.BigDecimal measure);

}
