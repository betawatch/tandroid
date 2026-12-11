// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x9a extends wz0 implements nu7 {
    public final int O1;
    public final f5b P1;
    public final HashSet Q1;
    public final y94 R1;
    public final FrameLayout S1;
    public final l61 T1;
    public uz5 U1;
    public final s45 V1;
    public final s45 W1;
    public rhc X1;
    public xv5 Y1;
    public boolean Z1;
    public int a2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x9a(e eVar, long j, int i, r71 r71Var) {
        super(r3, eVar, new vz0(r4));
        Activity parentActivity = eVar.getParentActivity();
        vz0 vz0Var = new vz0();
        vz0Var.f = 2;
        vz0Var.b = 3;
        vz0Var.g = eVar.getResourceProvider();
        this.Q1 = new HashSet();
        this.Y1 = xv5.e;
        Context context = getContext();
        s45 s45Var = new s45();
        this.V1 = s45Var;
        s45Var.a(jwb.w0(jwb.d6, this.H0));
        tm0 tm0Var = new tm0(s45Var, s45Var, s45Var);
        s45 s45Var2 = new s45();
        this.W1 = s45Var2;
        int i2 = jwb.a7;
        s45Var2.a(jwb.w0(i2, this.H0));
        tm0 tm0Var2 = new tm0(s45Var2, s45Var2, s45Var2);
        this.B1 = false;
        this.A1 = am.M(12.0f);
        o0(jwb.w0(i2, this.H0));
        O0();
        this.O1 = i;
        this.P1 = new f5b(this.a, j, true);
        this.k1.setActionBarMenuOnItemClick(new w9a(this, this.k1.x().a(1, R.drawable.ic_ab_other), j));
        l61 l61Var = new l61(this.H0, getContext(), true);
        this.T1 = l61Var;
        l61Var.i(jh6.M0(2131750203, null), false, true);
        l61Var.setEnabled(false);
        l61Var.setStateListAnimator(null);
        l61Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        int i3 = this.s0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        frameLayout2.addView(l61Var, b1f.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new gx8(this, r71Var, (byte) 10));
        rm0 c = tm0Var.c(frameLayout2, null, false);
        c.q(o2e.j(this.H0));
        c.s(am.M(28.0f));
        c.r(am.M(5.0f));
        frameLayout2.setBackground(c);
        n7f.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, b1f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        an0 an0Var = new an0(tm0Var2.c(frameLayout, null, false));
        an0Var.b(am.M(40.0f), true);
        an0Var.H = ru7.w3;
        frameLayout.setBackground(an0Var);
        this.b.addView(frameLayout, b1f.e(-1, -2, 80));
        getContext();
        y94 y94Var = new y94(3, false);
        this.R1 = y94Var;
        y94Var.O = new js1(this, (byte) 15);
        this.j1.setPadding(am.M(9.0f) + this.s0, 0, am.M(9.0f) + this.s0, 0);
        this.j1.setClipToPadding(false);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(y94Var);
        this.j1.setOnItemClickListener(new cb9(this, (byte) 6));
        this.j1.j(new ao7(this, (byte) 20));
        he3 he3Var = new he3();
        he3Var.m = false;
        he3Var.C = false;
        he3Var.o(r63.h);
        he3Var.n(350L);
        this.j1.setItemAnimator(he3Var);
        this.X1.O(true);
        ru7.f(this.a).b(this, ru7.J3);
        T0();
    }

    @Override // wz0
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(ye9Var, getContext(), this.a, 0, false, new cq8(this, (byte) 20), this.H0);
        this.X1 = rhcVar;
        rhcVar.r = false;
        return rhcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return jh6.M0(2131750202, null);
    }

    public final void T0() {
        this.j1.setPadding(am.M(9.0f) + this.Y1.a + this.s0, 0, am.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        xv5 xv5Var = this.Y1;
        int i = xv5Var.a;
        int i2 = this.s0;
        int i3 = xv5Var.c + i2;
        int i4 = xv5Var.d;
        this.S1.setPadding(i + i2, 0, i3, i4);
    }

    public final boolean U0() {
        ye9 ye9Var = this.j1;
        if (ye9Var != null && ye9Var.H) {
            for (int i = 0; i < ye9Var.getChildCount(); i++) {
                if (ye9Var.getChildAt(i) instanceof ao4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // vy0
    public final kbd V(kbd kbdVar) {
        this.Y1 = am.I0(kbdVar, false);
        T0();
        return kbd.b;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rhc rhcVar;
        if (i != ru7.J3 || (rhcVar = this.X1) == null) {
            return;
        }
        rhcVar.O(true);
        if (U0()) {
            this.P1.a();
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        ru7.f(this.a).n(this, ru7.J3);
        super.dismiss();
    }

    @Override // vy0
    public final void l0() {
        super.l0();
        try {
            s45 s45Var = this.V1;
            if (s45Var != null) {
                s45Var.a(jwb.w0(jwb.d6, this.H0));
            }
            s45 s45Var2 = this.W1;
            if (s45Var2 != null) {
                s45Var2.a(jwb.w0(jwb.a7, this.H0));
            }
            int w0 = jwb.w0(jwb.a7, this.H0);
            if (this.Z1 && w0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = w0;
            o0(w0);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
