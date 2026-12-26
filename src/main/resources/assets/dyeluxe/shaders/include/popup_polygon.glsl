#ifndef DYELUXE_POPUP_POLYGON_GLSL
#define DYELUXE_POPUP_POLYGON_GLSL

const float FAR_AWAY = 1000000.0;
const float SAME_GAP = 0.01;

struct Edge {
    float inside;
    vec2 direction;
};

struct Search {
    float gap;
    float fromLine;
    vec2 direction;
    float side;
};

Search startSearch() {
    return Search(FAR_AWAY, 0.0, vec2(0.0, 1.0), -1.0);
}

void lookAt(inout Search search, vec2 from, vec2 to) {
    vec2 way = to - from;
    vec2 fromStart = place - from;
    vec2 away = fromStart - way * clamp(dot(fromStart, way) / dot(way, way), 0.0, 1.0);
    vec2 direction = normalize(vec2(way.y, -way.x));
    float gap = dot(away, away);
    float fromLine = abs(dot(fromStart, direction));
    bool closer = gap < search.gap - SAME_GAP;
    bool sharesCorner = gap < search.gap + SAME_GAP && fromLine > search.fromLine;
    if (closer || sharesCorner) {
        search.gap = gap;
        search.fromLine = fromLine;
        search.direction = direction;
    }
    bool crosses = (from.y > place.y) != (to.y > place.y);
    if (crosses && fromStart.x < way.x * fromStart.y / way.y) search.side = -search.side;
}

Edge found(Search search) {
    return Edge(search.side * search.fromLine, search.direction);
}

#endif
