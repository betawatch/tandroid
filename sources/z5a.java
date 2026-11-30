// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class z5a extends oy0 implements hq7 {
    public final int S1;
    public final v0b T1;
    public final HashSet U1;
    public final b84 V1;
    public final FrameLayout W1;
    public final d51 X1;
    public jw5 Y1;
    public final g15 Z1;
    public final g15 a2;
    public jdc b2;
    public os5 c2;
    public boolean d2;
    public int e2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z5a(e eVar, long j, int i, j61 j61Var) {
        super(r3, eVar, new ny0(r4));
        Activity parentActivity = eVar.getParentActivity();
        ny0 ny0Var = new ny0();
        ny0Var.f = 2;
        ny0Var.b = 3;
        ny0Var.g = eVar.getResourceProvider();
        this.U1 = new HashSet();
        this.c2 = os5.e;
        Context context = getContext();
        g15 g15Var = new g15();
        this.Z1 = g15Var;
        g15Var.a(xrb.v0(xrb.d6, this.J0));
        ll0 ll0Var = new ll0(g15Var, g15Var, g15Var);
        g15 g15Var2 = new g15();
        this.a2 = g15Var2;
        int i2 = xrb.a7;
        g15Var2.a(xrb.v0(i2, this.J0));
        ll0 ll0Var2 = new ll0(g15Var2, g15Var2, g15Var2);
        this.F1 = false;
        this.E1 = hl.M(12.0f);
        t0(xrb.v0(i2, this.J0));
        U0();
        this.S1 = i;
        this.T1 = new v0b(this.a, j, true);
        this.o1.setActionBarMenuOnItemClick(new y5a(this, this.o1.t().a(1, R.drawable.ic_ab_other), j));
        d51 d51Var = new d51(this.J0, getContext(), true);
        this.X1 = d51Var;
        d51Var.i(xd6.M0(2131750201, null), false, true);
        d51Var.setEnabled(false);
        d51Var.setStateListAnimator(null);
        d51Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.W1 = frameLayout;
        int i3 = this.u0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        frameLayout2.addView(d51Var, rwe.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new b19(this, j61Var, (byte) 8));
        jl0 c = ll0Var.c(frameLayout2, null, false);
        c.q(cyd.j(this.J0));
        c.s(hl.M(28.0f));
        c.r(hl.M(5.0f));
        frameLayout2.setBackground(c);
        c3f.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, rwe.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rl0 rl0Var = new rl0(ll0Var2.c(frameLayout, null, false));
        rl0Var.b(hl.M(40.0f), true);
        rl0Var.H = lq7.w3;
        frameLayout.setBackground(rl0Var);
        this.b.addView(frameLayout, rwe.e(-1, -2, 80));
        getContext();
        b84 b84Var = new b84(3, false);
        this.V1 = b84Var;
        b84Var.O = new cr1(this, (byte) 15);
        this.n1.setPadding(hl.M(9.0f) + this.u0, 0, hl.M(9.0f) + this.u0, 0);
        this.n1.setClipToPadding(false);
        this.n1.setSelectorType(9);
        this.n1.setSelectorDrawableColor(0);
        this.n1.setLayoutManager(b84Var);
        this.n1.setOnItemClickListener(new h79(this, (byte) 5));
        this.n1.j(new jc8(this, (byte) 17));
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43.h);
        lc3Var.n(350L);
        this.n1.setItemAnimator(lc3Var);
        this.b2.O(true);
        lq7.f(this.a).b(this, lq7.H3);
        Z0();
    }

    @Override // oy0
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(ra9Var, getContext(), this.a, 0, false, new wl8(this, (byte) 19), this.J0);
        this.b2 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        return xd6.M0(2131750200, null);
    }

    @Override // nx0
    public final a7d Z(a7d a7dVar) {
        this.c2 = hl.I0(a7dVar, false);
        Z0();
        return a7d.b;
    }

    public final void Z0() {
        this.n1.setPadding(hl.M(9.0f) + this.c2.a + this.u0, 0, hl.M(9.0f) + this.c2.c + this.u0, this.c2.d);
        os5 os5Var = this.c2;
        int i = os5Var.a;
        int i2 = this.u0;
        int i3 = os5Var.c + i2;
        int i4 = os5Var.d;
        this.W1.setPadding(i + i2, 0, i3, i4);
    }

    public final boolean a1() {
        ra9 ra9Var = this.n1;
        if (ra9Var != null && ra9Var.H) {
            for (int i = 0; i < ra9Var.getChildCount(); i++) {
                if (ra9Var.getChildAt(i) instanceof ul4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jdc jdcVar;
        if (i != lq7.H3 || (jdcVar = this.b2) == null) {
            return;
        }
        jdcVar.O(true);
        if (a1()) {
            this.T1.a();
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        lq7.f(this.a).n(this, lq7.H3);
        super.dismiss();
    }

    @Override // nx0
    public final void q0() {
        super.q0();
        try {
            g15 g15Var = this.Z1;
            if (g15Var != null) {
                g15Var.a(xrb.v0(xrb.d6, this.J0));
            }
            g15 g15Var2 = this.a2;
            if (g15Var2 != null) {
                g15Var2.a(xrb.v0(xrb.a7, this.J0));
            }
            int v0 = xrb.v0(xrb.a7, this.J0);
            if (this.d2 && v0 == this.e2) {
                return;
            }
            this.d2 = true;
            this.e2 = v0;
            t0(v0);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
