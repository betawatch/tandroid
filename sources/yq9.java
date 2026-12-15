// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class yq9 extends hwb {
    public final /* synthetic */ ir9 F0;
    public final /* synthetic */ kr9 G0;

    public yq9(kr9 kr9Var, ir9 ir9Var) {
        this.G0 = kr9Var;
        this.F0 = ir9Var;
    }

    @Override // twb
    public final boolean B() {
        kr9 kr9Var = this.G0;
        CharSequence q = kr9Var.w3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        kr9Var.m5(q);
        return true;
    }

    @Override // twb
    public final void C() {
        kr9 kr9Var = this.G0;
        CharSequence q = kr9Var.w3.q();
        if (q != null && q.length() > 0) {
            kr9Var.m5(q);
        }
        kr9Var.H2();
    }

    @Override // hwb, twb
    public final void E() {
        super.E();
        this.F0.n();
    }

    @Override // twb
    public final void G() {
        this.G0.j4();
    }

    @Override // twb
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.c5();
    }

    @Override // twb
    public final void J(float f, float f2) {
        kr9 kr9Var = this.G0;
        kr9Var.B3 = true;
        kr9Var.C3 = f;
        kr9Var.D3 = f2;
    }

    @Override // twb
    public final boolean i() {
        int size;
        kr9 kr9Var = this.G0;
        yq9 yq9Var = kr9Var.w3;
        ArrayList arrayList = kr9Var.u3;
        boolean z = false;
        if (!arrayList.isEmpty() && yq9Var.w() && yq9Var.p0 == 0 && yq9Var.q0 == 0 && yq9Var.r0 <= 0 && yq9Var.s0 == (size = arrayList.size() - 1)) {
            wl0 wl0Var = (wl0) arrayList.get(size);
            String l = gv9.n(wl0Var.b) ? iv9.l(gv9.h(wl0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (yq9Var.t0 == z2) {
                if (yq9Var.u0 >= (z2 ? l.length() : gv9.y(wl0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // twb
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // twb
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
