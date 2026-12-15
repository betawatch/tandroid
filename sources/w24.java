// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class w24 extends yp {
    public final /* synthetic */ m54 c;

    public w24(m54 m54Var) {
        this.c = m54Var;
    }

    @Override // yp
    public final int i(int i) {
        m54 m54Var = this.c;
        h54 h54Var = m54Var.A0;
        fg9 adapter = m54Var.E0.getAdapter();
        e54 e54Var = m54Var.z0;
        if (adapter != e54Var) {
            if (i == h54Var.y || !(h54Var.r.get(i) == null || (h54Var.r.get(i) instanceof TLRPC.Document))) {
                return e54Var.d;
            }
            return 1;
        }
        if (i == 0) {
            return e54Var.d;
        }
        if (i == e54Var.s || !(e54Var.h.get(i) == null || (e54Var.h.get(i) instanceof TLRPC.Document))) {
            return e54Var.d;
        }
        return 1;
    }
}
