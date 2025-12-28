package be.kdg.java.hugoSpring.routing.routes;

import java.util.Map;

public record RouteEntryMatch(RouteEntry route, Map<String, String> pathParams) {}

