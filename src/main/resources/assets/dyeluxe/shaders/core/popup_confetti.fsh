#version 330
#extension GL_ARB_separate_shader_objects : require

#include <dyeluxe:popup.glsl>

const vec2 CORNER = vec2(0.0, 0.0);
const vec2 RIGHT = vec2(1.0, 0.0);
const vec2 BOTTOM = vec2(0.0, 1.0);

void main() {
    show(vec4(dye.rgb, 1.0) * coveredByTriangle(CORNER, RIGHT, BOTTOM));
}
