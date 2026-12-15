// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class x77 extends yp {
    public final /* synthetic */ d87 c;

    public x77(d87 d87Var) {
        this.c = d87Var;
    }

    @Override // yp
    public final int i(int i) {
        d87 d87Var = this.c;
        t77 t77Var = d87Var.f;
        if (i == 0) {
            return 100;
        }
        int i2 = i - 1;
        Object J = t77Var.J(i2);
        if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
            return 100;
        }
        if (J instanceof TLRPC.Document) {
            return 20;
        }
        if (t77Var.I() != null || t77Var.V != null) {
            i = i2;
        }
        w77 w77Var = d87Var.d;
        w77Var.z1();
        return w77Var.R.get(i);
    }
}
