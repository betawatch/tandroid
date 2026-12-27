// default package

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class yx0 extends WebViewClient {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ zx0 b;

    public yx0(zx0 zx0Var, WebView webView) {
        this.b = zx0Var;
        this.a = webView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        int i = Build.VERSION.SDK_INT;
        cy0 cy0Var = this.b.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("newWebView.onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            cy0Var.b(sb.toString());
        } else {
            cy0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!an.O1(cy0Var.getContext())) {
                return true;
            }
            Context context = cy0Var.getContext();
            hy0 hy0Var = cy0Var.U;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hy0Var == null ? null : hy0Var.e, context);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = oo6.M0(2131752027, null);
            dfVar.X = an.S2(oo6.M0(2131752028, null), -1, 0, new lu0(this, (byte) 5), null);
            alertDialog$Builder.j(oo6.M0(2131747396, null), null);
            dfVar.setOnDismissListener(new n1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            lk4.g(e, true);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        hy0 hy0Var = this.b.e.U;
        if (hy0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = hy0.U0;
            hy0Var.E(parse, null, !hy0Var.s0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
