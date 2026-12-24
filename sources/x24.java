// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class x24 extends jc5 {
    public final /* synthetic */ n54 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x24(n54 n54Var) {
        super(5);
        this.Q = n54Var;
    }

    @Override // jc5, cc6, ni9
    public final int n0(int i, yj2 yj2Var, zi9 zi9Var) {
        int n0 = super.n0(i, yj2Var, zi9Var);
        n54 n54Var = this.Q;
        if (n0 != 0 && n54Var.E0.getScrollState() == 1) {
            n54Var.Y1 = false;
            n54Var.Y();
        }
        if (n54Var.U0 == null) {
            h34 h34Var = new h34(n54Var, n54Var.d1, n54Var.u1.a(), n54Var.u1.f(), (byte) 0);
            n54Var.U0 = h34Var;
            h34Var.a();
        }
        n54Var.U0.b();
        return n0;
    }

    @Override // ni9
    public final void u0(RecyclerView recyclerView, zi9 zi9Var, int i) {
        try {
            ec6 ec6Var = new ec6(recyclerView.getContext(), 2);
            ec6Var.a = i;
            v0(ec6Var);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
