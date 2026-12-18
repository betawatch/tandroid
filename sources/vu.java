// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class vu extends pid {
    public final /* synthetic */ o F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu(o oVar, Activity activity) {
        super(activity);
        this.F0 = oVar;
    }

    @Override // pid
    public final djd getInstantViewLoader() {
        byte b = 0;
        m mVar = this.F0.y0[0];
        if (mVar.e()) {
            ix0 webView = mVar.getWebView();
            djd djdVar = mVar.I;
            if (webView != null) {
                if (djdVar != null && (djdVar.f != mVar.getWebView().b || mVar.I.e != mVar.getWebView().getProgress())) {
                    mVar.I.d(mVar.getWebView());
                    return mVar.I;
                }
                if (mVar.I != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.I.d)) {
                    return mVar.I;
                }
                djd djdVar2 = mVar.I;
                if (djdVar2 != null) {
                    djdVar2.a();
                    djd djdVar3 = mVar.I;
                    TLRPC.TL_webPage tL_webPage = djdVar3.j;
                    if (tL_webPage != null) {
                        fjd.o(tL_webPage);
                        djdVar3.j = null;
                    }
                    mVar.I = null;
                }
                djd djdVar4 = new djd(mVar.P.b0);
                mVar.I = djdVar4;
                ix0 webView2 = mVar.getWebView();
                if (!djdVar4.b) {
                    djdVar4.b = true;
                    djdVar4.d = webView2.getUrl();
                    djdVar4.e = webView2.getProgress();
                    djdVar4.f = webView2.b;
                    djdVar4.l = fjd.e(webView2, new bjd(djdVar4, b));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = djdVar4.d;
                    tL_messages_getWebPage.hash = 0;
                    djdVar4.k = ConnectionsManager.getInstance(djdVar4.a).sendRequest(tL_messages_getWebPage, new cjd(djdVar4, b));
                }
                return mVar.I;
            }
            if (djdVar != null) {
                djdVar.a();
                djd djdVar5 = mVar.I;
                TLRPC.TL_webPage tL_webPage2 = djdVar5.j;
                if (tL_webPage2 != null) {
                    fjd.o(tL_webPage2);
                    djdVar5.j = null;
                }
                mVar.I = null;
            }
        } else {
            djd djdVar6 = mVar.I;
            if (djdVar6 != null) {
                djdVar6.a();
                djd djdVar7 = mVar.I;
                TLRPC.TL_webPage tL_webPage3 = djdVar7.j;
                if (tL_webPage3 != null) {
                    fjd.o(tL_webPage3);
                    djdVar7.j = null;
                }
                mVar.I = null;
                return null;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = lq2.f(this.e0, this.x, this.H);
        af0 af0Var = this.Q;
        af0Var.a(f2);
        af0Var.b(lq2.f(this.e0, this.x, this.H));
        this.P.invalidate();
        o oVar = this.F0;
        ib ibVar = oVar.m0;
        if (ibVar != null) {
            ibVar.setOpenProgress(f);
        }
        rx rxVar = oVar.O;
        if (rxVar != null) {
            rxVar.u();
        }
    }

    public final void k(boolean z) {
        if (this.d0 != z) {
            ValueAnimator valueAnimator = this.A0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.d0 = z;
            byte b = 0;
            uu0 uu0Var = this.f0;
            if (z) {
                int i = this.g0;
                int i2 = hwa.l0;
                if (i != i2) {
                    this.g0 = i2;
                    uu0Var.setHint(on6.a0(null, null, 2131754344, sca.a().a));
                }
            }
            uu0Var.setVisibility(0);
            this.Q.c(true, (this.y0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, z ? 1.0f : 0.0f);
            this.A0 = ofFloat;
            ofFloat.addUpdateListener(new oed(this, (byte) 5));
            this.A0.addListener(new tsa((byte) 16, this, z));
            this.A0.setInterpolator(i83.h);
            this.A0.setDuration(360L);
            this.A0.start();
            cm.r(new jid(this, b));
            cm.g3(new jid(this, b), this.d0 ? 100L : 0L);
        }
        ib ibVar = this.F0.m0;
        if (ibVar != null) {
            ibVar.setOpened(z);
        }
    }

    @Override // pid, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.F0.m0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}
