// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.b;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wx implements th0, jz0 {
    public ValueAnimator H;
    public ValueAnimator I;
    public boolean J;
    public boolean K;
    public boolean L;
    public float M;
    public boolean N;
    public final /* synthetic */ l O;
    public final ep a = new ep((int[]) null);
    public e b;
    public final vx c;
    public View d;
    public xy0 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public hb8 w;
    public float x;
    public float y;

    public wx(l lVar, e eVar) {
        this.O = lVar;
        this.b = eVar;
        eVar.getResourceProvider();
        vx vxVar = new vx(this, eVar.getContext());
        this.c = vxVar;
        new d16(vxVar, true, new af2(this, (byte) 3));
    }

    public final void A() {
        View view = this.d;
        if (view == null) {
            return;
        }
        view.setTranslationY(Math.max(1.0f - this.x, this.n ? 0.0f : this.y) * x());
        this.c.invalidate();
    }

    @Override // th0
    public final void a(boolean z) {
        if (this.h) {
            return;
        }
        this.h = true;
        this.n = z;
        if (z) {
            LaunchActivity.N1.A0.b(this);
        } else {
            m(true, new b1(this, (byte) 27));
        }
        u();
        r();
    }

    @Override // th0
    public final void b(boolean z) {
        this.N = z;
        l lVar = this.O;
        lVar.y0[0].setLastVisible(z);
        lVar.y0[1].setLastVisible(false);
    }

    @Override // jz0
    public final cz0 c() {
        cz0 cz0Var = new cz0();
        l lVar = this.O;
        cz0Var.E = lVar.l0.getTitle();
        cz0Var.J = lVar;
        k kVar = lVar.y0[0];
        Bitmap bitmap = null;
        cz0Var.q = (kVar == null || !oia.q0) ? ave.v0(null, ave.yl, false) : kVar.getActionBarColor();
        k kVar2 = lVar.y0[0];
        cz0Var.r = (kVar2 == null || !oia.q0) ? ave.v0(null, ave.yl, false) : kVar2.getBackgroundColor();
        cz0Var.n = true;
        cz0Var.I = !this.J ? 0.0f : lVar.y0[0].getProgress();
        k kVar3 = lVar.y0[0];
        cz0Var.c = kVar3;
        if (kVar3 != null && kVar3.getWebView() != null) {
            bitmap = lVar.y0[0].getWebView().getFavicon();
        }
        cz0Var.F = bitmap;
        k kVar4 = cz0Var.c;
        if (kVar4 != null) {
            cz0Var.g = kVar4.getWidth();
            cz0Var.h = cz0Var.c.getHeight();
        }
        cz0Var.i = y();
        cz0Var.D = ave.I.o();
        return cz0Var;
    }

    @Override // jz0
    public final kz0 d() {
        return this.c;
    }

    @Override // th0, android.content.DialogInterface
    public final void dismiss() {
        a(true);
    }

    @Override // th0
    public final int e(int i) {
        float min = this.n ? 0.0f : Math.min(this.x, 1.0f - this.y) * (1.0f - this.M);
        int v = v();
        gv gvVar = this.O.l0;
        if (gvVar != null) {
            v = en2.f(gvVar.e0, v, gvVar.y);
        }
        return en2.f(min, i, v);
    }

    @Override // th0
    public final boolean f() {
        int f;
        float min = this.n ? 0.0f : (1.0f - this.M) * Math.min(this.x, 1.0f - this.y);
        if (this.J && min > 0.25f) {
            if (oia.q0) {
                l lVar = this.O;
                f = en2.f(1.0f - (lVar.y0[0].getVisibility() == 0 ? 1.0f - (lVar.y0[0].getTranslationX() / lVar.y0[0].getWidth()) : 0.0f), lVar.y0[0].getActionBarColor(), lVar.y0[1].getActionBarColor());
            } else {
                f = ave.v0(null, ave.yl, false);
            }
            if (pm.B(f) >= 0.721f) {
                return true;
            }
        }
        return false;
    }

    @Override // th0
    public final boolean h() {
        return this.K && this.y <= 0.0f && this.x >= 1.0f && this.M <= 0.0f && !this.n && !this.h;
    }

    @Override // jz0
    public final boolean i() {
        return this.f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (r0 == null) goto L9;
     */
    @Override // th0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final j41 j() {
        FrameLayout frameLayout;
        l lVar = this.O;
        boolean e = lVar.y0[0].e();
        k[] kVarArr = lVar.y0;
        if (e) {
            if (kVarArr[0].getWebView() != null) {
                frameLayout = lVar.y0[0].f;
                return new j41(frameLayout, null);
            }
            return null;
        }
        k kVar = kVarArr[0];
        tcd tcdVar = kVar.c.I;
        frameLayout = kVar;
    }

    @Override // jz0
    public final boolean k(xy0 xy0Var) {
        this.e = xy0Var;
        if (xy0Var != null) {
            this.f = true;
        }
        return true;
    }

    public final ValueAnimator l(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        ofFloat.addUpdateListener(new tx(this, (byte) 0));
        return ofFloat;
    }

    public final void m(boolean z, b1 b1Var) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y, z ? 1.0f : 0.0f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new tx(this, (byte) 2));
        this.I.addListener(new ux((Object) this, z, (Object) b1Var, (byte) 0));
        this.I.setInterpolator(t43.h);
        this.I.setDuration(250L);
        this.I.start();
    }

    @Override // th0
    public final void n(Runnable runnable) {
        this.w = (hb8) runnable;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, 1.0f);
        this.H = ofFloat;
        ofFloat.addUpdateListener(new tx(this, (byte) 1));
        this.H.addListener(new g0(this, (byte) 14));
        this.H.setInterpolator(t43.h);
        this.H.setDuration(320L);
        this.H.start();
    }

    @Override // th0
    public final void p() {
        l lVar = this.O;
        if (lVar.s0) {
            pm.x1(this.c);
            return;
        }
        gv gvVar = lVar.l0;
        if (gvVar.a0) {
            gvVar.h(false);
            return;
        }
        if (gvVar.d0) {
            gvVar.k(false);
            return;
        }
        if (lVar.G()) {
            k kVar = lVar.y0[0];
            if (kVar.s) {
                if (!kVar.e() || kVar.getWebView() == null) {
                    return;
                }
                kVar.getWebView().goBack();
                return;
            }
        }
        if (lVar.h0.size() > 1) {
            lVar.D();
        } else {
            a(false);
        }
    }

    public final void q(e eVar) {
        wu1 wu1Var;
        xr1 xr1Var;
        this.r = false;
        this.b = eVar;
        eVar.getResourceProvider();
        if ((eVar instanceof wu1) && (xr1Var = (wu1Var = (wu1) eVar).e0) != null) {
            xr1Var.W();
            wu1Var.e0.Q0();
        }
        xy0 xy0Var = this.e;
        if (xy0Var == null) {
            vx vxVar = this.c;
            pm.F2(vxVar);
            if (eVar.getLayoutContainer() != null) {
                eVar.getLayoutContainer().addView(vxVar);
            }
        } else if (!xy0Var.e) {
            xy0Var.e = true;
            try {
                xy0Var.show();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        l lVar = this.O;
        k kVar = lVar.y0[0];
        if (kVar != null && kVar.J) {
            if (kVar.getWebView() != null) {
                kVar.getWebView().onResume();
            }
            kVar.J = false;
        }
        k kVar2 = lVar.y0[1];
        if (kVar2 != null && kVar2.J) {
            if (kVar2.getWebView() != null) {
                kVar2.getWebView().onResume();
            }
            kVar2.J = false;
        }
        l.g1.add(lVar);
    }

    public final void r() {
        if (this.s != h()) {
            this.s = h();
            if (!(this.b.getParentLayout() instanceof ActionBarLayout)) {
                vx vxVar = this.c;
                if (vxVar.getParent() instanceof View) {
                    ((View) vxVar.getParent()).invalidate();
                    return;
                }
                return;
            }
            ActionBarLayout actionBarLayout = (ActionBarLayout) this.b.getParentLayout();
            b bVar = actionBarLayout.s;
            if (bVar != null) {
                bVar.invalidate();
            }
            b bVar2 = actionBarLayout.x;
            if (bVar2 != null) {
                bVar2.invalidate();
            }
        }
    }

    @Override // jz0
    public final void release() {
        this.r = true;
        l lVar = this.O;
        k[] kVarArr = lVar.y0;
        k kVar = kVarArr[0];
        if (kVar != null && kVar.h) {
            nx nxVar = kVar.e;
            nxVar.setSwipeOffsetY((-nxVar.f) + nxVar.e);
            kVarArr = lVar.y0;
            kVarArr[0].h = false;
        }
        k kVar2 = kVarArr[0];
        if (kVar2 != null && !kVar2.J) {
            if (kVar2.getWebView() != null) {
                kVar2.getWebView().onPause();
            }
            kVar2.J = true;
        }
        k kVar3 = lVar.y0[1];
        if (kVar3 != null && !kVar3.J) {
            if (kVar3.getWebView() != null) {
                kVar3.getWebView().onPause();
            }
            kVar3.J = true;
        }
        xy0 xy0Var = this.e;
        if (xy0Var != null) {
            xy0Var.b();
        }
        this.b.removeSheet(this);
        if (this.e == null) {
            pm.F2(this.c);
        }
        hb8 hb8Var = this.w;
        if (hb8Var != null) {
            hb8Var.run();
            this.w = null;
        }
        l.g1.remove(lVar);
    }

    @Override // th0
    public final boolean s() {
        vx vxVar;
        if (!this.h && !this.r && this.x > 0.5f && (vxVar = this.c) != null && vxVar.isAttachedToWindow()) {
            if (pm.Y1(Utilities.l(vxVar.e0.c), vxVar.l0.y() - pm.M(20.0f), 0) < vxVar.getHeight() && this.M < 1.0f) {
                return true;
            }
        }
        return false;
    }

    @Override // th0
    public final boolean t(Dialog dialog) {
        return false;
    }

    public final void u() {
        xy0 xy0Var = this.e;
        vx vxVar = this.c;
        pm.r3(xy0Var != null ? xy0Var.b : vxVar, f());
        xy0 xy0Var2 = this.e;
        if (xy0Var2 == null) {
            LaunchActivity.N1.H(true, true, true);
            pm.o3(vxVar, pm.B(e(ave.v0(null, ave.U6, false))) >= 0.721f);
            return;
        }
        int e = xy0Var2.a.e(ave.v0(null, ave.U6, false));
        xy0Var2.d.setColor(e);
        xy0Var2.c.invalidate();
        pm.t3(xy0Var2, e, true, null);
        pm.n3(xy0Var2, pm.B(e) >= 0.721f);
        LaunchActivity.N1.H(true, true, true);
    }

    public final int v() {
        if (!oia.q0) {
            return ave.v0(null, ave.Bl, false);
        }
        l lVar = this.O;
        return en2.f(1.0f - (lVar.y0[0].getVisibility() != 0 ? 0.0f : 1.0f - (lVar.y0[0].getTranslationX() / lVar.y0[0].getWidth())), lVar.y0[0].getBackgroundColor(), lVar.y0[1].getBackgroundColor());
    }

    @Override // th0
    public final boolean w() {
        return this.c.isAttachedToWindow();
    }

    public final int x() {
        int M = pm.M(16.0f);
        View view = this.d;
        return dd8.e(20.0f, y(), M + (view == null ? pm.q.y : view.getHeight()));
    }

    public final int y() {
        l lVar = this.O;
        int i = 0;
        k kVar = lVar.y0[0];
        float translationX = (kVar == null || kVar.getVisibility() != 0) ? 0.0f : 1.0f - (lVar.y0[0].getTranslationX() / lVar.y0[0].getWidth());
        float f = 1.0f - translationX;
        k kVar2 = lVar.y0[0];
        if (kVar2 != null && kVar2.getVisibility() == 0) {
            i = (int) (lVar.y0[0].getAlpha() * lVar.y0[0].getListTop() * translationX);
        }
        k kVar3 = lVar.y0[1];
        if (kVar3 == null || kVar3.getVisibility() != 0) {
            return i;
        }
        return i + ((int) (lVar.y0[1].getAlpha() * lVar.y0[1].getListTop() * f));
    }

    public final void z() {
        l lVar = this.O;
        lVar.y0[0].setLastVisible(this.N);
        lVar.y0[1].setLastVisible(false);
    }

    @Override // th0
    public final View d() {
        return this.c;
    }

    @Override // th0
    public final void g(int i) {
    }
}
