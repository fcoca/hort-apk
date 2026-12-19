package cat.elmeuhort.app;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.EdgeToEdge;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    private final Handler badgeHandler = new Handler(Looper.getMainLooper());
    private int badgeAttempts = 0;

    private final Runnable hideLovableBadge = new Runnable() {
        @Override
        public void run() {
            if (getBridge() != null && getBridge().getWebView() != null) {
                getBridge().getWebView().evaluateJavascript(
                    "(function() {" +
                    "  const hide = () => {" +
                    "    document.querySelectorAll('#lovable-badge, a[href*="utm_source=lovable-badge"]').forEach(el => {" +
                    "      const target = el.closest('#lovable-badge') || el;" +
                    "      target.style.setProperty('display', 'none', 'important');" +
                    "      target.style.setProperty('visibility', 'hidden', 'important');" +
                    "    });" +
                    "  };" +
                    "  hide();" +
                    "  if (!window.__hortLovableBadgeObserver) {" +
                    "    window.__hortLovableBadgeObserver = new MutationObserver(hide);" +
                    "    window.__hortLovableBadgeObserver.observe(document.documentElement, {childList:true, subtree:true});" +
                    "  }" +
                    "})();",
                    null
                );
            }
            if (badgeAttempts++ < 15) {
                badgeHandler.postDelayed(this, 1000);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        badgeHandler.postDelayed(hideLovableBadge, 500);
    }

    @Override
    protected void onDestroy() {
        badgeHandler.removeCallbacks(hideLovableBadge);
        super.onDestroy();
    }
}
