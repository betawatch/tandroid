// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class vm9 extends erb {
    public final /* synthetic */ fn9 F0;
    public final /* synthetic */ hn9 G0;

    public vm9(hn9 hn9Var, fn9 fn9Var) {
        this.G0 = hn9Var;
        this.F0 = fn9Var;
    }

    @Override // qrb
    public final boolean B() {
        hn9 hn9Var = this.G0;
        CharSequence q = hn9Var.v3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        hn9Var.l5(q);
        return true;
    }

    @Override // qrb
    public final void C() {
        hn9 hn9Var = this.G0;
        CharSequence q = hn9Var.v3.q();
        if (q != null && q.length() > 0) {
            hn9Var.l5(q);
        }
        hn9Var.G2();
    }

    @Override // erb, qrb
    public final void E() {
        super.E();
        this.F0.d();
    }

    @Override // qrb
    public final void G() {
        this.G0.i4();
    }

    @Override // qrb
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.b5();
    }

    @Override // qrb
    public final void J(float f, float f2) {
        hn9 hn9Var = this.G0;
        hn9Var.A3 = true;
        hn9Var.B3 = f;
        hn9Var.C3 = f2;
    }

    @Override // qrb
    public final boolean i() {
        int size;
        hn9 hn9Var = this.G0;
        vm9 vm9Var = hn9Var.v3;
        ArrayList arrayList = hn9Var.t3;
        boolean z = false;
        if (!arrayList.isEmpty() && vm9Var.w() && vm9Var.p0 == 0 && vm9Var.q0 == 0 && vm9Var.r0 <= 0 && vm9Var.s0 == (size = arrayList.size() - 1)) {
            xk0 xk0Var = (xk0) arrayList.get(size);
            String l = dr9.n(xk0Var.b) ? fr9.l(dr9.h(xk0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (vm9Var.t0 == z2) {
                if (vm9Var.u0 >= (z2 ? l.length() : dr9.y(xk0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // qrb
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // qrb
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
