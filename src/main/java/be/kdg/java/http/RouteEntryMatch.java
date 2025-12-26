package be.kdg.java.http;

import be.kdg.java.routing.RouteEntry;

import java.util.Map;

public record RouteEntryMatch(RouteEntry route, Map<String, String> pathParams) {}

