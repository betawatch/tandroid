// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class y24 extends bc5 {
    public final /* synthetic */ p54 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y24(p54 p54Var) {
        super(5);
        this.Q = p54Var;
    }

    @Override // bc5, ob6, qg9
    public final int n0(int i, yj2 yj2Var, ch9 ch9Var) {
        int n0 = super.n0(i, yj2Var, ch9Var);
        p54 p54Var = this.Q;
        if (n0 != 0 && p54Var.E0.getScrollState() == 1) {
            p54Var.Y1 = false;
            p54Var.Z();
        }
        if (p54Var.U0 == null) {
            i34 i34Var = new i34(p54Var, p54Var.d1, p54Var.u1.a(), p54Var.u1.f(), (byte) 0);
            p54Var.U0 = i34Var;
            i34Var.a();
        }
        p54Var.U0.b();
        return n0;
    }

    @Override // qg9
    public final void u0(RecyclerView recyclerView, ch9 ch9Var, int i) {
        try {
            qb6 qb6Var = new qb6(recyclerView.getContext(), 2);
            qb6Var.a = i;
            v0(qb6Var);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
