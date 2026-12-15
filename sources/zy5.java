// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zy5 extends ug9 {
    public final /* synthetic */ nb6 a;
    public final /* synthetic */ lz5 b;

    public zy5(lz5 lz5Var, nb6 nb6Var) {
        this.b = lz5Var;
        this.a = nb6Var;
    }

    @Override // ug9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        lz5 lz5Var = this.b;
        lz5Var.D0();
        if (!lz5Var.H1 || lz5Var.G1) {
            return;
        }
        if (lz5Var.I1 - this.a.M0() < 10) {
            lz5Var.z0();
        }
    }
}
