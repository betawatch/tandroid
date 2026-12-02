// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class wm9 extends grb {
    public final /* synthetic */ gn9 F0;
    public final /* synthetic */ in9 G0;

    public wm9(in9 in9Var, gn9 gn9Var) {
        this.G0 = in9Var;
        this.F0 = gn9Var;
    }

    @Override // srb
    public final boolean B() {
        in9 in9Var = this.G0;
        CharSequence q = in9Var.v3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        in9Var.l5(q);
        return true;
    }

    @Override // srb
    public final void C() {
        in9 in9Var = this.G0;
        CharSequence q = in9Var.v3.q();
        if (q != null && q.length() > 0) {
            in9Var.l5(q);
        }
        in9Var.G2();
    }

    @Override // grb, srb
    public final void E() {
        super.E();
        this.F0.d();
    }

    @Override // srb
    public final void G() {
        this.G0.i4();
    }

    @Override // srb
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.b5();
    }

    @Override // srb
    public final void J(float f, float f2) {
        in9 in9Var = this.G0;
        in9Var.A3 = true;
        in9Var.B3 = f;
        in9Var.C3 = f2;
    }

    @Override // srb
    public final boolean i() {
        int size;
        in9 in9Var = this.G0;
        wm9 wm9Var = in9Var.v3;
        ArrayList arrayList = in9Var.t3;
        boolean z = false;
        if (!arrayList.isEmpty() && wm9Var.w() && wm9Var.p0 == 0 && wm9Var.q0 == 0 && wm9Var.r0 <= 0 && wm9Var.s0 == (size = arrayList.size() - 1)) {
            xk0 xk0Var = (xk0) arrayList.get(size);
            String l = er9.n(xk0Var.b) ? gr9.l(er9.h(xk0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (wm9Var.t0 == z2) {
                if (wm9Var.u0 >= (z2 ? l.length() : er9.y(xk0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // srb
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // srb
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
