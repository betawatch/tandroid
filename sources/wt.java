// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class wt extends a0d {
    public final /* synthetic */ o C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wt(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override // a0d
    public final m0d getInstantViewLoader() {
        byte b = 0;
        m mVar = this.C0.v0[0];
        if (mVar.e()) {
            nv0 webView = mVar.getWebView();
            m0d m0dVar = mVar.F;
            if (webView != null) {
                if (m0dVar != null && (m0dVar.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                    mVar.F.d(mVar.getWebView());
                    return mVar.F;
                }
                if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                    return mVar.F;
                }
                m0d m0dVar2 = mVar.F;
                if (m0dVar2 != null) {
                    m0dVar2.a();
                    m0d m0dVar3 = mVar.F;
                    TLRPC.TL_webPage tL_webPage = m0dVar3.j;
                    if (tL_webPage != null) {
                        o0d.o(tL_webPage);
                        m0dVar3.j = null;
                    }
                    mVar.F = null;
                }
                m0d m0dVar4 = new m0d(mVar.M.Y);
                mVar.F = m0dVar4;
                nv0 webView2 = mVar.getWebView();
                if (!m0dVar4.b) {
                    m0dVar4.b = true;
                    m0dVar4.d = webView2.getUrl();
                    m0dVar4.e = webView2.getProgress();
                    m0dVar4.f = webView2.b;
                    m0dVar4.l = o0d.e(webView2, new l0d(m0dVar4, b));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = m0dVar4.d;
                    tL_messages_getWebPage.hash = 0;
                    m0dVar4.k = ConnectionsManager.getInstance(m0dVar4.a).sendRequest(tL_messages_getWebPage, new is9(m0dVar4, (byte) 27));
                }
                return mVar.F;
            }
            if (m0dVar != null) {
                m0dVar.a();
                m0d m0dVar5 = mVar.F;
                TLRPC.TL_webPage tL_webPage2 = m0dVar5.j;
                if (tL_webPage2 != null) {
                    o0d.o(tL_webPage2);
                    m0dVar5.j = null;
                }
                mVar.F = null;
            }
        } else {
            m0d m0dVar6 = mVar.F;
            if (m0dVar6 != null) {
                m0dVar6.a();
                m0d m0dVar7 = mVar.F;
                TLRPC.TL_webPage tL_webPage3 = m0dVar7.j;
                if (tL_webPage3 != null) {
                    o0d.o(tL_webPage3);
                    m0dVar7.j = null;
                }
                mVar.F = null;
                return null;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = en2.f(this.b0, this.x, this.E);
        gd0 gd0Var = this.N;
        gd0Var.a(f2);
        gd0Var.b(en2.f(this.b0, this.x, this.E));
        this.M.invalidate();
        o oVar = this.C0;
        eb ebVar = oVar.j0;
        if (ebVar != null) {
            ebVar.setOpenProgress(f);
        }
        sw swVar = oVar.L;
        if (swVar != null) {
            swVar.t();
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
            xs0 xs0Var = this.c0;
            if (z) {
                int i = this.d0;
                int i2 = kha.m0;
                if (i != i2) {
                    this.d0 = i2;
                    xs0Var.setHint(sc6.a0(null, null, 2131754344, ly9.a().a));
                }
            }
            xs0Var.setVisibility(0);
            this.N.c(true, (this.v0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, z ? 1.0f : 0.0f);
            this.x0 = ofFloat;
            ofFloat.addUpdateListener(new h2c(this, (byte) 21));
            this.x0.addListener(new t3a((byte) 18, this, z));
            this.x0.setInterpolator(t43.h);
            this.x0.setDuration(360L);
            this.x0.start();
            gl.r(new uzc(this, b));
            gl.e3(new uzc(this, b), this.a0 ? 100L : 0L);
        }
        eb ebVar = this.C0.j0;
        if (ebVar != null) {
            ebVar.setOpened(z);
        }
    }

    @Override // a0d, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.C0.j0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}
