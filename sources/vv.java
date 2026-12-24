// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getWebPage;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class vv extends eld {
    public final /* synthetic */ o F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv(o oVar, Activity activity) {
        super(activity);
        this.F0 = oVar;
    }

    @Override // eld
    public final qld getInstantViewLoader() {
        byte b = 0;
        m mVar = this.F0.y0[0];
        if (mVar.e()) {
            hy0 webView = mVar.getWebView();
            qld qldVar = mVar.I;
            if (webView != null) {
                if (qldVar != null && (qldVar.f != mVar.getWebView().b || mVar.I.e != mVar.getWebView().getProgress())) {
                    mVar.I.d(mVar.getWebView());
                    return mVar.I;
                }
                if (mVar.I != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.I.d)) {
                    return mVar.I;
                }
                qld qldVar2 = mVar.I;
                if (qldVar2 != null) {
                    qldVar2.a();
                    qld qldVar3 = mVar.I;
                    TLRPC.TL_webPage tL_webPage = qldVar3.j;
                    if (tL_webPage != null) {
                        sld.o(tL_webPage);
                        qldVar3.j = null;
                    }
                    mVar.I = null;
                }
                qld qldVar4 = new qld(mVar.P.b0);
                mVar.I = qldVar4;
                hy0 webView2 = mVar.getWebView();
                if (!qldVar4.b) {
                    qldVar4.b = true;
                    qldVar4.d = webView2.getUrl();
                    qldVar4.e = webView2.getProgress();
                    qldVar4.f = webView2.b;
                    qldVar4.l = sld.e(webView2, new pld(qldVar4, b));
                    TLMethod_messages_getWebPage tLMethod_messages_getWebPage = new TLMethod_messages_getWebPage();
                    tLMethod_messages_getWebPage.url = qldVar4.d;
                    tLMethod_messages_getWebPage.hash = 0;
                    qldVar4.k = ConnectionsManager.getInstance(qldVar4.a).sendRequest(tLMethod_messages_getWebPage, new aka(qldVar4, (byte) 28));
                }
                return mVar.I;
            }
            if (qldVar != null) {
                qldVar.a();
                qld qldVar5 = mVar.I;
                TLRPC.TL_webPage tL_webPage2 = qldVar5.j;
                if (tL_webPage2 != null) {
                    sld.o(tL_webPage2);
                    qldVar5.j = null;
                }
                mVar.I = null;
            }
        } else {
            qld qldVar6 = mVar.I;
            if (qldVar6 != null) {
                qldVar6.a();
                qld qldVar7 = mVar.I;
                TLRPC.TL_webPage tL_webPage3 = qldVar7.j;
                if (tL_webPage3 != null) {
                    sld.o(tL_webPage3);
                    qldVar7.j = null;
                }
                mVar.I = null;
                return null;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = or2.f(this.e0, this.x, this.H);
        ag0 ag0Var = this.Q;
        ag0Var.a(f2);
        ag0Var.b(or2.f(this.e0, this.x, this.H));
        this.P.invalidate();
        o oVar = this.F0;
        ib ibVar = oVar.m0;
        if (ibVar != null) {
            ibVar.setOpenProgress(f);
        }
        sy syVar = oVar.O;
        if (syVar != null) {
            syVar.u();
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
            ad adVar = this.f0;
            if (z) {
                int i = this.g0;
                int i2 = yxa.k0;
                if (i != i2) {
                    this.g0 = i2;
                    adVar.setHint(xo6.a0(null, null, 2131754344, hea.a().a));
                }
            }
            adVar.setVisibility(0);
            this.Q.c(true, (this.y0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, z ? 1.0f : 0.0f);
            this.A0 = ofFloat;
            ofFloat.addUpdateListener(new zgd(this, (byte) 6));
            this.A0.addListener(new kua((byte) 16, this, z));
            this.A0.setInterpolator(m93.h);
            this.A0.setDuration(360L);
            this.A0.start();
            cn.r(new xkd(this, b));
            cn.h3(new xkd(this, b), this.d0 ? 100L : 0L);
        }
        ib ibVar = this.F0.m0;
        if (ibVar != null) {
            ibVar.setOpened(z);
        }
    }

    @Override // eld, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.F0.m0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}
