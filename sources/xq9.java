// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class xq9 extends fwb {
    public final /* synthetic */ hr9 F0;
    public final /* synthetic */ jr9 G0;

    public xq9(jr9 jr9Var, hr9 hr9Var) {
        this.G0 = jr9Var;
        this.F0 = hr9Var;
    }

    @Override // rwb
    public final boolean B() {
        jr9 jr9Var = this.G0;
        CharSequence q = jr9Var.w3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        jr9Var.m5(q);
        return true;
    }

    @Override // rwb
    public final void C() {
        jr9 jr9Var = this.G0;
        CharSequence q = jr9Var.w3.q();
        if (q != null && q.length() > 0) {
            jr9Var.m5(q);
        }
        jr9Var.H2();
    }

    @Override // fwb, rwb
    public final void E() {
        super.E();
        this.F0.n();
    }

    @Override // rwb
    public final void G() {
        this.G0.j4();
    }

    @Override // rwb
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.c5();
    }

    @Override // rwb
    public final void J(float f, float f2) {
        jr9 jr9Var = this.G0;
        jr9Var.B3 = true;
        jr9Var.C3 = f;
        jr9Var.D3 = f2;
    }

    @Override // rwb
    public final boolean i() {
        int size;
        jr9 jr9Var = this.G0;
        xq9 xq9Var = jr9Var.w3;
        ArrayList arrayList = jr9Var.u3;
        boolean z = false;
        if (!arrayList.isEmpty() && xq9Var.w() && xq9Var.p0 == 0 && xq9Var.q0 == 0 && xq9Var.r0 <= 0 && xq9Var.s0 == (size = arrayList.size() - 1)) {
            wl0 wl0Var = (wl0) arrayList.get(size);
            String l = fv9.n(wl0Var.b) ? hv9.l(fv9.h(wl0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (xq9Var.t0 == z2) {
                if (xq9Var.u0 >= (z2 ? l.length() : fv9.y(wl0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // rwb
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // rwb
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
