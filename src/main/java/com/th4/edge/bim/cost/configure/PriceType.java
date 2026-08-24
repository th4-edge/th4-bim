package com.th4.edge.bim.cost.configure;

import com.th4.edge.framework.core.Attribute;

/***
 * 分项
 * 总包
 */
public enum PriceType implements Attribute<String> {
    Part("分项"),
    Total("总包");

    private final String name;

    PriceType(String name) {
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
