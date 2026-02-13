package com.najeeb;

import org.springframework.hateoas.RepresentationModel;

import java.util.UUID;

public class ResourceResponse extends RepresentationModel<ResourceResponse> {
    private UUID id;

    public ResourceResponse(UUID id) {
        this.id = id;
    }

    public UUID getId() {
        return id;
    }
}
