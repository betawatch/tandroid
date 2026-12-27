// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v84 extends clb {
    public final /* synthetic */ byte K3;
    public final /* synthetic */ w84 L3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public v84(w84 w84Var, Context context, int i, bqd bqdVar, int i2) {
        super(i, bqdVar, context);
        this.L3 = w84Var;
        this.K3 = i2;
    }

    @Override // clb
    public final boolean K1() {
        return gl6.e(8200);
    }

    @Override // clb
    public final void Q1(int i) {
        w64 w64Var;
        o74 o74Var;
        super.Q1(i);
        w84 w84Var = this.L3;
        i94 i94Var = w84Var.K;
        v84 v84Var = w84Var.r;
        boolean z = v84Var.getSelectedCategory() == null;
        int i2 = i94.W2;
        i94Var.K(z);
        byte b = this.K3;
        if (b == 1 && (o74Var = i94Var.M) != null) {
            o74Var.n(v84Var.getSelectedCategory() == null);
        } else if (b == 0 && (w64Var = i94Var.F0) != null) {
            w64Var.s0 = v84Var.getSelectedCategory() == null;
            w64Var.invalidate();
        }
        w84Var.g(false);
    }
}
