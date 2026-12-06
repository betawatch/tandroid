// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yw5 extends ue9 {
    public final /* synthetic */ l96 a;
    public final /* synthetic */ lx5 b;

    public yw5(lx5 lx5Var, l96 l96Var) {
        this.b = lx5Var;
        this.a = l96Var;
    }

    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        lx5 lx5Var = this.b;
        lx5Var.D0();
        if (!lx5Var.H1 || lx5Var.G1) {
            return;
        }
        if (lx5Var.I1 - this.a.M0() < 10) {
            lx5Var.z0();
        }
    }
}
