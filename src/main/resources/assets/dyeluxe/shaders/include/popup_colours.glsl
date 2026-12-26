#ifndef DYELUXE_POPUP_COLOURS_GLSL
#define DYELUXE_POPUP_COLOURS_GLSL

#include <dyeluxe:popup.glsl>

struct Metal {
    vec3 top;
    vec3 middle;
    vec3 bottom;
    vec3 edge;
};

#ifdef TOKEN_GOLD
const float FULL = 255.0;
const vec3 HIGHLIGHT = vec3(255.0, 244.0, 208.0) / FULL;
const vec3 SHADE = vec3(120.0, 52.0, 0.0) / FULL;
const vec3 GLOW_EDGE = vec3(255.0, 150.0, 28.0) / FULL;
const vec3 GLOW_MIDDLE = vec3(255.0, 196.0, 56.0) / FULL;
const vec3 GLOW_BRIGHT = vec3(255.0, 219.0, 112.0) / FULL;
const vec3 GLOW_CORE = vec3(255.0, 240.0, 196.0) / FULL;
const vec3 RAYS = vec3(255.0, 166.0, 44.0) / FULL;
const vec3 NAME_GLOW = vec3(255.0, 160.0, 44.0) / FULL;
const vec3 WING_BACK_TOP = vec3(250.0, 200.0, 104.0) / FULL;
const vec3 WING_BACK_BOTTOM = vec3(226.0, 160.0, 62.0) / FULL;
const Metal WING_OUTER = Metal(vec3(255.0, 184.0, 44.0) / FULL, vec3(240.0, 152.0, 24.0) / FULL,
    vec3(206.0, 112.0, 14.0) / FULL, vec3(255.0, 204.0, 104.0) / FULL);
const Metal WING_INNER = Metal(vec3(255.0, 244.0, 208.0) / FULL, vec3(255.0, 226.0, 146.0) / FULL,
    vec3(255.0, 202.0, 92.0) / FULL, vec3(255.0, 247.0, 220.0) / FULL);
const vec3 BLOCK = vec3(206.0, 112.0, 14.0) / FULL;
const vec3 STREAK_END = vec3(240.0, 164.0, 34.0) / FULL;
const vec3 STREAK_START = vec3(255.0, 216.0, 118.0) / FULL;
const vec3 STREAK_EDGE = vec3(255.0, 242.0, 204.0) / FULL;

vec3 highlight() { return HIGHLIGHT; }
vec3 shade() { return SHADE; }
vec3 glowEdge() { return GLOW_EDGE; }
vec3 glowMiddle() { return GLOW_MIDDLE; }
vec3 glowBright() { return GLOW_BRIGHT; }
vec3 glowCore() { return GLOW_CORE; }
vec3 rayColour() { return RAYS; }
vec3 nameGlow() { return NAME_GLOW; }
vec3 wingBackTop() { return WING_BACK_TOP; }
vec3 wingBackBottom() { return WING_BACK_BOTTOM; }
Metal wingOuter() { return WING_OUTER; }
Metal wingInner() { return WING_INNER; }
vec3 blockColour() { return BLOCK; }
vec3 streakEnd() { return STREAK_END; }
vec3 streakStart() { return STREAK_START; }
vec3 streakEdge() { return STREAK_EDGE; }
#else
const float A_LITTLE = 0.12;
const float SOME = 0.3;
const float HALF = 0.45;
const float MUCH = 0.6;
const float MOST = 0.75;
const float NEARLY_ALL = 0.88;

vec3 lighter(float amount) {
    return mix(dye.rgb, WHITE, amount);
}

vec3 darker(float amount) {
    return mix(dye.rgb, BLACK, amount);
}

vec3 highlight() { return WHITE; }
vec3 shade() { return BLACK; }
vec3 glowEdge() { return dye.rgb; }
vec3 glowMiddle() { return lighter(HALF); }
vec3 glowBright() { return lighter(MOST); }
vec3 glowCore() { return lighter(NEARLY_ALL); }
vec3 rayColour() { return dye.rgb; }
vec3 nameGlow() { return dye.rgb; }
vec3 wingBackTop() { return lighter(HALF); }
vec3 wingBackBottom() { return lighter(SOME); }
Metal wingOuter() { return Metal(lighter(A_LITTLE), dye.rgb, darker(A_LITTLE), lighter(SOME)); }
Metal wingInner() { return Metal(lighter(MOST), lighter(MUCH), lighter(MUCH), lighter(MOST)); }
vec3 blockColour() { return darker(A_LITTLE); }
vec3 streakEnd() { return lighter(SOME); }
vec3 streakStart() { return lighter(MUCH); }
vec3 streakEdge() { return lighter(MOST); }
#endif

const float BRIGHT_STARTS_AT = 0.9;

vec4 glowOf(float strength) {
    float towardsMiddle = progress(strength, 0.0, BRIGHT_STARTS_AT);
    vec3 colour = mix(glowEdge(), glowMiddle(), towardsMiddle * towardsMiddle);
    colour = mix(colour, glowBright(), progress(strength, BRIGHT_STARTS_AT, 1.0));
    return vec4(colour, 1.0) * strength;
}

float bothOf(float first, float second) {
    return first + second * (1.0 - first);
}

#endif
