// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class yw4 extends ue9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx4 b;

    public /* synthetic */ yw4(hx4 hx4Var, byte b) {
        this.a = b;
        this.b = hx4Var;
    }

    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        hx4 hx4Var = this.b;
        switch (b) {
            case 0:
                hx4Var.invalidate();
                break;
            default:
                t7 t7Var = hx4Var.H;
                if (hx4Var.n.J1 && t7Var != null && t7Var.getSearchField() != null) {
                    ul.v1(t7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
