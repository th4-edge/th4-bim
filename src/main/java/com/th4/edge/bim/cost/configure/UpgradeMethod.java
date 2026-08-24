package com.th4.edge.bim.cost.configure;

import com.th4.edge.framework.core.Attribute;

/***
 * 计量方式
 *
 */
public enum UpgradeMethod implements Attribute<String> {
    Inherit("延续计量"),
    Anew("重新计量");

    private final String name;

    UpgradeMethod(String name) {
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
