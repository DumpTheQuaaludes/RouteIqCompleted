package com.revature.agent.repository;

import com.revature.agent.entity.Agent;
import com.revature.agent.entity.CallCategory;
import com.revature.agent.enums.AgentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AgentRepository extends JpaRepository<Agent, Long>
{
    @Query("""
        SELECT a FROM Agent a
        JOIN a.categories c
        WHERE a.status = :status AND c = :category
    """)
    List<Agent> findByStatusAndCategoriesContaining(@Param("status") AgentStatus status, @Param("category") CallCategory category);
}
