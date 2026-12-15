// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class yi6 extends rg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj6 b;

    public /* synthetic */ yi6(lj6 lj6Var, byte b) {
        this.a = b;
        this.b = lj6Var;
    }

    @Override // rg9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        lj6 lj6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && lj6Var.u0 && lj6Var.v0) {
                    bm.w1(lj6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                lj6Var.N = z;
                if (!z && lj6Var.I != null) {
                    lj6Var.I = null;
                    break;
                }
                break;
        }
    }

    @Override // rg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                lj6 lj6Var = this.b;
                lj6Var.O0(false);
                if (lj6Var.I != null) {
                    lj6Var.K += i2;
                    break;
                }
                break;
        }
    }
}
