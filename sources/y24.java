// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class y24 extends dc5 {
    public final /* synthetic */ p54 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y24(p54 p54Var) {
        super(5);
        this.Q = p54Var;
    }

    @Override // dc5, qb6, sg9
    public final int n0(int i, yj2 yj2Var, eh9 eh9Var) {
        int n0 = super.n0(i, yj2Var, eh9Var);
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

    @Override // sg9
    public final void u0(RecyclerView recyclerView, eh9 eh9Var, int i) {
        try {
            sb6 sb6Var = new sb6(recyclerView.getContext(), 2);
            sb6Var.a = i;
            v0(sb6Var);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
