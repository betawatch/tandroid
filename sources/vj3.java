// default package

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vj3 implements vy1, ib9 {
    public final /* synthetic */ jl3 a;

    public /* synthetic */ vj3(jl3 jl3Var) {
        this.a = jl3Var;
    }

    @Override // vy1
    public final void K(CharSequence charSequence, boolean z, int i, int i2, long j) {
        jl3 jl3Var = this.a;
        ArrayList arrayList = jl3Var.N2;
        if (jl3Var.H2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(vi7.a(((Long) jl3Var.N2.get(i3)).longValue(), 0L));
        }
        jl3Var.H2.t(jl3Var, arrayList2, charSequence, false, z, i, i2, null);
    }

    @Override // vy1
    public final khd L() {
        return null;
    }

    @Override // vy1
    public final boolean M0() {
        return false;
    }

    @Override // vy1
    public final nu1 X() {
        return null;
    }

    @Override // ib9
    public final boolean e(float f, float f2, int i, View view) {
        boolean z = view instanceof f09;
        jl3 jl3Var = this.a;
        if (z) {
            f09 f09Var = (f09) view;
            if (f09Var.r0) {
                jl3Var.r5(f09Var.getDialogId(), view);
                return true;
            }
        }
        sk3 sk3Var = jl3Var.G0;
        u98 u98Var = sk3Var.e0;
        return jl3Var.L4(view, i, f, sk3Var.h0);
    }

    @Override // vy1
    public final boolean e0() {
        return true;
    }

    @Override // ib9
    public final void g() {
        Point point = pm.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override // ib9
    public final void h(float f) {
        Point point = pm.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }

    @Override // vy1
    public final boolean n() {
        return false;
    }

    @Override // vy1
    public final int q0() {
        return 0;
    }

    @Override // vy1
    public final int r() {
        return 0;
    }

    @Override // vy1
    public final e0d r0() {
        return null;
    }

    @Override // vy1
    public final boolean s0(long j) {
        return false;
    }

    @Override // vy1
    public final bnc t() {
        return null;
    }

    @Override // vy1
    public final boolean v0() {
        return false;
    }

    @Override // vy1
    public final void w0(CharSequence charSequence, boolean z, boolean z2) {
        jl3 jl3Var = this.a;
        pm.i3(new xi3(jl3Var, (byte) 18), 100L);
        jia jiaVar = jl3Var.L2;
        if (jiaVar != null) {
            if (z) {
                if (jiaVar.h) {
                    jiaVar.e(charSequence, true);
                }
            } else {
                jf3 jf3Var = jl3Var.M2;
                if (jf3Var != null) {
                    pm.r(jf3Var);
                }
                jf3 jf3Var2 = new jf3(this, charSequence, (byte) 5);
                jl3Var.M2 = jf3Var2;
                pm.i3(jf3Var2, 1000L);
            }
        }
    }

    @Override // vy1
    public final boolean y0() {
        return false;
    }

    @Override // vy1
    public final void B0() {
    }

    @Override // vy1
    public final void D() {
    }

    @Override // vy1
    public final void E0() {
    }

    @Override // vy1
    public final void I() {
    }

    @Override // vy1
    public final void O() {
    }

    @Override // vy1
    public final void P0() {
    }

    @Override // vy1
    public final void Q0() {
    }

    @Override // vy1
    public final void V0() {
    }

    @Override // vy1
    public final void W() {
    }

    @Override // vy1
    public final void Y0() {
    }

    @Override // vy1
    public final void b0() {
    }

    @Override // vy1
    public final void e1() {
    }

    @Override // vy1
    public final void f0() {
    }

    @Override // vy1
    public final void f1() {
    }

    @Override // vy1
    public final void g1() {
    }

    @Override // vy1
    public final void h0() {
    }

    @Override // vy1
    public final void i() {
    }

    @Override // vy1
    public final void j() {
    }

    @Override // vy1
    public final void l0() {
    }

    @Override // vy1
    public final void u() {
    }

    @Override // vy1
    public final void x0() {
    }

    @Override // vy1
    public final void z0() {
    }

    @Override // vy1
    public final void L0(CharSequence charSequence) {
    }

    @Override // vy1
    public final void P(boolean z) {
    }

    @Override // vy1
    public final void X0(int i) {
    }

    @Override // vy1
    public final void a1(boolean z) {
    }

    @Override // vy1
    public final void m0(int i) {
    }

    @Override // vy1
    public final void v(float f) {
    }

    @Override // vy1
    public final void z(boolean z) {
    }

    @Override // vy1
    public final void N(float f, int i) {
    }

    @Override // vy1
    public final void H0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // vy1
    public final void c1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
