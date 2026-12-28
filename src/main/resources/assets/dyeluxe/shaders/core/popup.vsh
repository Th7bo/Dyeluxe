#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:dynamictransforms.glsl>
#include <minecraft:projection.glsl>

layout(location = 0) in vec3 Position;
layout(location = 1) in vec2 UV0;
layout(location = 2) in vec4 Color;
//? if >=26.3 {
layout(location = 3) in vec2 UV3;
layout(location = 4) in float LineWidth;
//?} else {
/*layout(location = 3) in float UV1;
layout(location = 4) in float UV2;
layout(location = 5) in float LineWidth;
*///?}

layout(location = 0) out vec2 place;
layout(location = 1) out vec4 dye;
layout(location = 2) out vec3 details;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    place = UV0;
    dye = Color;
    //? if >=26.3 {
    details = vec3(UV3, LineWidth);
    //?} else {
    /*details = vec3(UV1, UV2, LineWidth);
    *///?}
}
