package cat.elmeuhort.app;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    private final Handler appHandler = new Handler(Looper.getMainLooper());
    private int attempts = 0;
    private static final String HORT_3D = "(()=>{if(window.hort3Native)return;window.hort3Native=true;function open(){let g;try{let i=JSON.parse(localStorage.hortidx);g=JSON.parse(localStorage['hort2g:'+i.cur])}catch(e){}if(!g?.garden)return;let p=document.createElement('section');p.id='hort3overlay';p.style.cssText='position:fixed;inset:0;z-index:9999;background:#dce7d0;padding:48px 12px 20px;box-sizing:border-box;display:flex;flex-direction:column;font:14px system-ui';p.innerHTML='<header style=\"display:flex;justify-content:space-between\"><b>El meu hort · 3D experimental</b><button id=\"h3close\">Tanca ✕</button></header><canvas style=\"flex:1;min-height:0;width:100%;touch-action:none\"></canvas><div style=\"text-align:center;padding:12px\"><button id=\"h3minus\">−</button> Pessiga per apropar / allunyar <button id=\"h3plus\">+</button></div><small>Vista orientativa · GDD no verificat</small>';document.body.append(p);p.querySelector('#h3close').onclick=()=>p.remove();let c=p.querySelector('canvas'),ctx=c.getContext('2d'),zoom=1,angle=-.5,tilt=.65,gw=+g.garden.w||1,gh=+g.garden.h||1;function draw(){let W=c.clientWidth,H=c.clientHeight,d=Math.min(devicePixelRatio,2);c.width=W*d;c.height=H*d;ctx.scale(d,d);let bg=ctx.createLinearGradient(0,0,0,H);bg.addColorStop(0,'#b9d9df');bg.addColorStop(.55,'#edf2d9');bg.addColorStop(1,'#91aa6c');ctx.fillStyle=bg;ctx.fillRect(0,0,W,H);let s=Math.min(W/(gw+gh*.65),H/(gh+gw*.65))*zoom*.85,co=Math.cos(angle),si=Math.sin(angle);function q(x,y,z=0){x-=gw/2;y-=gh/2;return [W/2+(x*co-y*si)*s,H*.53+(x*si+y*co)*s*tilt-z*s]}function poly(a,col){ctx.beginPath();a.forEach((v,i)=>{let t=q(...v);i?ctx.lineTo(...t):ctx.moveTo(...t)});ctx.closePath();ctx.fillStyle=col;ctx.fill()}function leaf(x,y,z,a,r){let t=q(x,y,z),u=q(x+Math.cos(a)*r,y+Math.sin(a)*r,z+r*.3);ctx.beginPath();ctx.ellipse(u[0],u[1],Math.max(1,r*s*.65),Math.max(1,r*s*.23),a,0,7);ctx.fillStyle=['#315d29','#477d32','#6b9b42','#91ae54'][Math.abs(Math.floor(a*10))%4];ctx.fill();ctx.strokeStyle='#668344';ctx.lineWidth=1;ctx.beginPath();ctx.moveTo(...t);ctx.lineTo(...u);ctx.stroke()}poly([[0,0],[gw,0],[gw,gh],[0,gh]],'#a7b86d');for(let b of [...(g.beds||[])].sort((a,b)=>a.x+a.y-b.x-b.y)){let x=+b.x,y=+b.y,w=+b.w,h=+b.h,z=.12;poly([[x,y,0],[x+w,y,0],[x+w,y,z],[x,y,z]],'#745039');poly([[x+w,y,0],[x+w,y+h,0],[x+w,y+h,z],[x+w,y,z]],'#563b2a');poly([[x,y+h,0],[x+w,y+h,0],[x+w,y+h,z],[x,y+h,z]],'#936747');poly([[x,y,z],[x+w,y,z],[x+w,y+h,z],[x,y+h,z]],'#543b27');for(let [k,id] of Object.entries(b.cells||{})){let cr=(b.crops||[]).find(v=>v.id==id);if(!cr)continue;let cols=Math.max(1,Math.min(3,b.gc||Math.round(Math.min(w,h)/.3))),rows=Math.max(1,Math.round(Math.max(w,h)/(Math.min(w,h)/cols))),[r,cl]=k.split(',').map(Number),nx=w<=h?cols:rows,ny=w<=h?rows:cols,ix=w<=h?cl:r,iy=w<=h?r:cl;if(ix>=nx||iy>=ny)continue;let px=x+(ix+.5)*w/nx,py=y+(iy+.5)*h/ny,st=null;try{st=stageOf(cr)}catch(e){}let ht=[.09,.16,.28,.42,.55,.55][st?.i]||.12;for(let j=0;j<16;j++)leaf(px,py,z+ht*j/16,j*2.399,ht*(.3+.5*(j%3)/2));}}}let pts=new Map();c.onpointerdown=e=>{pts.set(e.pointerId,[e.clientX,e.clientY]);c.setPointerCapture(e.pointerId)};c.onpointermove=e=>{if(!pts.has(e.pointerId))return;let old=[...pts.values()];pts.set(e.pointerId,[e.clientX,e.clientY]);let now=[...pts.values()];if(now.length>=2){let a=Math.hypot(old[0][0]-old[1][0],old[0][1]-old[1][1]),b=Math.hypot(now[0][0]-now[1][0],now[0][1]-now[1][1]);if(a>5)zoom=Math.max(.4,Math.min(8,zoom*b/a))}else{angle+=(now[0][0]-old[0][0])*.012;tilt=Math.max(.2,Math.min(1,tilt+(now[0][1]-old[0][1])*.005))}draw()};c.onpointerup=c.onpointercancel=e=>pts.delete(e.pointerId);p.querySelector('#h3plus').onclick=()=>{zoom=Math.min(8,zoom*1.35);draw()};p.querySelector('#h3minus').onclick=()=>{zoom=Math.max(.4,zoom/1.35);draw()};new ResizeObserver(draw).observe(c);draw()}setInterval(()=>{if(document.getElementById('hort3overlay'))return;let s=document.getElementById('sv');if(!s||document.getElementById('hort3launch'))return;let b=document.createElement('button');b.id='hort3launch';b.textContent='🌱 Vista 3D · prova';b.onclick=open;s.parentElement.insertBefore(b,s)},1500)})();";

    private final Runnable hideLovableBadge = new Runnable() {
        @Override public void run() {
            if (getBridge() != null && getBridge().getWebView() != null) {
                getBridge().getWebView().evaluateJavascript(
                    "(function(){" +
                    "if(document.getElementById('hort-hide-lovable-badge'))return;" +
                    "const style=document.createElement('style');" +
                    "style.id='hort-hide-lovable-badge';" +
                    "style.textContent='#lovable-badge{display:none!important;visibility:hidden!important;pointer-events:none!important}';" +
                    "(document.head||document.documentElement).appendChild(style);" +
                    "})();",
                    null
                );
            }
            if (attempts++ < 30) appHandler.postDelayed(this, 1000);
        }
    };

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        appHandler.postDelayed(hideLovableBadge, 500);
        appHandler.postDelayed(() -> { if (getBridge() != null && getBridge().getWebView() != null) getBridge().getWebView().evaluateJavascript(HORT_3D, null); }, 2000);
    }

    @Override public void onDestroy() {
        appHandler.removeCallbacks(hideLovableBadge);
        super.onDestroy();
    }
}
