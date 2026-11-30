// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class z27 extends yo {
    public final /* synthetic */ f37 c;

    public z27(f37 f37Var) {
        this.c = f37Var;
    }

    @Override // yo
    public final int i(int i) {
        f37 f37Var = this.c;
        v27 v27Var = f37Var.f;
        if (i == 0) {
            return 100;
        }
        int i2 = i - 1;
        Object J = v27Var.J(i2);
        if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
            return 100;
        }
        if (J instanceof TLRPC.Document) {
            return 20;
        }
        if (v27Var.I() != null || v27Var.V != null) {
            i = i2;
        }
        y27 y27Var = f37Var.d;
        y27Var.z1();
        return y27Var.R.get(i);
    }
}
