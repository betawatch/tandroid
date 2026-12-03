// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zs4 implements ys4 {
    public final int a;
    public final /* synthetic */ bt4 b;

    public zs4(bt4 bt4Var, int i) {
        this.b = bt4Var;
        this.a = i;
    }

    @Override // ys4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        bt4 bt4Var = this.b;
        yr4 yr4Var = bt4Var.z;
        int i = this.a;
        if (yr4Var == null || i >= 0 || !yr4Var.l().T(-1, 0)) {
            return bt4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
