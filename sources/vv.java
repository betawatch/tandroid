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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class vv extends ujd {
    public final /* synthetic */ o F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv(o oVar, Activity activity) {
        super(activity);
        this.F0 = oVar;
    }

    @Override // ujd
    public final hkd getInstantViewLoader() {
        byte b = 0;
        m mVar = this.F0.y0[0];
        if (mVar.e()) {
            gy0 webView = mVar.getWebView();
            hkd hkdVar = mVar.I;
            if (webView != null) {
                if (hkdVar != null && (hkdVar.f != mVar.getWebView().b || mVar.I.e != mVar.getWebView().getProgress())) {
                    mVar.I.d(mVar.getWebView());
                    return mVar.I;
                }
                if (mVar.I != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.I.d)) {
                    return mVar.I;
                }
                hkd hkdVar2 = mVar.I;
                if (hkdVar2 != null) {
                    hkdVar2.a();
                    hkd hkdVar3 = mVar.I;
                    TLRPC.TL_webPage tL_webPage = hkdVar3.j;
                    if (tL_webPage != null) {
                        jkd.o(tL_webPage);
                        hkdVar3.j = null;
                    }
                    mVar.I = null;
                }
                hkd hkdVar4 = new hkd(mVar.P.b0);
                mVar.I = hkdVar4;
                gy0 webView2 = mVar.getWebView();
                if (!hkdVar4.b) {
                    hkdVar4.b = true;
                    hkdVar4.d = webView2.getUrl();
                    hkdVar4.e = webView2.getProgress();
                    hkdVar4.f = webView2.b;
                    hkdVar4.l = jkd.e(webView2, new gkd(hkdVar4, b));
                    TLMethod_messages_getWebPage tLMethod_messages_getWebPage = new TLMethod_messages_getWebPage();
                    tLMethod_messages_getWebPage.url = hkdVar4.d;
                    tLMethod_messages_getWebPage.hash = 0;
                    hkdVar4.k = ConnectionsManager.getInstance(hkdVar4.a).sendRequest(tLMethod_messages_getWebPage, new aja(hkdVar4, (byte) 27));
                }
                return mVar.I;
            }
            if (hkdVar != null) {
                hkdVar.a();
                hkd hkdVar5 = mVar.I;
                TLRPC.TL_webPage tL_webPage2 = hkdVar5.j;
                if (tL_webPage2 != null) {
                    jkd.o(tL_webPage2);
                    hkdVar5.j = null;
                }
                mVar.I = null;
            }
        } else {
            hkd hkdVar6 = mVar.I;
            if (hkdVar6 != null) {
                hkdVar6.a();
                hkd hkdVar7 = mVar.I;
                TLRPC.TL_webPage tL_webPage3 = hkdVar7.j;
                if (tL_webPage3 != null) {
                    jkd.o(tL_webPage3);
                    hkdVar7.j = null;
                }
                mVar.I = null;
                return null;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = mr2.f(this.e0, this.x, this.H);
        ag0 ag0Var = this.Q;
        ag0Var.a(f2);
        ag0Var.b(mr2.f(this.e0, this.x, this.H));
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
                int i2 = xwa.k0;
                if (i != i2) {
                    this.g0 = i2;
                    adVar.setHint(uo6.a0(null, null, 2131754344, hda.a().a));
                }
            }
            adVar.setVisibility(0);
            this.Q.c(true, (this.y0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, z ? 1.0f : 0.0f);
            this.A0 = ofFloat;
            ofFloat.addUpdateListener(new oed(this, (byte) 7));
            this.A0.addListener(new kta((byte) 16, this, z));
            this.A0.setInterpolator(k93.h);
            this.A0.setDuration(360L);
            this.A0.start();
            cn.r(new ojd(this, b));
            cn.h3(new ojd(this, b), this.d0 ? 100L : 0L);
        }
        ib ibVar = this.F0.m0;
        if (ibVar != null) {
            ibVar.setOpened(z);
        }
    }

    @Override // ujd, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.F0.m0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}
