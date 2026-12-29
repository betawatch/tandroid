// default package

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xc8 extends WebViewClient {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ m c;

    public /* synthetic */ xc8(m mVar, Context context, byte b) {
        this.a = b;
        this.c = mVar;
        this.b = context;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        byte b = this.a;
        m mVar = this.c;
        switch (b) {
            case 0:
                super.onPageFinished(webView, str);
                mVar.D0 = false;
                mVar.V0(true, false);
                mVar.Y0();
                break;
            default:
                super.onPageFinished(webView, str);
                mVar.D0 = false;
                mVar.V0(true, false);
                mVar.Y0();
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        byte b = this.a;
        m mVar = this.c;
        switch (b) {
            case 0:
                try {
                    if (nm.O1(mVar.getParentActivity())) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mVar.c1, mVar.getParentActivity());
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = fj6.M0(2131752027, null);
                        zeVar.X = nm.S2(fj6.M0(2131752028, null), -1, 0, new kv7(this, (byte) 22), null);
                        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                        alertDialog$Builder.o();
                        break;
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                    return false;
                }
                break;
            default:
                try {
                    if (nm.O1(mVar.getParentActivity())) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, mVar.c1, mVar.getParentActivity());
                        ze zeVar2 = alertDialog$Builder2.a;
                        zeVar2.V = fj6.M0(2131752027, null);
                        zeVar2.X = nm.S2(fj6.M0(2131752028, null), -1, 0, new kv7(this, (byte) 24), null);
                        alertDialog$Builder2.j(fj6.M0(2131747363, null), null);
                        alertDialog$Builder2.o();
                        break;
                    }
                } catch (Exception e2) {
                    ug4.g(e2, true);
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
        m mVar = this.c;
        switch (b) {
            case 0:
                try {
                    Uri parse2 = Uri.parse(str);
                    if ("t.me".equals(parse2.getHost())) {
                        mVar.q0();
                    } else if (!m.l1.contains(parse2.getScheme())) {
                        if (m.k1.contains(parse2.getScheme())) {
                            return false;
                        }
                        try {
                            if (mVar.getParentActivity() != null) {
                                mVar.getParentActivity().startActivityForResult(new Intent("android.intent.action.VIEW", parse2), ex7.n3);
                            }
                        } catch (ActivityNotFoundException unused) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = mVar.t0;
                            zeVar.X = fj6.M0(2131746961, null);
                            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                            alertDialog$Builder.o();
                        }
                    }
                    return true;
                } catch (Exception unused2) {
                    return false;
                }
            default:
                mVar.H = !str.equals(mVar.y);
                try {
                    parse = Uri.parse(str);
                } catch (Exception unused3) {
                    z = super.shouldOverrideUrlLoading(webView, str);
                }
                if ("t.me".equals(parse.getHost())) {
                    mVar.q0();
                } else if (!m.l1.contains(parse.getScheme())) {
                    if (!m.k1.contains(parse.getScheme())) {
                        try {
                            if (mVar.getParentActivity() != null) {
                                mVar.getParentActivity().startActivityForResult(new Intent("android.intent.action.VIEW", parse), ex7.n3);
                            }
                        } catch (ActivityNotFoundException unused4) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                            ze zeVar2 = alertDialog$Builder2.a;
                            zeVar2.V = mVar.t0;
                            zeVar2.X = fj6.M0(2131746961, null);
                            alertDialog$Builder2.j(fj6.M0(2131747363, null), null);
                            alertDialog$Builder2.o();
                        }
                    }
                    z = super.shouldOverrideUrlLoading(webView, str);
                }
                return z;
        }
    }
}
