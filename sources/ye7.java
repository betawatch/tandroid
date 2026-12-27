// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ye7 extends xq {
    public final /* synthetic */ df7 c;

    public ye7(df7 df7Var) {
        this.c = df7Var;
    }

    @Override // xq
    public final int i(int i) {
        df7 df7Var = this.c;
        ue7 ue7Var = df7Var.f;
        if (i == 0) {
            return 100;
        }
        int i2 = i - 1;
        Object J = ue7Var.J(i2);
        if (J instanceof n3c) {
            return 100;
        }
        if (J instanceof TLRPC.Document) {
            return 20;
        }
        if (ue7Var.I() != null || ue7Var.Y != null) {
            i = i2;
        }
        xe7 xe7Var = df7Var.d;
        xe7Var.z1();
        return xe7Var.R.get(i);
    }
}
