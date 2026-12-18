// default package

import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class zid extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ fjd d;

    public zid(fjd fjdVar, InputStream inputStream) {
        this.d = fjdVar;
        this.c = inputStream;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        InputStream a;
        String str2;
        if (this.a) {
            this.a = false;
            String y2 = cm.y2(null, R.raw.instant);
            boolean z = g31.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(ny6.m("<script>\n", y2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        fjd fjdVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            zpa zpaVar = fjdVar.b;
            qu6 qu6Var = zpaVar != null ? (qu6) ((HashMap) zpaVar.d).get(str) : null;
            if (qu6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            ru6 ru6Var = (ru6) qu6Var.a.get("content-type");
            String str3 = ru6Var == null ? null : ru6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = qu6Var.a();
                str2 = str3;
            } catch (IOException e) {
                pj4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                zpa zpaVar2 = fjdVar.b;
                qu6 qu6Var2 = zpaVar2 != null ? (qu6) ((ArrayList) zpaVar2.c).get(0) : null;
                if (qu6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = qu6Var2.a();
                } catch (IOException e2) {
                    pj4.g(e2, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        }
        return new WebResourceResponse(str2, null, a);
    }
}
