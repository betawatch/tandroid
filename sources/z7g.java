// default package

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class z7g {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, y7g y7gVar) {
        if (!c8g.c.b()) {
            o4g.c("This method is not supported by the current version of the framework and the current WebView APK");
            return;
        }
        e8g c = c(webView);
        c.a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new oz0(new pcb(y7gVar, (byte) 7)));
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static e8g c(WebView webView) {
        if (!c8g.e.b() || !a) {
            return new e8g(d8g.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = b;
        e8g e8gVar = (e8g) weakHashMap.get(webView);
        if (e8gVar != null) {
            return e8gVar;
        }
        e8g e8gVar2 = new e8g(d8g.a.createWebView(webView));
        weakHashMap.put(webView, e8gVar2);
        return e8gVar2;
    }
}
