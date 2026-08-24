package com.th4.edge.bim.cost;

import com.th4.edge.bim.cost.model.Upgrade;

public interface UpgradeQuote {

    Upgrade getUpgrade();

    java.math.BigDecimal getCost();

    void setCost(java.math.BigDecimal cost);

    java.math.BigDecimal getMeasure();

    void setAmount(java.math.BigDecimal amount);

    java.math.BigDecimal getAmount();
}
