package com.revature.routing.entity;

import java.util.Objects;

public class AgentDTO
{
    private Long id;

    public AgentDTO()
    {
    }

    public AgentDTO(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    @Override
    public boolean equals(Object o)
    {
        if (o == null || getClass() != o.getClass()) return false;
        AgentDTO agentDTO = (AgentDTO) o;
        return Objects.equals(id, agentDTO.id);
    }

    @Override
    public int hashCode()
    {
        return Objects.hashCode(id);
    }

    @Override
    public String toString()
    {
        return "AgentDTO{" +
                "id=" + id +
                '}';
    }
}
