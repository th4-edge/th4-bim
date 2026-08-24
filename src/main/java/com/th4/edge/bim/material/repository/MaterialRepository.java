package com.th4.edge.bim.material.repository;

import com.th4.edge.bim.material.model.Brand;
import com.th4.edge.bim.material.model.Category;
import com.th4.edge.bim.material.model.Material;
import com.th4.edge.framework.data.jpa.repository.JpaRepository;

public interface MaterialRepository extends JpaRepository<Material, Long> {

    java.util.List<Material> findByBrand(Brand brand);

    java.util.List<Material> findByCategory(Category category);
}
