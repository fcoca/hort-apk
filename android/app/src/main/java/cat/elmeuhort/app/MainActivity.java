package cat.elmeuhort.app;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebSettings;
import android.webkit.WebView;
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
                    "const authorship=()=>{const existing=document.getElementById('hort-native-authorship');if(existing){if(existing.dataset.placed==='true')return;existing.remove()}const norm=s=>(s||'').normalize('NFD').replace(/[\\u0300-\\u036f]/g,'').toLowerCase().replace(/\\s+/g,' ').trim();const all=Array.from(document.querySelectorAll('body *')).filter(e=>e.getClientRects().length);const leaf=s=>all.find(e=>e.children.length===0&&norm(e.textContent)===s);const heading=leaf('copia de seguretat'),save=leaf('desa una copia al mobil'),restore=leaf('recupera una copia');if(!heading||!save||!restore)return;let backup=null;for(let p=heading.parentElement,n=0;p&&n<14;p=p.parentElement,n++){if(p.contains(save)&&p.contains(restore)){backup=p;break}}if(!backup||!backup.parentElement)return;const card=backup.cloneNode(false);card.id='hort-native-authorship';card.dataset.placed='true';card.removeAttribute('aria-labelledby');card.style.removeProperty('height');card.style.removeProperty('max-height');card.style.setProperty('display','block','important');card.style.setProperty('width','100%','important');card.style.setProperty('box-sizing','border-box','important');card.style.setProperty('margin-top','16px','important');card.style.setProperty('overflow','visible','important');const title=heading.cloneNode(false);title.textContent='Autoria i drets d’ús';title.style.removeProperty('margin-top');const source=Array.from(backup.querySelectorAll('*')).find(e=>e.children.length===0&&norm(e.textContent).startsWith('es baixa un fitxer json amb tots els horts'));const makeText=(value,margin)=>{const p=source?source.cloneNode(false):document.createElement('p');p.textContent=value;p.style.removeProperty('margin-top');p.style.setProperty('display','block','important');p.style.setProperty('margin-bottom',margin,'important');p.style.setProperty('white-space','normal','important');p.style.setProperty('font-style','italic','important');p.style.setProperty('font-family','Georgia,serif','important');p.style.setProperty('line-height','1.5','important');return p};const p=makeText('El meu hort és una creació de Ferran Coca Verdaguer.','12px');const email=makeText('Contacte: fcoca.verdaguer@gmail.com','12px');email.style.setProperty('font-style','normal','important');email.style.setProperty('font-family','inherit','important');const q=makeText('Tots els drets reservats. No es permet reproduir, copiar, modificar, distribuir ni reutilitzar aquesta aplicació, totalment o parcialment, sense autorització prèvia i expressa de l’autor.','0');card.append(title,p,email,q);backup.insertAdjacentElement('afterend',card)};" +
                    "const bottomSpace=()=>{const norm=s=>(s||'').normalize('NFD').replace(/[\\u0300-\\u036f]/g,'').toLowerCase().replace(/\\s+/g,' ').trim();const fab=Array.from(document.querySelectorAll('button,[role=button],a')).find(e=>e.getClientRects().length&&norm(e.innerText||e.textContent).includes('accio'));const fr=fab?fab.getBoundingClientRect():null;const nodes=new Set([document.scrollingElement,...document.querySelectorAll('body *')]);nodes.forEach(el=>{if(!el)return;const cs=getComputedStyle(el),oy=cs.overflowY;const isPage=el===document.scrollingElement;const isRealScroller=(oy==='auto'||oy==='scroll')&&el.clientHeight>120&&el.scrollHeight>el.clientHeight+24;if(!isPage&&!isRealScroller){if(el.dataset.hortBasePadding!==undefined){el.style.removeProperty('padding-bottom');el.style.removeProperty('scroll-padding-bottom');delete el.dataset.hortBasePadding}return}const rect=isPage?{top:0,bottom:window.innerHeight}:el.getBoundingClientRect();let extra=24;if(fr){const overlap=Math.max(0,Math.min(rect.bottom,fr.bottom)-Math.max(rect.top,fr.top));if(overlap>0)extra=Math.max(extra,rect.bottom-fr.top+16)}if(el.dataset.hortBasePadding===undefined)el.dataset.hortBasePadding=cs.paddingBottom;const base=el.dataset.hortBasePadding;el.style.setProperty('padding-bottom','calc('+base+' + '+Math.ceil(extra)+'px + env(safe-area-inset-bottom, 0px))','important');el.style.setProperty('scroll-padding-bottom',Math.ceil(extra+16)+'px','important')})};"" +
                    "const lockViewport=()=>{let m=document.querySelector('meta[name=viewport]');if(!m){m=document.createElement('meta');m.name='viewport';document.head.appendChild(m)}const v='width=device-width, initial-scale=1.0, minimum-scale=1.0, maximum-scale=1.0, user-scalable=no, viewport-fit=cover';if(m.content!==v)m.content=v;document.documentElement.style.setProperty('width','100%','important');document.documentElement.style.setProperty('max-width','100%','important');document.documentElement.style.setProperty('overflow-x','hidden','important');document.body.style.setProperty('max-width','100%','important');document.body.style.setProperty('overflow-x','hidden','important')};const run=()=>{lockViewport();hide();dimensions();authorship();bottomSpace()};run();if(!window.__hortNativeEnhance){window.__hortNativeEnhance=new MutationObserver(run);window.__hortNativeEnhance.observe(document.documentElement,{childList:true,subtree:true,attributes:true,attributeFilter:['class','aria-selected','data-state']});document.addEventListener('click',()=>setTimeout(run,180),true);window.addEventListener('resize',run);if(window.visualViewport){visualViewport.addEventListener('resize',run);visualViewport.addEventListener('scroll',run)}if(window.__hortLayoutObserver)window.__hortLayoutObserver.disconnect();window.__hortLayoutObserver=new ResizeObserver(()=>requestAnimationFrame(bottomSpace));window.__hortLayoutObserver.observe(document.documentElement)}" +
                    "})();", null);
            }
            if (attempts++ < 30) appHandler.postDelayed(this, 1000);
        }
    };

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        WebView webView = getBridge() != null ? getBridge().getWebView() : null;
        if (webView != null) {
            WebSettings settings = webView.getSettings();
            settings.setSupportZoom(false);
            settings.setBuiltInZoomControls(false);
            settings.setDisplayZoomControls(false);
            settings.setTextZoom(100);
            settings.setUseWideViewPort(false);
            settings.setLoadWithOverviewMode(false);
            webView.setInitialScale(100);
            webView.setLayoutParams(new android.view.ViewGroup.LayoutParams(
                android.view.ViewGroup.LayoutParams.MATCH_PARENT,
                android.view.ViewGroup.LayoutParams.MATCH_PARENT
            ));
        }
        appHandler.postDelayed(enhanceApp, 500);
    }

    @Override public void onDestroy() {
        appHandler.removeCallbacks(enhanceApp);
        super.onDestroy();
    }
}
