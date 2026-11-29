// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class vk9 extends cpb {
    public final /* synthetic */ fl9 F0;
    public final /* synthetic */ hl9 G0;

    public vk9(hl9 hl9Var, fl9 fl9Var) {
        this.G0 = hl9Var;
        this.F0 = fl9Var;
    }

    @Override // opb
    public final boolean B() {
        hl9 hl9Var = this.G0;
        CharSequence q = hl9Var.v3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        hl9Var.h5(q);
        return true;
    }

    @Override // opb
    public final void C() {
        hl9 hl9Var = this.G0;
        CharSequence q = hl9Var.v3.q();
        if (q != null && q.length() > 0) {
            hl9Var.h5(q);
        }
        hl9Var.C2();
    }

    @Override // cpb, opb
    public final void E() {
        super.E();
        this.F0.f();
    }

    @Override // opb
    public final void G() {
        this.G0.e4();
    }

    @Override // opb
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.X4();
    }

    @Override // opb
    public final void J(float f, float f2) {
        hl9 hl9Var = this.G0;
        hl9Var.A3 = true;
        hl9Var.B3 = f;
        hl9Var.C3 = f2;
    }

    @Override // opb
    public final boolean i() {
        int size;
        hl9 hl9Var = this.G0;
        vk9 vk9Var = hl9Var.v3;
        ArrayList arrayList = hl9Var.t3;
        boolean z = false;
        if (!arrayList.isEmpty() && vk9Var.w() && vk9Var.p0 == 0 && vk9Var.q0 == 0 && vk9Var.r0 <= 0 && vk9Var.s0 == (size = arrayList.size() - 1)) {
            ml0 ml0Var = (ml0) arrayList.get(size);
            String l = cp9.n(ml0Var.b) ? ep9.l(cp9.h(ml0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (vk9Var.t0 == z2) {
                if (vk9Var.u0 >= (z2 ? l.length() : cp9.y(ml0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // opb
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // opb
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
