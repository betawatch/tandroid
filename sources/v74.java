// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class v74 extends lkb {
    public final /* synthetic */ byte L3;
    public final /* synthetic */ w74 M3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public v74(w74 w74Var, Context context, int i, f6c f6cVar, int i2) {
        super(i, f6cVar, context);
        this.M3 = w74Var;
        this.L3 = i2;
    }

    @Override // lkb
    public final boolean I1() {
        return fk6.e(8200);
    }

    @Override // lkb
    public final void O1(int i) {
        w54 w54Var;
        o64 o64Var;
        super.O1(i);
        w74 w74Var = this.M3;
        i84 i84Var = w74Var.K;
        v74 v74Var = w74Var.r;
        boolean z = v74Var.getSelectedCategory() == null;
        int i2 = i84.W2;
        i84Var.K(z);
        byte b = this.L3;
        if (b == 1 && (o64Var = i84Var.M) != null) {
            o64Var.n(v74Var.getSelectedCategory() == null);
        } else if (b == 0 && (w54Var = i84Var.F0) != null) {
            w54Var.s0 = v74Var.getSelectedCategory() == null;
            w54Var.invalidate();
        }
        w74Var.g(false);
    }
}
