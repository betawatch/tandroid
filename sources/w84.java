// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w84 extends bmb {
    public final /* synthetic */ byte K3;
    public final /* synthetic */ x84 L3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public w84(x84 x84Var, Context context, int i, krd krdVar, int i2) {
        super(i, krdVar, context);
        this.L3 = x84Var;
        this.K3 = i2;
    }

    @Override // bmb
    public final boolean K1() {
        return il6.e(8200);
    }

    @Override // bmb
    public final void Q1(int i) {
        x64 x64Var;
        p74 p74Var;
        super.Q1(i);
        x84 x84Var = this.L3;
        j94 j94Var = x84Var.K;
        w84 w84Var = x84Var.r;
        boolean z = w84Var.getSelectedCategory() == null;
        int i2 = j94.W2;
        j94Var.K(z);
        byte b = this.K3;
        if (b == 1 && (p74Var = j94Var.M) != null) {
            p74Var.n(w84Var.getSelectedCategory() == null);
        } else if (b == 0 && (x64Var = j94Var.F0) != null) {
            x64Var.s0 = w84Var.getSelectedCategory() == null;
            x64Var.invalidate();
        }
        x84Var.g(false);
    }
}
