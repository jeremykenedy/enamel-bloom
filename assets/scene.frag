precision mediump float;
uniform highp vec2 resolution;
uniform highp float palette,gilding,brightness;
varying highp vec2 p,q,grad;
varying highp float u,time;
varying mediump vec2 tiltShift;
varying mediump vec3 softbox;
void main(){
    float slope=max((abs(grad.x)+abs(grad.y))/resolution.y,.0001);
    highp float a=6.283185*u;
    float k=sin(a);
    float edge=abs(k);
    float grain=sin(a*9.+q.y)*.055+sin(a*19.-q.x)*.026;

    float bevel=1.-smoothstep(.0,.24,edge);
    float tilt=cos(a)*sign(k)*(.23+.51*bevel)+grain;
    vec3 normal=normalize(vec3(grad*tilt+.16*tiltShift,1.));
    vec3 jade=vec3(.013,.62,.405),ruby=vec3(.92,.03,.088);
    if(palette>.5){jade=vec3(.02,.74,.84);ruby=vec3(.21,.078,.68);}
    if(palette>1.5){jade=vec3(.88,.245,.088);ruby=vec3(.66,.022,.161);}
    vec3 dye=mix(jade,ruby,smoothstep(-.012,.012,k));
    float diffuse=clamp(dot(normal,vec3(-.6,.6,.52)),0.,1.);
    float shine=dot(normal,softbox);
    float gloss=pow(max(shine,0.),18.);
    vec3 color=dye*(.12+.72*diffuse+.19*(1.-2.*k*k)+grain);
    color+=dye*gloss*.36;
    color*=.38+.62*smoothstep(.02,.63,edge);
    float silk=pow(.5+.5*cos(17.*a+2.*q.x-time),8.);
    color+=vec3(.94,.98,1.)*(.13*silk*diffuse+.48*gloss*gloss*gloss);
    float width=.014+5.*slope;
    float seam=1.-smoothstep(width,width+5.*slope,edge);
    seam+=.48*(1.-smoothstep(.004,.015+4.*slope,abs(edge-.11)));
    vec3 alloy=vec3(1.,.69,.29)*(.42+1.25*diffuse)+vec3(1.,.83,.68)*gloss;
    color=mix(color,alloy,gilding*seam);
    color*=brightness*(1.14-.113*dot(p,p));
    gl_FragColor=vec4(sqrt(max(color,vec3(0.)))*.99,1.);
}
