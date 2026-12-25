attribute vec2 path;
uniform vec2 resolution;
uniform float t, density, flow;
varying highp vec2 p,q,grad;
varying highp float u,time;
varying mediump vec2 tiltShift;
varying mediump vec3 softbox;
vec2 currents(vec2 p,float time){
    vec2 q = p + .28*vec2(sin(p.y*2.1+time),cos(p.x*1.7-time));
    float bend=.15+.28*flow;
    q += bend*vec2(sin(1.9*q.y-.9*q.x-time*.7),sin(1.7*q.x+q.y+time*.51));
    q += .18*vec2(cos(3.2*q.y+q.x*.9+time*.8),sin(3.1*q.x-q.y-time));
    q += .068*sin(q.yx*6.2+q*1.7+time);
    return q;
}

float band(vec2 q){
    float h=dot(q,vec2(.53,-.75))+.34*sin(1.8*q.x+.75*q.y-time)+.18*sin(3.3*q.y+time);
    return h*(.56+.33*density)+.17*time;
}
void main(){
    gl_Position=vec4(path,0.,1.);
    p=path*vec2(resolution.x/resolution.y,1.);
    time=t*.24;
    vec2 offset=p+vec2(.29*cos(time*.7),.4*sin(time*.61));
    q=currents(offset,time);
    u=band(q);
    tiltShift=sin(q*3.1+time);
    softbox=normalize(vec3(.32*cos(time),.38,1.));
    vec2 delta=vec2(.002,0.);
    grad=(vec2(band(currents(offset+delta,time)),band(currents(offset+delta.yx,time)))-u)*1000.;
}
