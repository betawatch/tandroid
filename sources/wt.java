// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class wt extends r1d {
    public final /* synthetic */ o C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wt(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override // r1d
    public final e2d getInstantViewLoader() {
        byte b = 0;
        m mVar = this.C0.v0[0];
        if (mVar.e()) {
            nv0 webView = mVar.getWebView();
            e2d e2dVar = mVar.F;
            if (webView != null) {
                if (e2dVar != null && (e2dVar.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                    mVar.F.d(mVar.getWebView());
                    return mVar.F;
                }
                if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                    return mVar.F;
                }
                e2d e2dVar2 = mVar.F;
                if (e2dVar2 != null) {
                    e2dVar2.a();
                    e2d e2dVar3 = mVar.F;
                    TLRPC.TL_webPage tL_webPage = e2dVar3.j;
                    if (tL_webPage != null) {
                        g2d.o(tL_webPage);
                        e2dVar3.j = null;
                    }
                    mVar.F = null;
                }
                e2d e2dVar4 = new e2d(mVar.M.Y);
                mVar.F = e2dVar4;
                nv0 webView2 = mVar.getWebView();
                if (!e2dVar4.b) {
                    e2dVar4.b = true;
                    e2dVar4.d = webView2.getUrl();
                    e2dVar4.e = webView2.getProgress();
                    e2dVar4.f = webView2.b;
                    e2dVar4.l = g2d.e(webView2, new d2d(e2dVar4, b));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = e2dVar4.d;
                    tL_messages_getWebPage.hash = 0;
                    e2dVar4.k = ConnectionsManager.getInstance(e2dVar4.a).sendRequest(tL_messages_getWebPage, new pt9(e2dVar4, (byte) 27));
                }
                return mVar.F;
            }
            if (e2dVar != null) {
                e2dVar.a();
                e2d e2dVar5 = mVar.F;
                TLRPC.TL_webPage tL_webPage2 = e2dVar5.j;
                if (tL_webPage2 != null) {
                    g2d.o(tL_webPage2);
                    e2dVar5.j = null;
                }
                mVar.F = null;
            }
        } else {
            e2d e2dVar6 = mVar.F;
            if (e2dVar6 != null) {
                e2dVar6.a();
                e2d e2dVar7 = mVar.F;
                TLRPC.TL_webPage tL_webPage3 = e2dVar7.j;
                if (tL_webPage3 != null) {
                    g2d.o(tL_webPage3);
                    e2dVar7.j = null;
                }
                mVar.F = null;
                return null;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = fn2.f(this.b0, this.x, this.E);
        gd0 gd0Var = this.N;
        gd0Var.a(f2);
        gd0Var.b(fn2.f(this.b0, this.x, this.E));
        this.M.invalidate();
        o oVar = this.C0;
        fb fbVar = oVar.j0;
        if (fbVar != null) {
            fbVar.setOpenProgress(f);
        }
        sw swVar = oVar.L;
        if (swVar != null) {
            swVar.u();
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
                int i2 = qia.m0;
                if (i != i2) {
                    this.d0 = i2;
                    xs0Var.setHint(xd6.a0(null, null, 2131754344, sz9.a().a));
                }
            }
            xs0Var.setVisibility(0);
            this.N.c(true, (this.v0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, z ? 1.0f : 0.0f);
            this.x0 = ofFloat;
            ofFloat.addUpdateListener(new o3c(this, (byte) 21));
            this.x0.addListener(new a5a((byte) 18, this, z));
            this.x0.setInterpolator(v43.h);
            this.x0.setDuration(360L);
            this.x0.start();
            hl.r(new k1d(this, b));
            hl.e3(new k1d(this, b), this.a0 ? 100L : 0L);
        }
        fb fbVar = this.C0.j0;
        if (fbVar != null) {
            fbVar.setOpened(z);
        }
    }

    @Override // r1d, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.C0.j0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}
