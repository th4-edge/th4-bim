package com.th4.edge.bim.cost.context;

import com.th4.edge.bim.cost.UpgradeQuote;
import com.th4.edge.bim.cost.UpgradeQuoteCalculator;
import com.th4.edge.bim.cost.configure.UpgradeMode;
import com.th4.edge.bim.cost.configure.UpgradeType;
import com.th4.edge.framework.core.annotation.Note;
import com.th4.edge.framework.exception.DefinedException;
import com.th4.edge.framework.exception.ErrorCode;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Collection;


@Component
public class DefaultUpgradeQuoteCalculator implements UpgradeQuoteCalculator {

    @Note("出现多个增值选项报价，请检查增加报价信息。")
    private ErrorCode optionalIsRepeating;

    @Note("增值报价找不到对应的增值信息,请核对后重试")
    private ErrorCode upgradeIsUnDefined;

    @Note("增值报价找不到对应的估算数量,无法进行增值报价")
    private ErrorCode measureIsUnDefined;

    @Override
    public BigDecimal calculate(Collection<UpgradeQuote> upgradeQuotes) {
        boolean isOptionalRepeating = false;
        BigDecimal amount = new BigDecimal(0);
        if(upgradeQuotes!=null) {
            for (UpgradeQuote upgradeQuote : upgradeQuotes) {
                if (upgradeQuote.getUpgrade() == null) {
                    throw new DefinedException(upgradeIsUnDefined);
                }
                if (UpgradeType.Optional.equals(upgradeQuote.getUpgrade().getType())) {
                    if (isOptionalRepeating) {
                        throw new DefinedException(optionalIsRepeating);
                    }
                    isOptionalRepeating = true;
                }
                if (UpgradeMode.TotalPrice.equals(upgradeQuote.getUpgrade().getMode())) {
                    upgradeQuote.setAmount(upgradeQuote.getUpgrade().getPrice());

                }
                if (UpgradeMode.UnitPrice.equals(upgradeQuote.getUpgrade().getMode())) {
                    if (upgradeQuote.getMeasure() == null) {
                        throw new DefinedException(measureIsUnDefined);
                    }
                    upgradeQuote.setAmount(upgradeQuote.getMeasure().multiply(upgradeQuote.getUpgrade().getPrice()));
                }
                amount = amount.add(upgradeQuote.getAmount());
            }
        }
        return amount;
    }

    @Override
    public BigDecimal cost(Collection<UpgradeQuote> upgradeQuotes) {
        boolean isOptionalRepeating = false;
        BigDecimal amount = new BigDecimal(0);
        if(upgradeQuotes!=null) {
            for (UpgradeQuote upgradeQuote : upgradeQuotes) {
                if (upgradeQuote.getUpgrade() == null) {
                    throw new DefinedException(upgradeIsUnDefined);
                }
                if (UpgradeType.Optional.equals(upgradeQuote.getUpgrade().getType())) {
                    if (isOptionalRepeating) {
                        throw new DefinedException(optionalIsRepeating);
                    }
                    isOptionalRepeating = true;
                }
                if (UpgradeMode.TotalPrice.equals(upgradeQuote.getUpgrade().getMode())) {
                    upgradeQuote.setCost(upgradeQuote.getUpgrade().getCost());

                }
                if (UpgradeMode.UnitPrice.equals(upgradeQuote.getUpgrade().getMode())) {
                    if (upgradeQuote.getMeasure() == null) {
                        throw new DefinedException(measureIsUnDefined);
                    }
                    upgradeQuote.setCost(upgradeQuote.getMeasure().multiply(upgradeQuote.getUpgrade().getCost()));
                }
                amount = amount.add(upgradeQuote.getCost());
            }
        }
        return amount;
    }
}
