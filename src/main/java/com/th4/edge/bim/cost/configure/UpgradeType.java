package com.th4.edge.bim.cost.configure;

import com.th4.edge.framework.core.Attribute;

/***
 * 选项
 * 增项
 */
public enum UpgradeType implements Attribute<String> {

    Addition("增项"),
    Optional("选项");
    private final String name;

    UpgradeType(String name) {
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
