// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yg6 extends ue9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lh6 b;

    public /* synthetic */ yg6(lh6 lh6Var, byte b) {
        this.a = b;
        this.b = lh6Var;
    }

    @Override // ue9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        lh6 lh6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && lh6Var.u0 && lh6Var.v0) {
                    ul.v1(lh6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                lh6Var.N = z;
                if (!z && lh6Var.I != null) {
                    lh6Var.I = null;
                    break;
                }
                break;
        }
    }

    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                lh6 lh6Var = this.b;
                lh6Var.N0(false);
                if (lh6Var.I != null) {
                    lh6Var.K += i2;
                    break;
                }
                break;
        }
    }
}
