// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xy5 extends rg9 {
    public final /* synthetic */ lb6 a;
    public final /* synthetic */ jz5 b;

    public xy5(jz5 jz5Var, lb6 lb6Var) {
        this.b = jz5Var;
        this.a = lb6Var;
    }

    @Override // rg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jz5 jz5Var = this.b;
        jz5Var.D0();
        if (!jz5Var.H1 || jz5Var.G1) {
            return;
        }
        if (jz5Var.I1 - this.a.M0() < 10) {
            jz5Var.z0();
        }
    }
}
