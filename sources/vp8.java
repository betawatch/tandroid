// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vp8 extends ed9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq8 b;

    public /* synthetic */ vp8(cq8 cq8Var, byte b) {
        this.a = b;
        this.b = cq8Var;
    }

    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        cq8 cq8Var = this.b;
        switch (b) {
            case 0:
                cq8Var.b.invalidate();
                cq8Var.y0();
                break;
            default:
                cq8Var.b.invalidate();
                cq8Var.y0();
                break;
        }
    }
}
