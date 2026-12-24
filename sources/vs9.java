// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class vs9 extends qyb {
    public final /* synthetic */ ft9 F0;
    public final /* synthetic */ ht9 G0;

    public vs9(ht9 ht9Var, ft9 ft9Var) {
        this.G0 = ht9Var;
        this.F0 = ft9Var;
    }

    @Override // czb
    public final boolean B() {
        ht9 ht9Var = this.G0;
        CharSequence q = ht9Var.v3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        ht9Var.n5(q);
        return true;
    }

    @Override // czb
    public final void C() {
        ht9 ht9Var = this.G0;
        CharSequence q = ht9Var.v3.q();
        if (q != null && q.length() > 0) {
            ht9Var.n5(q);
        }
        ht9Var.I2();
    }

    @Override // qyb, czb
    public final void E() {
        super.E();
        this.F0.r();
    }

    @Override // czb
    public final void G() {
        this.G0.k4();
    }

    @Override // czb
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.d5();
    }

    @Override // czb
    public final void J(float f, float f2) {
        ht9 ht9Var = this.G0;
        ht9Var.A3 = true;
        ht9Var.B3 = f;
        ht9Var.C3 = f2;
    }

    @Override // czb
    public final boolean i() {
        int size;
        ht9 ht9Var = this.G0;
        vs9 vs9Var = ht9Var.v3;
        ArrayList arrayList = ht9Var.t3;
        boolean z = false;
        if (!arrayList.isEmpty() && vs9Var.w() && vs9Var.p0 == 0 && vs9Var.q0 == 0 && vs9Var.r0 <= 0 && vs9Var.s0 == (size = arrayList.size() - 1)) {
            vl0 vl0Var = (vl0) arrayList.get(size);
            String l = dx9.n(vl0Var.b) ? fx9.l(dx9.h(vl0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (vs9Var.t0 == z2) {
                if (vs9Var.u0 >= (z2 ? l.length() : dx9.y(vl0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // czb
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // czb
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
