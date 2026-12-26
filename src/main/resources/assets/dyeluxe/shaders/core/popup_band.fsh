#version 330
#extension GL_ARB_separate_shader_objects : require

#include <dyeluxe:popup.glsl>

const float FULL_UNTIL = 0.6;
const float FULL_UNTIL_SIDE = 0.65;

void main() {
    float upAndDown = 1.0 - smoothstep(FULL_UNTIL, 1.0, abs(place.y));
    float sideways = 1.0 - smoothstep(FULL_UNTIL_SIDE, 1.0, abs(place.x));
    show(vec4(BLACK, upAndDown * sideways));
}
