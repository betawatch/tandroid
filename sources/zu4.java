// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zu4 implements yu4 {
    public final int a;
    public final /* synthetic */ bv4 b;

    public zu4(bv4 bv4Var, int i) {
        this.b = bv4Var;
        this.a = i;
    }

    @Override // yu4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        bv4 bv4Var = this.b;
        zt4 zt4Var = bv4Var.z;
        int i = this.a;
        if (zt4Var == null || i >= 0 || !zt4Var.l().T(-1, 0)) {
            return bv4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
