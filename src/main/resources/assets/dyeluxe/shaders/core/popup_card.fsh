#version 330
#extension GL_ARB_separate_shader_objects : require

#include <dyeluxe:popup_colours.glsl>

struct Outline {
    vec2 topLeft;
    vec2 topRight;
    vec2 bottomRight;
    vec2 bottomLeft;
};

const Outline FRAME = Outline(vec2(-98.0, -92.0), vec2(96.0, -74.0), vec2(85.0, 70.0), vec2(-89.0, 90.0));
const Outline FACE = Outline(vec2(-78.08, -78.08), vec2(78.08, -52.46), vec2(84.18, 63.44), vec2(-79.3, 70.76));

const Outline BULGED_FRAME = Outline(vec2(-97.0, -87.0), vec2(95.0, -81.0), vec2(90.0, 79.0), vec2(-92.0, 87.0));
const Outline BULGED_FACE = Outline(vec2(-86.0, -76.5), vec2(84.0, -71.0), vec2(80.0, 69.5), vec2(-82.0, 76.5));
const float FULLY_BULGED_AT = 0.18;

const float GROWTH = 0.178;
const float LIGHT_WHITENESS = 0.45;
const float PALE_WHITENESS = 0.7;
const float HALF_RIM = 5.0;
const float HALF_LIT_RIM = 1.5;
const float CHARGE_WIDENS_LIT_RIM = 1.1;
const float CHARGE_LIGHTENS_RIM = 0.6;
const float RIM_DARKNESS = 0.55;
const float LIT_RIM_LIGHTNESS = 0.6;

const vec2 FACE_FADE = vec2(75.0);
const float FACE_FADE_MIDDLE = 0.45;
const float CORNER_LIGHTNESS = 0.38;
const float CORNER_DARKNESS = 0.38;
const float CHARGE_LIGHTENS_CORNER = 0.1;
const float CHARGE_LIGHTENS_FACE = 0.15;

const float HALF_EDGE = 8.0;
const vec2 EDGE_FADE = vec2(70.0);
const float EDGE_LIGHT = 0.6;
const float EDGE_SHADOW = 0.431;
const float HALF_INNER_LINE = 0.8;
const float INNER_LINE_SIZE = 0.86;
const float INNER_LINE_OPACITY = 0.75;

const float SHINE_OPACITY = 0.38;
const float SHINE_STARTS_ABOVE = 80.0;
const float SHINE_ENDS_BELOW = 5.0;
const float SHINE_MIDDLE_ABOVE = 97.5;
const vec2 SHINE_SIZE = vec2(150.0, 107.5);

const float CHARGE_GLOW_RADIUS = 95.0;
const float CHARGE_GLOW_MIDDLE = 0.45;
const float CORNERS = 4.0;
const float CHARGE_GLOW_CENTRE_OPACITY = 0.8;
const float CHARGE_GLOW_MIDDLE_OPACITY = 0.4;

const float GLINT_OPACITY = 0.55;
const float GLINT_START = 0.08;
const float GLINT_WIDEST_AT = 0.42;
const float GLINT_WIDTH = 0.07;
const float GLINT_END = 0.47;

vec3 lightDye() {
    return mix(dye.rgb, highlight(), LIGHT_WHITENESS);
}

vec3 paleDye() {
    return mix(dye.rgb, highlight(), PALE_WHITENESS);
}

float progressAlong(vec2 start, vec2 end) {
    vec2 way = end - start;
    return clamp(dot(place - start, way) / dot(way, way), 0.0, 1.0);
}

vec4 fade(vec4 first, vec4 middle, vec4 last, float middleAt, float at) {
    return at < middleAt
        ? mix(first, middle, progress(at, 0.0, middleAt))
        : mix(middle, last, progress(at, middleAt, 1.0));
}

vec2 centre(Outline outline) {
    return (outline.topLeft + outline.topRight + outline.bottomRight + outline.bottomLeft) / CORNERS;
}

float insideLine(vec2 from, vec2 to, vec2 middle, float bulge) {
    vec2 way = to - from;
    vec2 inwards = normalize(vec2(-way.y, way.x));
    float along = dot(place - from, way) / dot(way, way);
    float curve = 2.0 * along * (1.0 - along);
    float bulgesOut = bulge * dot(middle - (from + to) / 2.0, inwards);
    return dot(place - from, inwards) + curve * bulgesOut;
}

float inside(Outline outline, float bulge) {
    vec2 middle = centre(outline);
    float topAndBottom = min(insideLine(outline.topLeft, outline.topRight, middle, bulge),
        insideLine(outline.bottomRight, outline.bottomLeft, middle, bulge));
    float sides = min(insideLine(outline.topRight, outline.bottomRight, middle, bulge),
        insideLine(outline.bottomLeft, outline.topLeft, middle, bulge));
    return min(topAndBottom, sides);
}

