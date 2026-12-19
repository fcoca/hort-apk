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
                    "const dimensions=()=>{const norm=s=>(s||'').normalize('NFD').replace(/[\\u0300-\\u036f]/g,'').toLowerCase().replace(/\\s+/g,' ').trim();const labels=Array.from(document.querySelectorAll('label')).filter(e=>/^(amplada|llargada)/i.test(norm(e.innerText))&&e.getClientRects().length);if(labels.length<2)return;const hs=Array.from(document.querySelectorAll('h1,h2,h3,h4,h5,h6,[role=heading]'));const h=hs.find(e=>norm(e.innerText).includes('dimensions de l\\'hort'));const ps=Array.from(document.querySelectorAll('p,div,span')).filter(e=>norm(e.innerText).startsWith('els bancals es mesuren')&&e.children.length<3);const desc=ps.sort((a,b)=>(a.innerText||'').length-(b.innerText||'').length)[0];let card=h||labels[0];for(let p=card.parentElement,n=0;p&&n<8;p=p.parentElement,n++){if(labels.every(l=>p.contains(l))&&(!desc||p.contains(desc))){card=p;break}}if(!card||!labels.every(l=>card.contains(l)))return;card.style.setProperty('display','grid','important');card.style.setProperty('grid-template-columns',innerWidth<350?'minmax(0,1fr)':'repeat(2,minmax(0,1fr))','important');card.style.setProperty('column-gap','16px','important');card.style.setProperty('row-gap','12px','important');card.style.setProperty('align-items','start','important');const expose=e=>{let x=e;while(x&&x.parentElement&&x.parentElement!==card){x.parentElement.style.setProperty('display','contents','important');x=x.parentElement}return x};if(h){const x=expose(h);if(x){x.style.setProperty('grid-column','1 / -1','important');x.style.setProperty('grid-row','1','important');x.style.setProperty('width','100%','important')}}if(desc&&card.contains(desc)){const x=expose(desc);if(x){x.style.setProperty('grid-column','1 / -1','important');x.style.setProperty('grid-row','2','important');x.style.setProperty('width','100%','important');x.style.setProperty('margin','0 0 8px','important')}}labels.forEach((l,i)=>{let f=l.parentElement||l;const x=expose(f);if(x){x.style.setProperty('grid-column',innerWidth<350?'1 / -1':(i===0?'1':'2'),'important');x.style.setProperty('grid-row',innerWidth<350?String(3+i):'3','important');x.style.setProperty('width','100%','important');x.style.setProperty('min-width','0','important')}l.style.setProperty('display','block','important');l.style.setProperty('width','100%','important');const input=l.control||(l.htmlFor?document.getElementById(l.htmlFor):f.querySelector('input'));if(input){input.style.setProperty('width','100%','important');input.style.setProperty('max-width','100%','important');input.style.setProperty('min-width','0','important');input.style.setProperty('box-sizing','border-box','important')}})};" +
                    "const authorship=()=>{if(document.getElementById('hort-native-authorship'))return;const norm=s=>(s||'').normalize('NFD').replace(/[\\u0300-\\u036f]/g,'').toLowerCase().replace(/\\s+/g,' ').trim();const labels=Array.from(document.querySelectorAll('label')).filter(e=>/^(amplada|llargada)/i.test(norm(e.innerText))&&e.getClientRects().length);if(labels.length<2)return;const h=Array.from(document.querySelectorAll('h1,h2,h3,h4,h5,h6,[role=heading]')).find(e=>norm(e.innerText).includes('dimensions de l\\'hort'));const desc=Array.from(document.querySelectorAll('p,div,span')).filter(e=>norm(e.innerText).startsWith('els bancals es mesuren')&&e.children.length<3).sort((a,b)=>(a.innerText||'').length-(b.innerText||'').length)[0];let card=h||labels[0];for(let p=card.parentElement,n=0;p&&n<8;p=p.parentElement,n++){if(labels.every(l=>p.contains(l))&&(!desc||p.contains(desc))){card=p;break}}if(!card||!labels.every(l=>card.contains(l)))return;const c=document.createElement('section');c.id='hort-native-authorship';c.style.cssText='grid-column:1 / -1;margin:16px 0 0;padding:16px;border:1px solid var(--border,#d6d3d1);border-radius:12px;background:var(--card,#fff);color:var(--foreground,inherit);font:inherit;width:100%;box-sizing:border-box';const t=document.createElement('h3');t.textContent='Autoria i drets d’ús';t.style.cssText='font-size:1rem;font-weight:650;margin:0 0 8px';const p=document.createElement('p');p.textContent='El meu hort és una creació de Ferran Coca Verdaguer.';p.style.cssText='margin:0 0 8px;line-height:1.5';const q=document.createElement('p');q.textContent='Tots els drets reservats. No es permet reproduir, copiar, modificar, distribuir ni reutilitzar aquesta aplicació, totalment o parcialment, sense autorització prèvia i expressa de l’autor.';q.style.cssText='margin:0;line-height:1.5;font-size:.9rem';c.append(t,p,q);card.appendChild(c)};" +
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
