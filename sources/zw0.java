// default package

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class zw0 extends WebViewClient {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ ax0 b;

    public zw0(ax0 ax0Var, WebView webView) {
        this.b = ax0Var;
        this.a = webView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        int i = Build.VERSION.SDK_INT;
        dx0 dx0Var = this.b.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("newWebView.onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            dx0Var.b(sb.toString());
        } else {
            dx0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!nm.O1(dx0Var.getContext())) {
                return true;
            }
            Context context = dx0Var.getContext();
            hx0 hx0Var = dx0Var.U;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hx0Var == null ? null : hx0Var.e, context);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = fj6.M0(2131752027, null);
            zeVar.X = nm.S2(fj6.M0(2131752028, null), -1, 0, new nt0(this, (byte) 5), null);
            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
            zeVar.setOnDismissListener(new n1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            ug4.g(e, true);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        hx0 hx0Var = this.b.e.U;
        if (hx0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = hx0.U0;
            hx0Var.E(parse, null, !hx0Var.s0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
