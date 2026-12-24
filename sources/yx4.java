// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class yx4 extends si9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hy4 b;

    public /* synthetic */ yx4(hy4 hy4Var, byte b) {
        this.a = b;
        this.b = hy4Var;
    }

    @Override // si9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        hy4 hy4Var = this.b;
        switch (b) {
            case 0:
                hy4Var.invalidate();
                break;
            default:
                t7 t7Var = hy4Var.H;
                if (hy4Var.n.J1 && t7Var != null && t7Var.getSearchField() != null) {
                    bm.x1(t7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
