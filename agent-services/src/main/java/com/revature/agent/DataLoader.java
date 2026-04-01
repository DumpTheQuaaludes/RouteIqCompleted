package com.revature.agent;

import com.revature.agent.entity.Agent;
import com.revature.agent.entity.CallCategory;
import com.revature.agent.enums.AgentStatus;
import com.revature.agent.repository.AgentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Component

public class DataLoader implements CommandLineRunner
{
    private final AgentRepository agentRepository;

    public DataLoader(AgentRepository agentRepository)
    {
        this.agentRepository = agentRepository;
    }

    @Override
    @Transactional
    public void run (String... args) throws Exception
    {
        Agent a1 = new Agent("Alice", AgentStatus.AVAILABLE, Set.of(CallCategory.TECHNICAL, CallCategory.GENERAL));
        Agent a2 = new Agent("Bob", AgentStatus.AVAILABLE, Set.of(CallCategory.BILLING, CallCategory.GENERAL));
        Agent a3 = new Agent("Carol", AgentStatus.AVAILABLE, Set.of(CallCategory.SALES, CallCategory.BILLING));
        Agent a4 = new Agent("David", AgentStatus.ON_CALL, Set.of(CallCategory.TECHNICAL));
        Agent a5 = new Agent("Eve", AgentStatus.OFFLINE, Set.of(CallCategory.GENERAL));

        agentRepository.save(a1);
        agentRepository.save(a2);
        agentRepository.save(a3);
        agentRepository.save(a4);
        agentRepository.save(a5);

        //System.out.println(agentRepository.findByStatusAndCategoriesContaining(AgentStatus.AVAILABLE, CallCategory.GENERAL));
    }

}
