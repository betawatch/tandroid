// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class wu extends l0d {
    public final /* synthetic */ o C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override // l0d
    public final x0d getInstantViewLoader() {
        byte b = 0;
        m mVar = this.C0.v0[0];
        if (mVar.e()) {
            mw0 webView = mVar.getWebView();
            x0d x0dVar = mVar.F;
            if (webView != null) {
                if (x0dVar != null && (x0dVar.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                    mVar.F.d(mVar.getWebView());
                    return mVar.F;
                }
                if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                    return mVar.F;
                }
                x0d x0dVar2 = mVar.F;
                if (x0dVar2 != null) {
                    x0dVar2.a();
                    x0d x0dVar3 = mVar.F;
                    TLRPC.TL_webPage tL_webPage = x0dVar3.j;
                    if (tL_webPage != null) {
                        z0d.o(tL_webPage);
                        x0dVar3.j = null;
                    }
                    mVar.F = null;
                }
                x0d x0dVar4 = new x0d(mVar.M.Y);
                mVar.F = x0dVar4;
                mw0 webView2 = mVar.getWebView();
                if (!x0dVar4.b) {
                    x0dVar4.b = true;
                    x0dVar4.d = webView2.getUrl();
                    x0dVar4.e = webView2.getProgress();
                    x0dVar4.f = webView2.b;
                    x0dVar4.l = z0d.e(webView2, new w0d(x0dVar4, b));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = x0dVar4.d;
                    tL_messages_getWebPage.hash = 0;
                    x0dVar4.k = ConnectionsManager.getInstance(x0dVar4.a).sendRequest(tL_messages_getWebPage, new qs9(x0dVar4, (byte) 27));
                }
                return mVar.F;
            }
            if (x0dVar != null) {
                x0dVar.a();
                x0d x0dVar5 = mVar.F;
                TLRPC.TL_webPage tL_webPage2 = x0dVar5.j;
                if (tL_webPage2 != null) {
                    z0d.o(tL_webPage2);
                    x0dVar5.j = null;
                }
                mVar.F = null;
            }
        } else {
            x0d x0dVar6 = mVar.F;
            if (x0dVar6 != null) {
                x0dVar6.a();
                x0d x0dVar7 = mVar.F;
                TLRPC.TL_webPage tL_webPage3 = x0dVar7.j;
                if (tL_webPage3 != null) {
                    z0d.o(tL_webPage3);
                    x0dVar7.j = null;
                }
                mVar.F = null;
                return null;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = co2.f(this.b0, this.x, this.E);
        ge0 ge0Var = this.N;
        ge0Var.a(f2);
        ge0Var.b(co2.f(this.b0, this.x, this.E));
        this.M.invalidate();
        o oVar = this.C0;
        fb fbVar = oVar.j0;
        if (fbVar != null) {
            fbVar.setOpenProgress(f);
        }
        sx sxVar = oVar.L;
        if (sxVar != null) {
            sxVar.u();
        }
    }

    public final void k(boolean z) {
        if (this.a0 != z) {
            ValueAnimator valueAnimator = this.x0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.a0 = z;
            byte b = 0;
            wc wcVar = this.c0;
            if (z) {
                int i = this.d0;
                int i2 = rha.m0;
                if (i != i2) {
                    this.d0 = i2;
                    wcVar.setHint(nd6.a0(null, null, 2131754344, ty9.a().a));
                }
            }
            wcVar.setVisibility(0);
            this.N.c(true, (this.v0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, z ? 1.0f : 0.0f);
            this.x0 = ofFloat;
            ofFloat.addUpdateListener(new w1c(this, (byte) 23));
            this.x0.addListener(new b4a((byte) 18, this, z));
            this.x0.setInterpolator(r53.h);
            this.x0.setDuration(360L);
            this.x0.start();
            hm.r(new e0d(this, b));
            hm.d3(new e0d(this, b), this.a0 ? 100L : 0L);
        }
        fb fbVar = this.C0.j0;
        if (fbVar != null) {
            fbVar.setOpened(z);
        }
    }

    @Override // l0d, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.C0.j0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}
