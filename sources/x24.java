// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class x24 extends ac5 {
    public final /* synthetic */ o54 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x24(o54 o54Var) {
        super(5);
        this.Q = o54Var;
    }

    @Override // ac5, nb6, pg9
    public final int n0(int i, yj2 yj2Var, bh9 bh9Var) {
        int n0 = super.n0(i, yj2Var, bh9Var);
        o54 o54Var = this.Q;
        if (n0 != 0 && o54Var.E0.getScrollState() == 1) {
            o54Var.Y1 = false;
            o54Var.Z();
        }
        if (o54Var.U0 == null) {
            h34 h34Var = new h34(o54Var, o54Var.d1, o54Var.u1.a(), o54Var.u1.f(), (byte) 0);
            o54Var.U0 = h34Var;
            h34Var.a();
        }
        o54Var.U0.b();
        return n0;
    }

    @Override // pg9
    public final void u0(RecyclerView recyclerView, bh9 bh9Var, int i) {
        try {
            pb6 pb6Var = new pb6(recyclerView.getContext(), 2);
            pb6Var.a = i;
            v0(pb6Var);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
