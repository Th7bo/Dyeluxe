#version 330
#extension GL_ARB_separate_shader_objects : require

#include <dyeluxe:popup_colours.glsl>

const float SOFT_EDGE = 12.0;
const float THINNER_BY = 1.3;
const float CORE_STARTS_INSIDE = 11.0;
const float CORE_FULL_INSIDE = 34.0;
const float GLOW_AT_EDGE = 0.44;
const float GLOW_REACH = 66.0;
const float SMALLEST_REACH = 10.0;
const float REACH_FOR_SIZE = 1.2;

void main() {
    float inner = details.x;
    float outer = details.y;
    float radius = length(place);
    float outside = max(inner - radius, radius - outer) + THINNER_BY;
    float band = 1.0 - smoothstep(-SOFT_EDGE, SOFT_EDGE, outside);
    float reach = min(GLOW_REACH, SMALLEST_REACH + REACH_FOR_SIZE * outer);
    float glow = GLOW_AT_EDGE * exp(-max(0.0, outside) / reach);
    vec4 picture = glowOf(bothOf(band, glow));
    show(paint(picture, glowCore(), progress(-outside, CORE_STARTS_INSIDE, CORE_FULL_INSIDE)));
}
