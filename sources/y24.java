// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class y24 extends yp {
    public final /* synthetic */ o54 c;

    public y24(o54 o54Var) {
        this.c = o54Var;
    }

    @Override // yp
    public final int i(int i) {
        o54 o54Var = this.c;
        j54 j54Var = o54Var.A0;
        ig9 adapter = o54Var.E0.getAdapter();
        g54 g54Var = o54Var.z0;
        if (adapter != g54Var) {
            if (i == j54Var.y || !(j54Var.r.get(i) == null || (j54Var.r.get(i) instanceof TLRPC.Document))) {
                return g54Var.d;
            }
            return 1;
        }
        if (i == 0) {
            return g54Var.d;
        }
        if (i == g54Var.s || !(g54Var.h.get(i) == null || (g54Var.h.get(i) instanceof TLRPC.Document))) {
            return g54Var.d;
        }
        return 1;
    }
}
