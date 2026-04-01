package com.revature.routing.entity;

import com.revature.routing.enums.CallCategory;
import com.revature.routing.enums.CallStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
public class InboundCall
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String callId;
    private String callerNumber;
    private CallCategory callCategory;
    //@ManyToOne
    private Long agentId;
    private LocalDateTime receivedAt;
    private CallStatus status;

    public InboundCall()
    {
    }

    public InboundCall(Long id, String callId, String callerNumber, CallCategory callCategory, Long agentId, LocalDateTime receivedAt, CallStatus status)
    {
        this.id = id;
        this.callId = callId;
        this.callerNumber = callerNumber;
        this.callCategory = callCategory;
        this.agentId = agentId;
        this.receivedAt = receivedAt;
        this.status = status;
    }

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public String getCallId()
    {
        return callId;
    }

    public void setCallId(String callId)
    {
        this.callId = callId;
    }

    public String getCallerNumber()
    {
        return callerNumber;
    }

    public void setCallerNumber(String callerNumber)
    {
        this.callerNumber = callerNumber;
    }

    public CallCategory getCallCategory()
    {
        return callCategory;
    }

    public void setCallCategory(CallCategory callCategory)
    {
        this.callCategory = callCategory;
    }

    public Long getAgentId()
    {
        return agentId;
    }

    public void setAgentId(Long agentId)
    {
        this.agentId = agentId;
    }

    public LocalDateTime getReceivedAt()
    {
        return receivedAt;
    }

    public void setReceivedAt(LocalDateTime receivedAt)
    {
        this.receivedAt = receivedAt;
    }

    public CallStatus getStatus()
    {
        return status;
    }

    public void setStatus(CallStatus status)
    {
        this.status = status;
    }

    @Override
    public boolean equals(Object o)
    {
        if (o == null || getClass() != o.getClass()) return false;
        InboundCall that = (InboundCall) o;
        return Objects.equals(id, that.id) && Objects.equals(callId, that.callId) && Objects.equals(callerNumber, that.callerNumber) && callCategory == that.callCategory && Objects.equals(agentId, that.agentId) && Objects.equals(receivedAt, that.receivedAt) && status == that.status;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(id, callId, callerNumber, callCategory, agentId, receivedAt, status);
    }

    @Override
    public String toString()
    {
        return "InboundCall{" +
                "id=" + id +
                ", callId='" + callId + '\'' +
                ", callerNumber='" + callerNumber + '\'' +
                ", callCategory=" + callCategory +
                ", agentId=" + agentId +
                ", receivedAt=" + receivedAt +
                ", status=" + status +
                '}';
    }
}
