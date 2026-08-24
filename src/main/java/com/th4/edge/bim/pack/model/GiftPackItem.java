package com.th4.edge.bim.pack.model;

import com.th4.edge.bim.configure.SpaceType;
import com.th4.edge.bim.configure.Unit;
import com.th4.edge.framework.core.annotation.Note;
import com.th4.edge.framework.data.jpa.annotation.Model;
import com.th4.edge.framework.data.jpa.keyword.annotation.Keyword;
import com.th4.edge.framework.data.name.annotation.Name;
import jakarta.persistence.*;


@Note("套餐差项")
@Model
@Entity
@Table(name = "bim_pack_gift_pack_item")
public class GiftPackItem {

    @Note("标准索引")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long itemId;


    @Note("项目名称")
    @Name
    @Keyword
    @Column(length = 128,nullable = false)
    private String name;

    @Note("计价单位")
    @Enumerated(EnumType.STRING)
    @Column(length = 32,nullable = false)
    private Unit unit=Unit.Area;


    @Note("计价空间类型")
    @ElementCollection
    @Enumerated(EnumType.STRING)
    @JoinTable(name = "bim_pack_gift_pck_item_space_types")
    @Column(length = 32)
    private java.util.List<SpaceType> spaceTypes;

    @Note("优先级")
    @Column
    private Integer priority=0;


    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Unit getUnit() {
        return unit;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    public java.util.List<SpaceType> getSpaceTypes() {
        return spaceTypes;
    }

    public void setSpaceTypes(java.util.List<SpaceType> spaceTypes) {
        this.spaceTypes = spaceTypes;
    }

    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }
}
