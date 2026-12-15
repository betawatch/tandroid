// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class z24 extends yp {
    public final /* synthetic */ p54 c;

    public z24(p54 p54Var) {
        this.c = p54Var;
    }

    @Override // yp
    public final int i(int i) {
        p54 p54Var = this.c;
        k54 k54Var = p54Var.A0;
        jg9 adapter = p54Var.E0.getAdapter();
        h54 h54Var = p54Var.z0;
        if (adapter != h54Var) {
            if (i == k54Var.y || !(k54Var.r.get(i) == null || (k54Var.r.get(i) instanceof TLRPC.Document))) {
                return h54Var.d;
            }
            return 1;
        }
        if (i == 0) {
            return h54Var.d;
        }
        if (i == h54Var.s || !(h54Var.h.get(i) == null || (h54Var.h.get(i) instanceof TLRPC.Document))) {
            return h54Var.d;
        }
        return 1;
    }
}
