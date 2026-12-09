// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class xp9 extends pub {
    public final /* synthetic */ hq9 F0;
    public final /* synthetic */ jq9 G0;

    public xp9(jq9 jq9Var, hq9 hq9Var) {
        this.G0 = jq9Var;
        this.F0 = hq9Var;
    }

    @Override // bvb
    public final boolean B() {
        jq9 jq9Var = this.G0;
        CharSequence q = jq9Var.w3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        jq9Var.m5(q);
        return true;
    }

    @Override // bvb
    public final void C() {
        jq9 jq9Var = this.G0;
        CharSequence q = jq9Var.w3.q();
        if (q != null && q.length() > 0) {
            jq9Var.m5(q);
        }
        jq9Var.H2();
    }

    @Override // pub, bvb
    public final void E() {
        super.E();
        this.F0.g();
    }

    @Override // bvb
    public final void G() {
        this.G0.j4();
    }

    @Override // bvb
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.c5();
    }

    @Override // bvb
    public final void J(float f, float f2) {
        jq9 jq9Var = this.G0;
        jq9Var.B3 = true;
        jq9Var.C3 = f;
        jq9Var.D3 = f2;
    }

    @Override // bvb
    public final boolean i() {
        int size;
        jq9 jq9Var = this.G0;
        xp9 xp9Var = jq9Var.w3;
        ArrayList arrayList = jq9Var.u3;
        boolean z = false;
        if (!arrayList.isEmpty() && xp9Var.w() && xp9Var.p0 == 0 && xp9Var.q0 == 0 && xp9Var.r0 <= 0 && xp9Var.s0 == (size = arrayList.size() - 1)) {
            vl0 vl0Var = (vl0) arrayList.get(size);
            String l = fu9.n(vl0Var.b) ? hu9.l(fu9.h(vl0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (xp9Var.t0 == z2) {
                if (xp9Var.u0 >= (z2 ? l.length() : fu9.y(vl0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // bvb
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // bvb
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
