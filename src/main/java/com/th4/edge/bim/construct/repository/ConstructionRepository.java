package com.th4.edge.bim.construct.repository;

import com.th4.edge.bim.construct.model.Construction;
import com.th4.edge.bim.construct.model.Modular;
import com.th4.edge.framework.data.jpa.repository.JpaRepository;

public interface ConstructionRepository extends JpaRepository<Construction, Long> {

    boolean existsByModular(Modular modular);

    java.util.List<Construction> findByModular(Modular modular);
}
