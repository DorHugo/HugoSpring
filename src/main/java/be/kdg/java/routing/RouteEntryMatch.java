package be.kdg.java.routing;

import java.util.Map;

public record RouteEntryMatch(RouteEntry route, Map<String, String> pathParams) {}

