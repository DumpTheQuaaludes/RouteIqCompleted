package com.revature.agent.service;

import com.revature.agent.entity.Agent;
import com.revature.agent.entity.CallCategory;
import com.revature.agent.enums.AgentStatus;
import com.revature.agent.repository.AgentRepository;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AgentService
{
    private final AgentRepository agentRepository;
    private final RestTemplate restTemplate;

    public AgentService(AgentRepository agentRepository)
    {
        this.agentRepository = agentRepository;
        this.restTemplate = new RestTemplate();
    }

    // 1. Get all the agents
    public List<Agent> getAllAgents()
    {
        List<Agent> agents = agentRepository.findAll();
        System.out.println(agents);
        return agents;
    }

    // 2. get a single agent by their ID
    public Agent getAgentById(Long id)
    {
        Agent agent = agentRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatusCode.valueOf(404)));
        System.out.println("FINDING AGENT: " + agent);
        return agent;
    }

    // 3. Find all available agents for a given category
    public List<Agent> getAvailableAgentsByCategory(CallCategory category)
    {
        List<Agent> agents = agentRepository.findByStatusAndCategoriesContaining(AgentStatus.AVAILABLE, category);
        System.out.println("FINDING AVAILABLE AGENT" + agents);
        return agents;
    }

    // 4. Update status of an agent
    public void updateStatus(Long id, AgentStatus status)
    {
        Agent agent = getAgentById(id);
        agent.setStatus(status);

        System.out.println("UPDATING INFO: " + agent);
        agentRepository.save(agent);
    }

    // 5. Creates an agent (seeding and admin use)
    public Agent createAgent(Agent agent)
    {
        agent.setStatus(AgentStatus.AVAILABLE);

        System.out.println("ADDING AGENT: " + agent);
        return agentRepository.save(agent);
    }

}
