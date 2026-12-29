// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wu8 extends sh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dv8 b;

    public /* synthetic */ wu8(dv8 dv8Var, byte b) {
        this.a = b;
        this.b = dv8Var;
    }

    @Override // sh9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        dv8 dv8Var = this.b;
        switch (b) {
            case 0:
                dv8Var.b.invalidate();
                dv8Var.z0();
                break;
            default:
                dv8Var.b.invalidate();
                dv8Var.z0();
                break;
        }
    }
}
