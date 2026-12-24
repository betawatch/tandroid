// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class z25 extends lp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i35 b;

    public /* synthetic */ z25(i35 i35Var, byte b) {
        this.a = b;
        this.b = i35Var;
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        i35 i35Var = this.b;
        switch (b) {
            case 0:
                i35Var.invalidate();
                break;
            default:
                t7 t7Var = i35Var.K;
                if (i35Var.n.M1 && t7Var != null && t7Var.getSearchField() != null) {
                    cn.x1(t7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
