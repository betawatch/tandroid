// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class v64 extends xq {
    public final /* synthetic */ j94 c;

    public v64(j94 j94Var) {
        this.c = j94Var;
    }

    @Override // xq
    public final int i(int i) {
        j94 j94Var = this.c;
        e94 e94Var = j94Var.D0;
        to9 adapter = j94Var.H0.getAdapter();
        b94 b94Var = j94Var.C0;
        if (adapter != b94Var) {
            if (i == e94Var.y || !(e94Var.r.get(i) == null || (e94Var.r.get(i) instanceof TLRPC.Document))) {
                return b94Var.d;
            }
            return 1;
        }
        if (i == 0) {
            return b94Var.d;
        }
        if (i == b94Var.s || !(b94Var.h.get(i) == null || (b94Var.h.get(i) instanceof TLRPC.Document))) {
            return b94Var.d;
        }
        return 1;
    }
}
