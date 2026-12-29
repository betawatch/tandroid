// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zj6 extends sh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lk6 b;

    public /* synthetic */ zj6(lk6 lk6Var, byte b) {
        this.a = b;
        this.b = lk6Var;
    }

    @Override // sh9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        lk6 lk6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && lk6Var.x0 && lk6Var.y0) {
                    nm.x1(lk6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                lk6Var.Q = z;
                if (!z && lk6Var.L != null) {
                    lk6Var.L = null;
                    break;
                }
                break;
        }
    }

    @Override // sh9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                lk6 lk6Var = this.b;
                lk6Var.V0(false);
                if (lk6Var.L != null) {
                    lk6Var.N += i2;
                    break;
                }
                break;
        }
    }
}
