// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class vt extends u2d {
    public final /* synthetic */ o C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override // u2d
    public final h3d getInstantViewLoader() {
        byte b = 0;
        m mVar = this.C0.v0[0];
        if (mVar.e()) {
            yv0 webView = mVar.getWebView();
            h3d h3dVar = mVar.F;
            if (webView != null) {
                if (h3dVar != null && (h3dVar.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                    mVar.F.d(mVar.getWebView());
                    return mVar.F;
                }
                if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                    return mVar.F;
                }
                h3d h3dVar2 = mVar.F;
                if (h3dVar2 != null) {
                    h3dVar2.a();
                    h3d h3dVar3 = mVar.F;
                    TLRPC.TL_webPage tL_webPage = h3dVar3.j;
                    if (tL_webPage != null) {
                        j3d.o(tL_webPage);
                        h3dVar3.j = null;
                    }
                    mVar.F = null;
                }
                h3d h3dVar4 = new h3d(mVar.M.Y);
                mVar.F = h3dVar4;
                yv0 webView2 = mVar.getWebView();
                if (!h3dVar4.b) {
                    h3dVar4.b = true;
                    h3dVar4.d = webView2.getUrl();
                    h3dVar4.e = webView2.getProgress();
                    h3dVar4.f = webView2.b;
                    h3dVar4.l = j3d.e(webView2, new g3d(h3dVar4, b));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = h3dVar4.d;
                    tL_messages_getWebPage.hash = 0;
                    h3dVar4.k = ConnectionsManager.getInstance(h3dVar4.a).sendRequest(tL_messages_getWebPage, new ru9(h3dVar4, (byte) 27));
                }
                return mVar.F;
            }
            if (h3dVar != null) {
                h3dVar.a();
                h3d h3dVar5 = mVar.F;
                TLRPC.TL_webPage tL_webPage2 = h3dVar5.j;
                if (tL_webPage2 != null) {
                    j3d.o(tL_webPage2);
                    h3dVar5.j = null;
                }
                mVar.F = null;
            }
        } else {
            h3d h3dVar6 = mVar.F;
            if (h3dVar6 != null) {
                h3dVar6.a();
                h3d h3dVar7 = mVar.F;
                TLRPC.TL_webPage tL_webPage3 = h3dVar7.j;
                if (tL_webPage3 != null) {
                    j3d.o(tL_webPage3);
                    h3dVar7.j = null;
                }
                mVar.F = null;
                return null;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = yn2.f(this.b0, this.x, this.E);
        qd0 qd0Var = this.N;
        qd0Var.a(f2);
        qd0Var.b(yn2.f(this.b0, this.x, this.E));
        this.M.invalidate();
        o oVar = this.C0;
        eb ebVar = oVar.j0;
        if (ebVar != null) {
            ebVar.setOpenProgress(f);
        }
        rw rwVar = oVar.L;
        if (rwVar != null) {
            rwVar.u();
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
            jt0 jt0Var = this.c0;
            if (z) {
                int i = this.d0;
                int i2 = vja.m0;
                if (i != i2) {
                    this.d0 = i2;
                    jt0Var.setHint(ve6.a0(null, null, 2131754344, u0a.a().a));
                }
            }
            jt0Var.setVisibility(0);
            this.N.c(true, (this.v0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, z ? 1.0f : 0.0f);
            this.x0 = ofFloat;
            ofFloat.addUpdateListener(new y1c(this, (byte) 25));
            this.x0.addListener(new c6a((byte) 18, this, z));
            this.x0.setInterpolator(q53.h);
            this.x0.setDuration(360L);
            this.x0.start();
            gl.r(new n2d(this, b));
            gl.e3(new n2d(this, b), this.a0 ? 100L : 0L);
        }
        eb ebVar = this.C0.j0;
        if (ebVar != null) {
            ebVar.setOpened(z);
        }
    }

    @Override // u2d, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.C0.j0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}
