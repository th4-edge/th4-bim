package com.th4.edge.bim.cost.configure;

import com.th4.edge.framework.core.Attribute;
import com.th4.edge.framework.core.annotation.Description;
import com.th4.edge.framework.core.annotation.Note;

@Note("计价模式")
@Description("指在增值服务中的计价模式，即是按单位进行计价还是总价计价")
public enum UpgradeMode implements Attribute<String> {
    UnitPrice("单位计价"),
    TotalPrice("总价计价");

    private final String name;

    UpgradeMode(String name) {
        this.name = name;
    }
    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getValue() {
        return toString();
    }
}
