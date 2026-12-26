#version 330
#extension GL_ARB_separate_shader_objects : require

#include <dyeluxe:popup_colours.glsl>

const float TOP = -153.1;
const float BOTTOM = -50.7;
const vec2 RIGHT_TOP = vec2(-120.3, -153.1);
const vec2 RIGHT_BOTTOM = vec2(-82.9, -50.7);
const float HALF_FADED_AT_BOTTOM = -159.0;
const float FADE_SLANT = 0.41;
const float SOFTNESS = 32.0;
const vec2 DOWNWARDS = vec2(0.0, 1.0);

void main() {
    float topAndBottom = min(covered(place.y - TOP, DOWNWARDS), covered(BOTTOM - place.y, DOWNWARDS));
    float coverage = min(topAndBottom, coveredBesideLine(RIGHT_TOP, RIGHT_BOTTOM));
    float halfFadedAt = HALF_FADED_AT_BOTTOM + FADE_SLANT * (place.y - BOTTOM);
    float opacity = smoothstep(halfFadedAt - SOFTNESS, halfFadedAt + SOFTNESS, place.x);
    show(vec4(blockColour(), 1.0) * coverage * opacity);
}
