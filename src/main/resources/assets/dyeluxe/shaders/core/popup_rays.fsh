#version 330
#extension GL_ARB_separate_shader_objects : require

#include <dyeluxe:popup_colours.glsl>

const int DIRECTIONS = 90;
const float BRIGHTNESS[DIRECTIONS] = float[DIRECTIONS](
    104.0, 79.0, 65.0, 63.0, 67.0, 79.0, 101.0, 116.0, 130.0, 143.0, 127.0, 110.0, 90.0, 68.0, 50.0,
    39.0, 34.0, 36.0, 48.0, 56.0, 49.0, 40.0, 42.0, 53.0, 76.0, 100.0, 85.0, 57.0, 41.0, 34.0,
    35.0, 47.0, 72.0, 110.0, 156.0, 164.0, 156.0, 148.0, 123.0, 103.0, 89.0, 63.0, 37.0, 24.0, 24.0,
    26.0, 35.0, 50.0, 62.0, 70.0, 73.0, 45.0, 20.0, 4.0, 4.0, 4.0, 20.0, 49.0, 85.0, 77.0,
    85.0, 85.0, 65.0, 61.0, 69.0, 65.0, 49.0, 37.0, 32.0, 37.0, 45.0, 49.0, 69.0, 85.0, 73.0,
    77.0, 93.0, 102.0, 114.0, 130.0, 134.0, 142.0, 106.0, 110.0, 114.0, 118.0, 122.0, 126.0, 130.0, 134.0);
const float FULL_BRIGHTNESS = 255.0;
const float TURN = 6.2831853;
const float FADES_WITHIN = 700.0;
const float FADE_CURVE = 3.65;
const float STRENGTH_IN_MIDDLE = 2.21;
const float COVERS = 0.645;

float brightnessTowards(vec2 way) {
    float direction = fract(atan(-way.y, -way.x) / TURN) * float(DIRECTIONS);
    int before = int(direction) % DIRECTIONS;
    int after = (before + 1) % DIRECTIONS;
    return mix(BRIGHTNESS[before], BRIGHTNESS[after], smoothstep(0.0, 1.0, fract(direction))) / FULL_BRIGHTNESS;
}

void main() {
    float strength = STRENGTH_IN_MIDDLE * pow(1.0 + length(place) / FADES_WITHIN, -FADE_CURVE);
    float light = min(1.0, strength * brightnessTowards(place));
    show(vec4(rayColour(), COVERS) * light);
}
