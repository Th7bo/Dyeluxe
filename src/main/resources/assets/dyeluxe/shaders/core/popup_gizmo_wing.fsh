#version 330
#extension GL_ARB_separate_shader_objects : require

#include <dyeluxe:popup.glsl>
#include <dyeluxe:popup_lightning.glsl>

const float FULL = 255.0;
const vec3 OUTER_CORNER = vec3(238.0, 177.0, 58.0) / FULL;
const vec3 OUTER_MIDDLE = vec3(231.0, 151.0, 51.0) / FULL;
const vec3 OUTER_END = vec3(226.0, 137.0, 52.0) / FULL;
const vec3 OUTER_EDGE = vec3(238.0, 196.0, 98.0) / FULL;
const vec3 INNER_CORNER = vec3(254.0, 247.0, 150.0) / FULL;
const vec3 INNER_MIDDLE = vec3(252.0, 237.0, 137.0) / FULL;
const vec3 INNER_END = vec3(245.0, 222.0, 136.0) / FULL;
const vec3 BACK_COLOUR = vec3(242.0, 200.0, 126.0) / FULL;

const float BACK_OPACITY = 0.97;
const vec2 CORNER = vec2(-72.8, -201.2);
const float MIDDLE = 103.0;
const float END = 199.0;
const float EDGE_REACH = 3.5;

vec3 along(vec3 corner, vec3 middle, vec3 end) {
    float fromCorner = length(place - CORNER);
    return fromCorner < MIDDLE
        ? mix(corner, middle, fromCorner / MIDDLE)
        : mix(middle, end, progress(fromCorner, MIDDLE, END));
}

void main() {
    vec4 picture = paint(vec4(0.0), BACK_COLOUR, BACK_OPACITY * backCoverage());
    Edge outer = outerEdge();
    vec3 outerColour = along(OUTER_CORNER, OUTER_MIDDLE, OUTER_END);
    outerColour = mix(mix(OUTER_EDGE, outerColour, 0.5), outerColour, progress(outer.inside, 0.0, EDGE_REACH));
    picture = paint(picture, outerColour, covered(outer.inside, outer.direction));
    Edge inner = innerEdge();
    show(paint(picture, along(INNER_CORNER, INNER_MIDDLE, INNER_END), covered(inner.inside, inner.direction)));
}
