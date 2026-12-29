// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zd8 extends sh9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ fe8 b;

    /* JADX WARN: Multi-variable type inference failed */
    public zd8(fe8 fe8Var, int i) {
        this.b = fe8Var;
        this.a = i;
    }

    @Override // sh9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        fe8 fe8Var = this.b;
        fe8Var.h();
        if (fe8Var.O != null) {
            if (fe8Var.N == null || !fe8Var.b()) {
                return;
            }
            fe8Var.N.r(false);
            return;
        }
        ne8 ne8Var = fe8Var.t0;
        y6b y6bVar = this.a ? ne8Var.c : ne8Var.b;
        if (y6bVar == null || !fe8Var.b()) {
            return;
        }
        y6bVar.a();
    }
}
