package com.library.infrastructure.definitions.mappers;

public interface GenericDtoMapper<Entity, Response, Request> {
    Entity toEntity(Request dto);
    Response toResponse(Entity entity);
}
