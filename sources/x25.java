// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class x25 extends lo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g35 b;

    public /* synthetic */ x25(g35 g35Var, byte b) {
        this.a = b;
        this.b = g35Var;
    }

    @Override // lo9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        g35 g35Var = this.b;
        switch (b) {
            case 0:
                g35Var.invalidate();
                break;
            default:
                t7 t7Var = g35Var.K;
                if (g35Var.n.M1 && t7Var != null && t7Var.getSearchField() != null) {
                    cn.x1(t7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
