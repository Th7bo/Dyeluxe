#version 330
#extension GL_ARB_separate_shader_objects : require

#include <dyeluxe:popup.glsl>

const float FULL = 255.0;
const vec3 COLOUR = vec3(239.0, 167.0, 81.0) / FULL;
const float OPACITY = 0.36;
const float REACH_DOWN = 40.5;
const float REACH_ACROSS = 24.5;
const float FADE_ACROSS = 120.0;
const float FADE_CURVE = 1.69;

void main() {
    float halfWidth = details.x;
    float halfTaller = details.y;
    float upAndDown = 1.0 - smoothstep(0.0, REACH_DOWN, abs(place.y) - halfTaller);
    float outside = progress(abs(place.x), halfWidth + REACH_ACROSS - FADE_ACROSS, halfWidth + REACH_ACROSS);
    float sideways = 1.0 - pow(outside, FADE_CURVE);
    float opacity = OPACITY * upAndDown * sideways;
    show(vec4(COLOUR * opacity, opacity));
}
