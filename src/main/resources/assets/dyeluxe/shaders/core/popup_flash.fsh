#version 330
#extension GL_ARB_separate_shader_objects : require

#include <dyeluxe:popup_colours.glsl>

const float LINE_STRENGTH = 0.78;
const float LINE_REACH = 17.7;
const float LINE_CURVE = 2.3;
const float GLOW_STRENGTH = 0.24;
const float GLOW_REACH = 65.0;
const float ENDS_FROM = 0.82;
const float ENDS_FADE = 0.5;

void main() {
    float halfLength = details.x;
    float along = min(1.0, abs(place.x) / halfLength);
    float beside = abs(place.y);
    float line = LINE_STRENGTH * exp(-pow(beside / LINE_REACH, LINE_CURVE));
    float glow = GLOW_STRENGTH * exp(-beside / GLOW_REACH);
    float taper = sqrt(1.0 - along * along) * (1.0 - ENDS_FADE * progress(along, ENDS_FROM, 1.0));
    show(glowOf(taper * (line + glow)));
}
