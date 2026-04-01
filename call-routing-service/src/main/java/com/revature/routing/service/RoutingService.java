package com.revature.routing.service;

import com.revature.routing.entity.AgentDTO;
import com.revature.routing.entity.InboundCall;
import com.revature.routing.enums.CallCategory;
import com.revature.routing.enums.CallStatus;
import com.revature.routing.model.CallEvent;
import com.revature.routing.repository.InboundCallRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;


@Service
public class RoutingService
{
    private final InboundCallRepository inboundCallRepository;
    private final RestTemplate restTemplate;

    public RoutingService(InboundCallRepository inboundCallRepository)
    {
        this.inboundCallRepository = inboundCallRepository;
        this.restTemplate = new RestTemplate();
    }

    private CallCategory resolveCategory(String incomingCategory)
    {
        if(incomingCategory == null || incomingCategory.isBlank())
        {
            return CallCategory.GENERAL;
        }

        try
        {
            return CallCategory.valueOf(incomingCategory.toUpperCase());
        }
        catch(IllegalArgumentException e)
        {
            return CallCategory.GENERAL;
        }
    }


    @Transactional
    public void routeCall(CallEvent event)
    {

        // o. verify that the information is completed when coming in
        System.out.println(event);

        // 1. Parse callCategory to CallCategory enum — default to GENERAL if unrecognized
        CallCategory category = resolveCategory(event.getCallCategory());

        // 2. Query for an available agent from agent-service
        String url = "http://localhost:8081/agents/available?category=" + category;

        AgentDTO[] agents = restTemplate.getForObject(url, AgentDTO[].class);

        // 3. If no agent found
        if (agents == null || agents.length == 0) {
            System.out.println("No available agents for category: " + category);
            return;
        }

        AgentDTO selectedAgent = agents[0];

        // 4. Persist InboundCall
        InboundCall call = new InboundCall();
        call.setCallId(event.getCallId());
        call.setCallerNumber(event.getCallerNumber());
        call.setCallCategory(category);
        call.setAgentId(selectedAgent.getId());
        call.setReceivedAt(event.getTimestamp() != null ? event.getTimestamp() : LocalDateTime.now());
        call.setStatus(CallStatus.ASSIGNED);

        System.out.println("MESSAGE RECEIVED: " + call);

        inboundCallRepository.save(call);


        // 5. Update agent status to ON_CALL
        String updateUrl = "http://localhost:8081/agents/" + selectedAgent.getId() + "/status?status=ON_CALL";

        restTemplate.put(updateUrl, null);

    }



}
