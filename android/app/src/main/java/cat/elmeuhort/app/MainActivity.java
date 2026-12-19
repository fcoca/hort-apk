package cat.elmeuhort.app;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    private final Handler appHandler = new Handler(Looper.getMainLooper());
    private int attempts = 0;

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
    }

    @Override public void onDestroy() {
        appHandler.removeCallbacks(hideLovableBadge);
        super.onDestroy();
    }
}