Outline between(Outline first, Outline second, float amount) {
    return Outline(mix(first.topLeft, second.topLeft, amount), mix(first.topRight, second.topRight, amount),
        mix(first.bottomRight, second.bottomRight, amount), mix(first.bottomLeft, second.bottomLeft, amount));
}

Outline shrunk(Outline outline, float size) {
    vec2 middle = centre(outline);
    return Outline(mix(middle, outline.topLeft, size), mix(middle, outline.topRight, size),
        mix(middle, outline.bottomRight, size), mix(middle, outline.bottomLeft, size));
}

float glint(vec2 corner, vec2 middle) {
    vec2 way = middle - corner;
    vec2 sideways = vec2(way.y, -way.x) * GLINT_WIDTH;
    return coveredByTriangle(corner + way * GLINT_START, corner + way * GLINT_WIDEST_AT + sideways, corner + way * GLINT_END);
}

vec4 paintFrame(Outline frame, float charge, float bulge, float growth) {
    float fromLine = abs(inside(frame, bulge));
    vec3 rim = mix(dye.rgb, shade(), RIM_DARKNESS);
    vec3 litRim = mix(mix(dye.rgb, highlight(), LIT_RIM_LIGHTNESS), highlight(), CHARGE_LIGHTENS_RIM * charge);
    float halfLitRim = HALF_LIT_RIM + CHARGE_WIDENS_LIT_RIM * charge;
    vec4 picture = paint(vec4(0.0), rim, (1.0 - charge) * covered(HALF_RIM / growth - fromLine));
    return paint(picture, litRim, covered(halfLitRim / growth - fromLine));
}

vec4 faceColour(float charge) {
    vec3 lightCorner = mix(dye.rgb, highlight(), CORNER_LIGHTNESS + CHARGE_LIGHTENS_CORNER * charge);
    vec3 middle = mix(dye.rgb, highlight(), CHARGE_LIGHTENS_FACE * charge);
    vec3 darkCorner = mix(mix(dye.rgb, shade(), CORNER_DARKNESS), highlight(), CHARGE_LIGHTENS_FACE * charge);
    return fade(vec4(lightCorner, 1.0), vec4(middle, 1.0), vec4(darkCorner, 1.0),
        FACE_FADE_MIDDLE, progressAlong(-FACE_FADE, FACE_FADE));
}

float shine(vec2 middle) {
    float strength = 1.0 - progress(place.y, middle.y - SHINE_STARTS_ABOVE, middle.y + SHINE_ENDS_BELOW);
    float fromMiddle = length((place - middle + vec2(0.0, SHINE_MIDDLE_ABOVE)) / SHINE_SIZE);
    return SHINE_OPACITY * strength * covered((1.0 - fromMiddle) * SHINE_SIZE.y);
}

vec4 chargeGlow(float charge) {
    return fade(vec4(highlight(), CHARGE_GLOW_CENTRE_OPACITY * charge), vec4(paleDye(), CHARGE_GLOW_MIDDLE_OPACITY * charge), vec4(lightDye(), 0.0),
        CHARGE_GLOW_MIDDLE, length(place) / CHARGE_GLOW_RADIUS);
}

void main() {
    float charge = details.x;
    float bulge = details.y;
    float growth = 1.0 + GROWTH * charge;
    float bulged = progress(bulge, 0.0, FULLY_BULGED_AT);
    Outline frameNow = between(FRAME, BULGED_FRAME, bulged);
    Outline faceNow = between(FACE, BULGED_FACE, bulged);
    vec2 middle = centre(faceNow);

    float insideFace = inside(faceNow, bulge);
    float face = covered(insideFace);
    vec4 picture = paintFrame(frameNow, charge, bulge, growth);
    picture = paint(picture, faceColour(charge), face);

    vec4 edge = fade(vec4(highlight(), EDGE_LIGHT), vec4(highlight(), 0.0), vec4(shade(), EDGE_SHADOW), 0.5, progressAlong(-EDGE_FADE, EDGE_FADE));
    picture = paint(picture, edge, face * covered(HALF_EDGE / growth - insideFace));
    float fromInnerLine = abs(inside(shrunk(faceNow, INNER_LINE_SIZE), bulge));
    picture = paint(picture, paleDye(), INNER_LINE_OPACITY * face * covered(HALF_INNER_LINE / growth - fromInnerLine));
    picture = paint(picture, highlight(), face * shine(middle));
    picture = paint(picture, chargeGlow(charge), face);
    float glints = max(glint(faceNow.topLeft, middle), glint(faceNow.bottomRight, middle));
    show(paint(picture, highlight(), GLINT_OPACITY * face * glints));
}
