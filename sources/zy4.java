// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zy4 implements yy4 {
    public final int a;
    public final /* synthetic */ bz4 b;

    public zy4(bz4 bz4Var, int i) {
        this.b = bz4Var;
        this.a = i;
    }

    @Override // yy4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        bz4 bz4Var = this.b;
        yx4 yx4Var = bz4Var.z;
        int i = this.a;
        if (yx4Var == null || i >= 0 || !yx4Var.l().T(-1, 0)) {
            return bz4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
