// default package

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class x7d {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, w7d w7dVar) {
        if (!a8d.c.b()) {
            odc.f("This method is not supported by the current version of the framework and the current WebView APK");
            return;
        }
        c8d c = c(webView);
        c.a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new xz0(new q79(w7dVar, (byte) 24)));
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static c8d c(WebView webView) {
        if (!a8d.e.b() || !a) {
            return new c8d(b8d.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = b;
        c8d c8dVar = (c8d) weakHashMap.get(webView);
        if (c8dVar != null) {
            return c8dVar;
        }
        c8d c8dVar2 = new c8d(b8d.a.createWebView(webView));
        weakHashMap.put(webView, c8dVar2);
        return c8dVar2;
    }
}
