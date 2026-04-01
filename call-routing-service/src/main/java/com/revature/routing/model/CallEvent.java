package com.revature.routing.model;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import org.springframework.boot.jackson.JacksonMixin;

import java.time.LocalDateTime;
import java.util.Objects;

@JacksonXmlRootElement(localName = "callEvent")
public class CallEvent
{
    @JacksonXmlProperty(localName = "callId")
    private String callId;

    @JacksonXmlProperty(localName = "callCategory")
    private String callCategory;

    @JacksonXmlProperty(localName = "callerNumber")
    private String callerNumber;

    @JacksonXmlProperty(localName = "callerName")
    private String callerName;

    @JacksonXmlProperty(localName = "timestamp")
    private LocalDateTime timestamp;

    public CallEvent()
    {
    }

    public CallEvent(String callId, String callCategory, String callerNumber, String callerName, LocalDateTime timestamp)
    {
        this.callId = callId;
        this.callCategory = callCategory;
        this.callerNumber = callerNumber;
        this.callerName = callerName;
        this.timestamp = timestamp;
    }

    public String getCallId()
    {
        return callId;
    }

    public void setCallId(String callId)
    {
        this.callId = callId;
    }

    public String getCallCategory()
    {
        return callCategory;
    }

    public void setCallCategory(String callCategory)
    {
        this.callCategory = callCategory;
    }

    public String getCallerNumber()
    {
        return callerNumber;
    }

    public void setCallerNumber(String callerNumber)
    {
        this.callerNumber = callerNumber;
    }

    public String getCallerName()
    {
        return callerName;
    }

    public void setCallerName(String callerName)
    {
        this.callerName = callerName;
    }

    public LocalDateTime getTimestamp()
    {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp)
    {
        this.timestamp = timestamp;
    }

    @Override
    public boolean equals(Object o)
    {
        if (o == null || getClass() != o.getClass()) return false;
        CallEvent callEvent = (CallEvent) o;
        return Objects.equals(callId, callEvent.callId) && Objects.equals(callCategory, callEvent.callCategory) && Objects.equals(callerNumber, callEvent.callerNumber) && Objects.equals(callerName, callEvent.callerName) && Objects.equals(timestamp, callEvent.timestamp);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(callId, callCategory, callerNumber, callerName, timestamp);
    }

    @Override
    public String toString()
    {
        return "CallEvent{" +
                "callId='" + callId + '\'' +
                ", callCategory='" + callCategory + '\'' +
                ", callerNumber='" + callerNumber + '\'' +
                ", callerName='" + callerName + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}
