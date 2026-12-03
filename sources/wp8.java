// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class wp8 extends fd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq8 b;

    public /* synthetic */ wp8(dq8 dq8Var, byte b) {
        this.a = b;
        this.b = dq8Var;
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        dq8 dq8Var = this.b;
        switch (b) {
            case 0:
                dq8Var.b.invalidate();
                dq8Var.y0();
                break;
            default:
                dq8Var.b.invalidate();
                dq8Var.y0();
                break;
        }
    }
}
