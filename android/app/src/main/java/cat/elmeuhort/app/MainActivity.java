package cat.elmeuhort.app;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.EdgeToEdge;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    private final Handler appHandler = new Handler(Looper.getMainLooper());
    private int attempts = 0;

    private final Runnable enhanceApp = new Runnable() {
        @Override public void run() {
            if (getBridge() != null && getBridge().getWebView() != null) {
                getBridge().getWebView().evaluateJavascript(
                    "(function(){" +
                    "const hide=()=>document.querySelectorAll('#lovable-badge').forEach(e=>{e.style.setProperty('display','none','important');e.style.setProperty('visibility','hidden','important')});" +
                    "const dimensions=()=>{const norm=s=>(s||'').normalize('NFD').replace(/[\\u0300-\\u036f]/g,'').toLowerCase().replace(/\\s+/g,' ').trim();const labels=Array.from(document.querySelectorAll('label')).filter(e=>/^(amplada|llargada)/i.test(norm(e.innerText))&&e.getClientRects().length);if(labels.length<2)return;let common=labels[0].parentElement;while(common&&!labels.every(l=>common.contains(l)))common=common.parentElement;if(!common)return;common.style.setProperty('display','flex','important');common.style.setProperty('flex-direction','row','important');common.style.setProperty('flex-wrap','wrap','important');common.style.setProperty('justify-content','center','important');common.style.setProperty('align-items','flex-start','important');common.style.setProperty('gap','16px','important');common.style.setProperty('width','100%','important');common.style.setProperty('margin-inline','auto','important');labels.forEach(l=>{let w=l.parentElement||l;for(let n=0;n<3&&w.parentElement&&w.parentElement!==common;n++)w=w.parentElement;w.style.setProperty('flex','0 1 300px','important');w.style.setProperty('width','min(100%, 300px)','important');w.style.setProperty('max-width','300px','important');w.style.setProperty('margin-inline','auto','important');w.style.setProperty('min-width','0','important');l.style.setProperty('display','block','important');l.style.setProperty('width','100%','important');const input=l.control||(l.htmlFor?document.getElementById(l.htmlFor):w.querySelector('input'));if(input){input.style.setProperty('width','100%','important');input.style.setProperty('max-width','100%','important');input.style.setProperty('min-width','0','important');input.style.setProperty('box-sizing','border-box','important')}})};" +
                    "const authorship=()=>{if(document.getElementById('hort-native-authorship'))return;const norm=s=>(s||'').normalize('NFD').replace(/[\\u0300-\\u036f]/g,'').toLowerCase().replace(/\\s+/g,' ').trim();const all=Array.from(document.querySelectorAll('body *')).filter(e=>e.getClientRects().length);const save=all.find(e=>e.children.length===0&&norm(e.textContent).includes('desa una copia al mobil'));const restore=all.find(e=>e.children.length===0&&norm(e.textContent).includes('recupera una copia'));const heading=all.find(e=>e.children.length===0&&norm(e.textContent).includes('copia de seguretat'));if(!save||!restore||!heading)return;let target=null;for(let p=restore.parentElement,n=0;p&&n<14;p=p.parentElement,n++){if(p.contains(save)&&p.contains(heading)){target=p;break}}if(!target)return;const style=getComputedStyle(target);const c=document.createElement('section');c.id='hort-native-authorship';c.style.cssText='display:block;clear:both;margin:18px 0 0;padding:16px;border:1px solid '+(style.borderColor||'#d6d3d1')+';border-radius:16px;background:'+(style.backgroundColor&&style.backgroundColor!=='rgba(0, 0, 0, 0)'?style.backgroundColor:'var(--card,#fff)')+';color:var(--foreground,inherit);font:inherit;width:100%;box-sizing:border-box';const t=document.createElement('h3');t.textContent='Autoria i drets d’ús';t.style.cssText='font-size:1.15rem;font-weight:600;margin:0 0 12px';const p=document.createElement('p');p.textContent='El meu hort és una creació de Ferran Coca Verdaguer.';p.style.cssText='margin:0 0 10px;line-height:1.5';const q=document.createElement('p');q.textContent='Tots els drets reservats. No es permet reproduir, copiar, modificar, distribuir ni reutilitzar aquesta aplicació, totalment o parcialment, sense autorització prèvia i expressa de l’autor.';q.style.cssText='margin:0;line-height:1.5';c.append(t,p,q);target.appendChild(c)};" +
                    "const run=()=>{hide();dimensions();authorship()};run();if(!window.__hortNativeEnhance){window.__hortNativeEnhance=new MutationObserver(run);window.__hortNativeEnhance.observe(document.documentElement,{childList:true,subtree:true,attributes:true,attributeFilter:['class','aria-selected','data-state']});document.addEventListener('click',()=>setTimeout(run,180),true);window.addEventListener('resize',run)}" +
                    "})();", null);
            }
            if (attempts++ < 30) appHandler.postDelayed(this, 1000);
        }
    };

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        appHandler.postDelayed(enhanceApp, 500);
    }

    @Override public void onDestroy() {
        appHandler.removeCallbacks(enhanceApp);
        super.onDestroy();
    }
}
