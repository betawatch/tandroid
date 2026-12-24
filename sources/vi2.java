// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vi2 implements zac {
    public final /* synthetic */ cj2 a;

    public vi2(cj2 cj2Var) {
        this.a = cj2Var;
    }

    @Override // zac
    public final boolean a() {
        return this.a.F1;
    }

    @Override // zac
    public final boolean o() {
        return true;
    }

    @Override // zac
    public final void u(boolean z) {
        cj2 cj2Var = this.a;
        yx1 yx1Var = cj2Var.t1;
        cj2Var.F1 = !cj2Var.F1;
        if (cj2Var.E1 != null) {
            cj2Var.H1 = true;
            yx1Var.A7 = true;
            TLRPC.WallPaper wallPaper = cj2Var.F0() ? null : cj2Var.q1.g;
            h64 h64Var = cj2Var.E1.a;
            boolean z2 = h64Var.a;
            wx1 wx1Var = cj2Var.q1;
            if (z2) {
                wx1Var.s(null, wallPaper, z, Boolean.valueOf(cj2Var.F1), false);
            } else {
                wx1Var.s(h64Var, wallPaper, z, Boolean.valueOf(cj2Var.F1), false);
            }
            yx1Var.A7 = false;
        }
    }
}
