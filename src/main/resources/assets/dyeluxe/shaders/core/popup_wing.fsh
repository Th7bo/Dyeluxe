#version 330
#extension GL_ARB_separate_shader_objects : require

#include <dyeluxe:popup_colours.glsl>

#include <dyeluxe:popup_polygon.glsl>

const int OUTER_CORNERS = 14;
const vec2 OUTER[OUTER_CORNERS] = vec2[OUTER_CORNERS](
    vec2(-72.8, -201.2), vec2(15.9, -177.1), vec2(10.8, -189.2), vec2(80.9, -162.8), vec2(37.9, -168.4),
    vec2(47.3, -154.0), vec2(-34.4, -166.4), vec2(-22.7, -132.0), vec2(1.7, -101.2), vec2(-15.7, -109.5),
    vec2(7.1, -25.4), vec2(65.6, -24.4), vec2(0.0, 0.0), vec2(-2.6, -9.9));
const int INNER_CORNERS = 9;
const vec2 INNER[INNER_CORNERS] = vec2[INNER_CORNERS](
    vec2(-52.4, -184.2), vec2(47.3, -154.0), vec2(-34.4, -166.4), vec2(-22.7, -132.0), vec2(1.7, -101.2),
    vec2(-15.7, -109.5), vec2(7.1, -25.4), vec2(65.6, -24.4), vec2(4.3, -17.8));
const int BACK_CORNERS = 12;
const vec2 BACK[BACK_CORNERS] = vec2[BACK_CORNERS](
    vec2(-100.2, -230.8), vec2(-22.4, -198.1), vec2(-33.5, -216.9), vec2(2.4, -203.2), vec2(-24.2, -210.5),
    vec2(-12.0, -187.7), vec2(-83.2, -213.8), vec2(-39.1, -92.3), vec2(-62.6, -107.7), vec2(-37.3, -51.5),
    vec2(-81.2, -129.2), vec2(-56.3, -114.3));

const float BACK_BLUR = 4.5;
const float BACK_OPACITY = 0.95;
const float BACK_DARKENS_FROM = -130.0;
const float BACK_DARKENS_TO = -90.0;
const float ROWS = 3.0;
const float TOP = -200.0;
const float MIDDLE = -100.0;
const float EDGE_REACH = 4.0;

float blurredBack(float row) {
    float coverage = 0.0;
    vec2 from = BACK[BACK_CORNERS - 1];
    for (int number = 0; number < BACK_CORNERS; number++) {
        vec2 to = BACK[number];
        if ((from.y > row) != (to.y > row)) {
            float crossing = mix(from.x, to.x, (row - from.y) / (to.y - from.y));
            float passed = smoothstep(-BACK_BLUR, BACK_BLUR, place.x - crossing);
            coverage += to.y > from.y ? passed : -passed;
        }
        from = to;
    }
    return abs(coverage);
}

float backCoverage() {
    float rowGap = length(vec2(dFdx(place.y), dFdy(place.y))) / ROWS;
    return (blurredBack(place.y - rowGap) + blurredBack(place.y) + blurredBack(place.y + rowGap)) / ROWS;
}

vec4 paintMetal(vec4 picture, Metal metal, Edge edge) {
    vec3 colour = place.y < MIDDLE
        ? mix(metal.top, metal.middle, progress(place.y, TOP, MIDDLE))
        : mix(metal.middle, metal.bottom, progress(place.y, MIDDLE, 0.0));
    colour = mix(metal.edge, colour, progress(edge.inside, 0.0, EDGE_REACH));
    return paint(picture, colour, covered(edge.inside, edge.direction));
}

Edge outerEdge() {
    Search search = startSearch();
    vec2 from = OUTER[OUTER_CORNERS - 1];
    for (int number = 0; number < OUTER_CORNERS; number++) {
        lookAt(search, from, OUTER[number]);
        from = OUTER[number];
    }
    return found(search);
}

Edge innerEdge() {
    Search search = startSearch();
    vec2 from = INNER[INNER_CORNERS - 1];
    for (int number = 0; number < INNER_CORNERS; number++) {
        lookAt(search, from, INNER[number]);
        from = INNER[number];
    }
    return found(search);
}

void main() {
    vec3 back = mix(wingBackTop(), wingBackBottom(), progress(place.y, BACK_DARKENS_FROM, BACK_DARKENS_TO));
    vec4 picture = paint(vec4(0.0), back, BACK_OPACITY * backCoverage());
    picture = paintMetal(picture, wingOuter(), outerEdge());
    show(paintMetal(picture, wingInner(), innerEdge()));
}
