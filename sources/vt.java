// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class vt extends v2d {
    public final /* synthetic */ o C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override // v2d
    public final i3d getInstantViewLoader() {
        byte b = 0;
        m mVar = this.C0.v0[0];
        if (mVar.e()) {
            yv0 webView = mVar.getWebView();
            i3d i3dVar = mVar.F;
            if (webView != null) {
                if (i3dVar != null && (i3dVar.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                    mVar.F.d(mVar.getWebView());
                    return mVar.F;
                }
                if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                    return mVar.F;
                }
                i3d i3dVar2 = mVar.F;
                if (i3dVar2 != null) {
                    i3dVar2.a();
                    i3d i3dVar3 = mVar.F;
                    TLRPC.TL_webPage tL_webPage = i3dVar3.j;
                    if (tL_webPage != null) {
                        k3d.o(tL_webPage);
                        i3dVar3.j = null;
                    }
                    mVar.F = null;
                }
                i3d i3dVar4 = new i3d(mVar.M.Y);
                mVar.F = i3dVar4;
                yv0 webView2 = mVar.getWebView();
                if (!i3dVar4.b) {
                    i3dVar4.b = true;
                    i3dVar4.d = webView2.getUrl();
                    i3dVar4.e = webView2.getProgress();
                    i3dVar4.f = webView2.b;
                    i3dVar4.l = k3d.e(webView2, new h3d(i3dVar4, b));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = i3dVar4.d;
                    tL_messages_getWebPage.hash = 0;
                    i3dVar4.k = ConnectionsManager.getInstance(i3dVar4.a).sendRequest(tL_messages_getWebPage, new su9(i3dVar4, (byte) 27));
                }
                return mVar.F;
            }
            if (i3dVar != null) {
                i3dVar.a();
                i3d i3dVar5 = mVar.F;
                TLRPC.TL_webPage tL_webPage2 = i3dVar5.j;
                if (tL_webPage2 != null) {
                    k3d.o(tL_webPage2);
                    i3dVar5.j = null;
                }
                mVar.F = null;
            }
        } else {
            i3d i3dVar6 = mVar.F;
            if (i3dVar6 != null) {
                i3dVar6.a();
                i3d i3dVar7 = mVar.F;
                TLRPC.TL_webPage tL_webPage3 = i3dVar7.j;
                if (tL_webPage3 != null) {
                    k3d.o(tL_webPage3);
                    i3dVar7.j = null;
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
                int i2 = wja.m0;
                if (i != i2) {
                    this.d0 = i2;
                    jt0Var.setHint(ue6.a0(null, null, 2131754344, w0a.a().a));
                }
            }
            jt0Var.setVisibility(0);
            this.N.c(true, (this.v0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, z ? 1.0f : 0.0f);
            this.x0 = ofFloat;
            ofFloat.addUpdateListener(new a2c(this, (byte) 25));
            this.x0.addListener(new d6a((byte) 18, this, z));
            this.x0.setInterpolator(q53.h);
            this.x0.setDuration(360L);
            this.x0.start();
            gl.r(new o2d(this, b));
            gl.e3(new o2d(this, b), this.a0 ? 100L : 0L);
        }
        eb ebVar = this.C0.j0;
        if (ebVar != null) {
            ebVar.setOpened(z);
        }
    }

    @Override // v2d, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.C0.j0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}
