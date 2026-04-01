package com.revature.agent.controller;

import com.revature.agent.entity.Agent;
import com.revature.agent.entity.CallCategory;
import com.revature.agent.enums.AgentStatus;
import com.revature.agent.service.AgentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agents")
public class AgentController
{

    private final AgentService agentService;

    public AgentController(AgentService agentService)
    {
        this.agentService = agentService;
    }

    @GetMapping
    public List<Agent> getAllAgents()
    {
        return agentService.getAllAgents();
    }

    @GetMapping("/{id}")
    public Agent getAgentById(@PathVariable Long id)
    {
        return agentService.getAgentById(id);
    }

    @GetMapping("/available")
    public List<Agent> getAvailableAgentsByCategory(@RequestParam CallCategory category)
    {
        return agentService.getAvailableAgentsByCategory(category);
    }

    @PutMapping("/{id}/status")
    public void updateAgentStatus(@PathVariable Long id, @RequestParam AgentStatus status)
    {
        agentService.updateStatus(id, status);
    }

    @PostMapping
    public Agent createAgent(@RequestBody Agent agent)
    {
        return agentService.createAgent(agent);
    }

}
