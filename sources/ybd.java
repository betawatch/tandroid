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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class ybd extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ dcd d;

    public ybd(dcd dcdVar, InputStream inputStream) {
        this.d = dcdVar;
        this.c = inputStream;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        InputStream a;
        String str2;
        if (this.a) {
            this.a = false;
            String z2 = bm.z2(null, R.raw.instant);
            boolean z = l21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(ho4.x("<script>\n", z2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        dcd dcdVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            yja yjaVar = dcdVar.b;
            yp6 yp6Var = yjaVar != null ? (yp6) ((HashMap) yjaVar.d).get(str) : null;
            if (yp6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            zp6 zp6Var = (zp6) yp6Var.a.get("content-type");
            String str3 = zp6Var == null ? null : zp6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = yp6Var.a();
                str2 = str3;
            } catch (IOException e) {
                zf4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                yja yjaVar2 = dcdVar.b;
                yp6 yp6Var2 = yjaVar2 != null ? (yp6) ((ArrayList) yjaVar2.c).get(0) : null;
                if (yp6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = yp6Var2.a();
                } catch (IOException e2) {
                    zf4.g(e2, true);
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
