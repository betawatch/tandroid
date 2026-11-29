// default package

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class x14 extends s34 {
    public final /* synthetic */ t34 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x14(t34 t34Var) {
        super(t34Var, 1);
        this.d = t34Var;
    }

    @Override // s34, na9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.g0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override // s34, na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        t34 t34Var = this.d;
        u14 u14Var = t34Var.R;
        t34Var.U(u14Var.H0());
        super.b(recyclerView, i, i2);
        t24 t24Var = t34Var.T;
        if (t24Var == null || t34Var.Q.getAdapter() != t24Var) {
            return;
        }
        t24 t24Var2 = t24Var.y.a;
        if (t24Var2.G.W.G || t24Var2.F) {
            return;
        }
        if (u14Var.M0() + 20 > t24Var.b()) {
            s24 s24Var = t24Var.y;
            Objects.requireNonNull(s24Var);
            hm.c3(new zw3(s24Var, (byte) 7));
        }
    }
}
