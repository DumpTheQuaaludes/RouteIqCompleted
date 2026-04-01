package com.revature.routing.repository;

import com.revature.routing.entity.InboundCall;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InboundCallRepository extends JpaRepository<InboundCall, Long>
{
}
