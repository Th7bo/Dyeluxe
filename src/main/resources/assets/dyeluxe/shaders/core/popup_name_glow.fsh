#version 330
#extension GL_ARB_separate_shader_objects : require

#include <dyeluxe:popup_colours.glsl>

const float STRENGTH = 0.31;
const float REACH = 38.0;

void main() {
    vec2 halfSize = details.xy;
    float outside = length(max(vec2(0.0), abs(place) - halfSize));
    show(vec4(nameGlow(), 1.0) * STRENGTH * exp(-outside / REACH));
}
