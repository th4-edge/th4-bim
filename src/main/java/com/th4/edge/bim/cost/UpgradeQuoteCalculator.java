package com.th4.edge.bim.cost;

public interface UpgradeQuoteCalculator {

    /***
     * 增值计价
     * @param upgradeQuotes 增值服务报价
     * @return 增值服务费用
     */
    java.math.BigDecimal calculate(java.util.Collection<UpgradeQuote> upgradeQuotes);

    /**
     * 增值成本
     * @param upgradeQuotes 增值成本报价
     * @return 增值成本
     */
    java.math.BigDecimal cost(java.util.Collection<UpgradeQuote> upgradeQuotes);


}
