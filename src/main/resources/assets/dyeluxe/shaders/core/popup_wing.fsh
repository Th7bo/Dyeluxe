#version 330
#extension GL_ARB_separate_shader_objects : require

#include <dyeluxe:popup_colours.glsl>
#include <dyeluxe:popup_lightning.glsl>

const float BACK_OPACITY = 0.95;
const float BACK_DARKENS_FROM = -130.0;
const float BACK_DARKENS_TO = -90.0;
const float TOP = -200.0;
const float MIDDLE = -100.0;
const float EDGE_REACH = 4.0;

vec4 paintMetal(vec4 picture, Metal metal, Edge edge) {
    vec3 colour = place.y < MIDDLE
        ? mix(metal.top, metal.middle, progress(place.y, TOP, MIDDLE))
        : mix(metal.middle, metal.bottom, progress(place.y, MIDDLE, 0.0));
    colour = mix(metal.edge, colour, progress(edge.inside, 0.0, EDGE_REACH));
    return paint(picture, colour, covered(edge.inside, edge.direction));
}

void main() {
    vec3 back = mix(wingBackTop(), wingBackBottom(), progress(place.y, BACK_DARKENS_FROM, BACK_DARKENS_TO));
    vec4 picture = paint(vec4(0.0), back, BACK_OPACITY * backCoverage());
    picture = paintMetal(picture, wingOuter(), outerEdge());
    show(paintMetal(picture, wingInner(), innerEdge()));
}
