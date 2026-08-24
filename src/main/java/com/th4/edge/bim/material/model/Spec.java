package com.th4.edge.bim.material.model;

import com.th4.edge.framework.core.annotation.Note;

import jakarta.persistence.*;

@Embeddable
public class Spec {

    @Note("规格")
    @Column(length = 32, nullable = false)
    private String spec;

    @Note("图标")
    @Column(length = 128)
    private String icon;

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }
}
