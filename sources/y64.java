// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class y64 extends wh5 {
    public final /* synthetic */ n94 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y64(n94 n94Var) {
        super(5);
        this.Q = n94Var;
    }

    @Override // wh5, bi6, go9
    public final int n0(int i, cm2 cm2Var, so9 so9Var) {
        int n0 = super.n0(i, cm2Var, so9Var);
        n94 n94Var = this.Q;
        if (n0 != 0 && n94Var.H0.getScrollState() == 1) {
            n94Var.b2 = false;
            n94Var.Y();
        }
        if (n94Var.X0 == null) {
            h74 h74Var = new h74(n94Var, n94Var.g1, n94Var.x1.a(), n94Var.x1.f(), (byte) 0);
            n94Var.X0 = h74Var;
            h74Var.a();
        }
        n94Var.X0.b();
        return n0;
    }

    @Override // go9
    public final void u0(RecyclerView recyclerView, so9 so9Var, int i) {
        try {
            di6 di6Var = new di6(recyclerView.getContext(), 2);
            di6Var.a = i;
            v0(di6Var);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
