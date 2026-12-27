// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yy4 implements xy4 {
    public final int a;
    public final /* synthetic */ az4 b;

    public yy4(az4 az4Var, int i) {
        this.b = az4Var;
        this.a = i;
    }

    @Override // xy4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        az4 az4Var = this.b;
        xx4 xx4Var = az4Var.z;
        int i = this.a;
        if (xx4Var == null || i >= 0 || !xx4Var.l().T(-1, 0)) {
            return az4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
