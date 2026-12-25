package cat.elmeuhort.app;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    private final Handler appHandler = new Handler(Looper.getMainLooper());
    private int attempts = 0;
    private static final String HORT_3D = "(()=>{if(window.hort3Native)return;window.hort3Native=true;\nconst esc=s=>String(s??'').replace(/[&<>\"']/g,c=>({'&':'&amp;','<':'&lt;','>':'&gt;','\"':'&quot;',\"'\":'&#39;'}[c]));\nfunction open(){let idx,g;try{idx=JSON.parse(localStorage.getItem('hortidx'));g=JSON.parse(localStorage.getItem('hort2g:'+idx.cur))}catch(e){}if(!g||!g.garden){alert(\"No s'han pogut llegir les dades de l'hort.\");return}\nlet old=document.getElementById('hort3overlay');if(old)old.remove();\nconst panel=document.createElement('section');panel.id='hort3overlay';panel.style.cssText='position:fixed;inset:0;z-index:9999;background:#f4f3e8;color:#253b20;overflow:auto;padding:16px;box-sizing:border-box;font:16px system-ui';\npanel.innerHTML='<button id=\"h3close\" style=\"float:right;padding:10px\">Tanca ✕</button><h2>El meu hort · 3D experimental</h2><p>Vista orientativa i de només lectura</p><div id=\"h3scene\"></div><label>Inclinació <input id=\"h3tilt\" type=\"range\" min=\"0.3\" max=\"0.7\" step=\"0.05\" value=\"0.5\"></label><p>Plantes translúcides: previstes. Alçada estimada segons l’etapa GDD quan està disponible. Sense dades: mida inicial, no real.</p>';document.body.appendChild(panel);panel.querySelector('#h3close').onclick=()=>panel.remove();\nfunction draw(){const gw=Number(g.garden.w)||1,gh=Number(g.garden.h)||1,t=+panel.querySelector('#h3tilt').value,scale=Math.min(270/gw,200/(gh*t+gw*.3)),p=(x,y,z=0)=>[180+(x-gw/2)*scale+(y-gh/2)*scale*.32,45+x*scale*.3+y*scale*t-z*scale],poly=(a,f,stroke='none')=>'<polygon points=\"'+a.map(q=>q.join(',')).join(' ')+'\" fill=\"'+f+'\" stroke=\"'+stroke+'\" stroke-width=\".7\"/>';let out=poly([p(0,0),p(gw,0),p(gw,gh),p(0,gh)],'#b9ca91','#718651');\nfor(const b of [...(g.beds||[])].sort((a,b)=>a.x+a.y-b.x-b.y)){const x=b.x,y=b.y,w=b.w,h=b.h,z=.12;out+=poly([p(x,y),p(x+w,y),p(x+w,y,z),p(x,y,z)],'#95613c')+poly([p(x+w,y),p(x+w,y+h),p(x+w,y+h,z),p(x+w,y,z)],'#70462d')+poly([p(x+w,y+h),p(x,y+h),p(x,y+h,z),p(x+w,y+h,z)],'#a46c48')+poly([p(x,y,z),p(x+w,y,z),p(x+w,y+h,z),p(x,y+h,z)],'#795536','#4f3826');\nlet dims;try{dims=gDims(b)}catch(e){const sh=Math.min(w,h),lg=Math.max(w,h),cols=Math.max(1,Math.min(3,b.gc||Math.round(sh/.3)));dims={cols,rows:Math.max(1,Math.round(lg/(sh/cols)))}}const nx=w<=h?dims.cols:dims.rows,ny=w<=h?dims.rows:dims.cols;\nfor(const [key,id] of Object.entries(b.cells||{})){const [row,col]=key.split(',').map(Number),c=(b.crops||[]).find(c=>c.id==id);if(!c||row>=dims.rows||col>=dims.cols)continue;const ix=w<=h?col:row,iy=w<=h?row:col,x0=x+w*ix/nx,y0=y+h*iy/ny,x1=x+w*(ix+1)/nx,y1=y+h*(iy+1)/ny;out+=poly([p(x0,y0,z+.01),p(x1,y0,z+.01),p(x1,y1,z+.01),p(x0,y1,z+.01)],'#896943','#b99b6d');let st=null;try{st=stageOf(c)}catch(e){}let height=c.sown?([.06,.13,.24,.4,.55,.55][st?.i]||.12):.08;let count=1;try{count=Math.max(1,Math.min(12,plantsFor(b,c,1).pl||1))}catch(e){}const cols=Math.ceil(Math.sqrt(count)),rows=Math.ceil(count/cols);for(let i=0;i<count;i++){const a=p(x0+(i%cols+.5)*(x1-x0)/cols,y0+(Math.floor(i/cols)+.5)*(y1-y0)/rows,z),top=p(x0+(i%cols+.5)*(x1-x0)/cols,y0+(Math.floor(i/cols)+.5)*(y1-y0)/rows,z+height),rad=Math.max(2,Math.min(9,height*scale*.4));out+='<g opacity=\"'+(c.sown?1:.4)+'\"><line x1=\"'+a[0]+'\" y1=\"'+a[1]+'\" x2=\"'+top[0]+'\" y2=\"'+top[1]+'\" stroke=\"#547b38\" stroke-width=\"2\"/><ellipse cx=\"'+(top[0]-rad*.4)+'\" cy=\"'+top[1]+'\" rx=\"'+rad+'\" ry=\"'+rad*.5+'\" transform=\"rotate(-25 '+(top[0]-rad*.4)+' '+top[1]+')\" fill=\"#5b913e\"/><ellipse cx=\"'+(top[0]+rad*.4)+'\" cy=\"'+(top[1]-rad*.2)+'\" rx=\"'+rad+'\" ry=\"'+rad*.5+'\" transform=\"rotate(25 '+(top[0]+rad*.4)+' '+(top[1]-rad*.2)+')\" fill=\"#83a64e\"/></g>'}}\nconst label=p(x+w/2,y+h,z);out+='<text x=\"'+label[0]+'\" y=\"'+(label[1]+12)+'\" text-anchor=\"middle\" font-size=\"10\" fill=\"#24391d\">'+esc(b.name)+'</text>'}\npanel.querySelector('#h3scene').innerHTML='<svg viewBox=\"0 0 360 330\" width=\"100%\" role=\"img\" aria-label=\"Vista tridimensional de l’hort\">'+out+'</svg>'}\npanel.querySelector('#h3tilt').oninput=draw;draw()}\nsetInterval(()=>{if(document.getElementById('hort3overlay'))return;const svg=document.getElementById('sv');if(!svg||document.getElementById('hort3launch'))return;const b=document.createElement('button');b.id='hort3launch';b.textContent='🌱 Vista 3D · prova';b.style.cssText='display:block;margin:10px auto;padding:10px 16px;border:1px solid #769653;border-radius:20px;background:#e1eccd;color:#28451c;font:600 14px system-ui';b.onclick=open;svg.parentElement.insertBefore(b,svg)},1500);\n})();";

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
