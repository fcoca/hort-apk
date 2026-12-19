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
                    "const authorship=()=>{const existing=document.getElementById('hort-native-authorship');if(existing){if(existing.dataset.placed==='true')return;existing.remove()}const norm=s=>(s||'').normalize('NFD').replace(/[\\u0300-\\u036f]/g,'').toLowerCase().replace(/\\s+/g,' ').trim();const all=Array.from(document.querySelectorAll('body *')).filter(e=>e.getClientRects().length);const leaf=s=>all.find(e=>e.children.length===0&&norm(e.textContent)===s);const heading=leaf('copia de seguretat'),save=leaf('desa una copia al mobil'),restore=leaf('recupera una copia');if(!heading||!save||!restore)return;let backup=null;for(let p=heading.parentElement,n=0;p&&n<14;p=p.parentElement,n++){if(p.contains(save)&&p.contains(restore)){backup=p;break}}if(!backup||!backup.parentElement)return;const card=document.createElement('section');card.id='hort-native-authorship';card.dataset.placed='true';card.style.cssText='display:block;position:relative;clear:both;width:100%;max-width:100%;box-sizing:border-box;margin:16px 0;padding:20px 16px;border:1px solid var(--border,#d6d3d1);border-radius:24px;background:var(--card,#fff);color:var(--foreground,inherit);font:inherit';const title=document.createElement('h2');title.textContent='Autoria i drets d’ús';title.style.cssText='font-family:inherit;font-size:1.35rem;font-weight:500;line-height:1.3;margin:0 0 12px;color:inherit';const p=document.createElement('p');p.textContent='El meu hort és una creació de Ferran Coca Verdaguer.';p.style.cssText='font:inherit;line-height:1.5;margin:0 0 10px;color:inherit';const q=document.createElement('p');q.textContent='Tots els drets reservats. No es permet reproduir, copiar, modificar, distribuir ni reutilitzar aquesta aplicació, totalment o parcialment, sense autorització prèvia i expressa de l’autor.';q.style.cssText='font:inherit;line-height:1.5;margin:0;color:inherit';card.append(title,p,q);backup.insertAdjacentElement('afterend',card)};" +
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
