// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class xx9 extends k4c {
    public final /* synthetic */ iy9 F0;
    public final /* synthetic */ ky9 G0;

    public xx9(ky9 ky9Var, iy9 iy9Var) {
        this.G0 = ky9Var;
        this.F0 = iy9Var;
    }

    @Override // w4c
    public final boolean B() {
        ky9 ky9Var = this.G0;
        CharSequence q = ky9Var.z3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        ky9Var.m5(q);
        return true;
    }

    @Override // w4c
    public final void C() {
        ky9 ky9Var = this.G0;
        CharSequence q = ky9Var.z3.q();
        if (q != null && q.length() > 0) {
            ky9Var.m5(q);
        }
        ky9Var.H2();
    }

    @Override // k4c, w4c
    public final void E() {
        super.E();
        this.F0.n();
    }

    @Override // w4c
    public final void G() {
        this.G0.j4();
    }

    @Override // w4c
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.c5();
    }

    @Override // w4c
    public final void J(float f, float f2) {
        ky9 ky9Var = this.G0;
        ky9Var.E3 = true;
        ky9Var.F3 = f;
        ky9Var.G3 = f2;
    }

    @Override // w4c
    public final boolean i() {
        int size;
        ky9 ky9Var = this.G0;
        xx9 xx9Var = ky9Var.z3;
        ArrayList arrayList = ky9Var.x3;
        boolean z = false;
        if (!arrayList.isEmpty() && xx9Var.w() && xx9Var.p0 == 0 && xx9Var.q0 == 0 && xx9Var.r0 <= 0 && xx9Var.s0 == (size = arrayList.size() - 1)) {
            mm0 mm0Var = (mm0) arrayList.get(size);
            String l = g2a.n(mm0Var.b) ? i2a.l(g2a.h(mm0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (xx9Var.t0 == z2) {
                if (xx9Var.u0 >= (z2 ? l.length() : g2a.y(mm0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // w4c
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // w4c
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
