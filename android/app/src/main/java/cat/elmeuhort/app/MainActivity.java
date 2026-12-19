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
                    "const dimensions=()=>{const ls=Array.from(document.querySelectorAll('label')).filter(e=>/^(amplada|llargada)/i.test((e.innerText||'').trim()));if(ls.length<2)return;const w=ls[0].parentElement&&ls[0].parentElement.parentElement;if(!w||!w.contains(ls[1]))return;w.style.setProperty('display','grid','important');w.style.setProperty('grid-template-columns',innerWidth<350?'minmax(0,1fr)':'repeat(2,minmax(0,1fr))','important');w.style.setProperty('gap','12px','important');w.style.setProperty('width','100%','important');w.style.setProperty('min-width','0','important');ls.forEach(l=>{l.style.setProperty('display','block','important');l.style.setProperty('min-width','0','important');const f=l.parentElement;if(f){f.style.setProperty('width','100%','important');f.style.setProperty('min-width','0','important')}const i=l.control||(l.htmlFor?document.getElementById(l.htmlFor):f&&f.querySelector('input'));if(i){['width','max-width'].forEach(p=>i.style.setProperty(p,'100%','important'));i.style.setProperty('min-width','0','important');i.style.setProperty('box-sizing','border-box','important')}})};" +
                    "const authorship=()=>{if(document.getElementById('hort-native-authorship'))return;const norm=s=>(s||'').normalize('NFD').replace(/[\\u0300-\\u036f]/g,'').toLowerCase().replace(/\\s+/g,' ').trim();const labels=Array.from(document.querySelectorAll('label')).filter(e=>/^(amplada|llargada)/i.test(norm(e.innerText))&&e.getClientRects().length);if(labels.length<2)return;const hs=Array.from(document.querySelectorAll('h1,h2,h3,h4,h5,h6,[role=heading]'));const h=hs.find(e=>norm(e.innerText).includes('dimensions de l\'hort'));let target=null;if(h){for(let p=h.parentElement,n=0;p&&n<7;p=p.parentElement,n++){if(labels.every(l=>p.contains(l))){target=p;break}}}if(!target){for(let p=labels[0].parentElement,n=0;p&&n<7;p=p.parentElement,n++){if(labels.every(l=>p.contains(l))){target=p;break}}}if(!target)return;const c=document.createElement('section');c.id='hort-native-authorship';c.style.cssText='margin:16px 0;padding:16px;border:1px solid var(--border,#d6d3d1);border-radius:12px;background:var(--card,#fff);color:var(--foreground,inherit);font:inherit';const t=document.createElement('h3');t.textContent='Autoria i drets d’ús';t.style.cssText='font-size:1rem;font-weight:650;margin:0 0 8px';const p=document.createElement('p');p.textContent='El meu hort és una creació de Ferran Coca Verdaguer.';p.style.cssText='margin:0 0 8px;line-height:1.5';const q=document.createElement('p');q.textContent='Tots els drets reservats. No es permet reproduir, copiar, modificar, distribuir ni reutilitzar aquesta aplicació, totalment o parcialment, sense autorització prèvia i expressa de l’autor.';q.style.cssText='margin:0;line-height:1.5;font-size:.9rem';c.append(t,p,q);target.insertAdjacentElement('afterend',c)};" +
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
