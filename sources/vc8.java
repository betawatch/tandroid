// default package

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.p;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vc8 extends WebViewClient {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ p c;

    public /* synthetic */ vc8(p pVar, Context context, byte b) {
        this.a = b;
        this.c = pVar;
        this.b = context;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        byte b = this.a;
        p pVar = this.c;
        switch (b) {
            case 0:
                super.onPageFinished(webView, str);
                pVar.A0 = false;
                pVar.O0(true, false);
                pVar.R0();
                break;
            default:
                super.onPageFinished(webView, str);
                pVar.A0 = false;
                pVar.O0(true, false);
                pVar.R0();
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        byte b = this.a;
        p pVar = this.c;
        switch (b) {
            case 0:
                try {
                    if (bm.O1(pVar.getParentActivity())) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pVar.Z0, pVar.getParentActivity());
                        de deVar = alertDialog$Builder.a;
                        deVar.S = wi6.M0(2131752060, null);
                        deVar.U = bm.R2(wi6.M0(2131752061, null), -1, 0, new a58(this, (byte) 10), null);
                        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                        alertDialog$Builder.o();
                        break;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                    return false;
                }
                break;
            default:
                try {
                    if (bm.O1(pVar.getParentActivity())) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, pVar.Z0, pVar.getParentActivity());
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.S = wi6.M0(2131752060, null);
                        deVar2.U = bm.R2(wi6.M0(2131752061, null), -1, 0, new a58(this, (byte) 12), null);
                        alertDialog$Builder2.j(wi6.M0(2131747424, null), null);
                        alertDialog$Builder2.o();
                        break;
                    }
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return false;
                }
                break;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
    
        r8 = super.shouldOverrideUrlLoading(r13, r14);
     */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Uri parse;
        byte b = this.a;
        Context context = this.b;
        boolean z = true;
        p pVar = this.c;
        switch (b) {
            case 0:
                try {
                    Uri parse2 = Uri.parse(str);
                    if ("t.me".equals(parse2.getHost())) {
                        pVar.i0();
                    } else if (!p.i1.contains(parse2.getScheme())) {
                        if (p.h1.contains(parse2.getScheme())) {
                            return false;
                        }
                        try {
                            if (pVar.getParentActivity() != null) {
                                pVar.getParentActivity().startActivityForResult(new Intent("android.intent.action.VIEW", parse2), xw7.n3);
                            }
                        } catch (ActivityNotFoundException unused) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = pVar.q0;
                            deVar.U = wi6.M0(2131747022, null);
                            alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                            alertDialog$Builder.o();
                        }
                    }
                    return true;
                } catch (Exception unused2) {
                    return false;
                }
            default:
                pVar.E = !str.equals(pVar.y);
                try {
                    parse = Uri.parse(str);
                } catch (Exception unused3) {
                    z = super.shouldOverrideUrlLoading(webView, str);
                }
                if ("t.me".equals(parse.getHost())) {
                    pVar.i0();
                } else if (!p.i1.contains(parse.getScheme())) {
                    if (!p.h1.contains(parse.getScheme())) {
                        try {
                            if (pVar.getParentActivity() != null) {
                                pVar.getParentActivity().startActivityForResult(new Intent("android.intent.action.VIEW", parse), xw7.n3);
                            }
                        } catch (ActivityNotFoundException unused4) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                            de deVar2 = alertDialog$Builder2.a;
                            deVar2.S = pVar.q0;
                            deVar2.U = wi6.M0(2131747022, null);
                            alertDialog$Builder2.j(wi6.M0(2131747424, null), null);
                            alertDialog$Builder2.o();
                        }
                    }
                    z = super.shouldOverrideUrlLoading(webView, str);
                }
                return z;
        }
    }
}
