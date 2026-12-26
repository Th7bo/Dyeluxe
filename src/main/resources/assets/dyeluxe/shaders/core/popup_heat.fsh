#version 330
#extension GL_ARB_separate_shader_objects : require

#include <dyeluxe:popup_colours.glsl>

const float FLAT_UNTIL = 0.35;

void main() {
    float light = 1.0 - smoothstep(FLAT_UNTIL, 1.0, length(place));
    show(vec4(glowCore(), 0.0) * light);
}
