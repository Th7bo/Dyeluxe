#version 330
#extension GL_ARB_separate_shader_objects : require

#include <dyeluxe:popup_colours.glsl>

const vec2 TOP_RIGHT = vec2(-114.1, -133.9);
const vec2 BOTTOM_RIGHT = vec2(-97.4, -90.8);
const vec2 BOTTOM_LEFT = vec2(-446.9, -104.3);
const vec2 TOP_LEFT = vec2(-454.5, -122.0);
const float START = -114.0;
const float EDGE_REACH = 8.0;
const int STEPS = 9;
const float DISTANCES[STEPS] = float[STEPS](0.0, 104.0, 114.0, 144.0, 184.0, 224.0, 264.0, 304.0, 344.0);
const float OPACITIES[STEPS] = float[STEPS](1.0, 1.0, 0.925, 0.85, 0.675, 0.475, 0.24, 0.1, 0.0);
const float YELLOW_UNTIL = 104.0;
const float YELLOW_FROM = 20.0;

float opacityAt(float distance) {
    for (int number = 1; number < STEPS; number++) {
        if (distance < DISTANCES[number]) {
            float between = progress(distance, DISTANCES[number - 1], DISTANCES[number]);
            return mix(OPACITIES[number - 1], OPACITIES[number], between);
        }
    }
    return 0.0;
}

float besideLine(vec2 from, vec2 to) {
    vec2 way = normalize(to - from);
    return dot(place - from, vec2(-way.y, way.x));
}

void main() {
    float stretch = details.x;
    float distance = (START - place.x) / stretch;
    float coverage = coveredByQuad(TOP_LEFT, TOP_RIGHT, BOTTOM_RIGHT, BOTTOM_LEFT);
    float inside = min(besideLine(TOP_RIGHT, BOTTOM_RIGHT),
        min(besideLine(TOP_LEFT, TOP_RIGHT), besideLine(BOTTOM_RIGHT, BOTTOM_LEFT)));
    float yellow = 1.0 - progress(distance, YELLOW_FROM, YELLOW_UNTIL);
    vec3 colour = mix(streakEnd(), streakStart(), yellow);
    colour = mix(streakEdge(), colour, mix(1.0, progress(inside, 0.0, EDGE_REACH), yellow));
    show(vec4(colour, 1.0) * coverage * opacityAt(distance));
}
