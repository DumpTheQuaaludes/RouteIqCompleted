package com.revature.routing.listener;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.revature.routing.model.CallEvent;
import com.revature.routing.service.RoutingService;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class CallEventListener
{
    private final RoutingService routingService;
    private final XmlMapper xmlMapper;


    public CallEventListener(RoutingService routingService)
    {
        this.routingService = routingService;
        this.xmlMapper = new XmlMapper();

        this.xmlMapper.registerModule(new JavaTimeModule());
    }

    @JmsListener(destination = "call.routing.queue")
    public void consumeMessage(String xml)
    {
        try
        {
            // debug output
            //System.out.println("Received Message");
            //System.out.println(xml);

            CallEvent event = xmlMapper.readValue(xml, CallEvent.class);

            routingService.routeCall(event);
        }

        catch(Exception e)
        {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }


    }


}
