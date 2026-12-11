// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt0 implements za4, rsa, tsa, ud, vkc {
    public final /* synthetic */ ju0 a;

    public /* synthetic */ wt0(ju0 ju0Var) {
        this.a = ju0Var;
    }

    @Override // rsa
    public final int b() {
        return this.a.n;
    }

    @Override // tsa
    public final float f(RecyclerView recyclerView) {
        return vsa.j(recyclerView);
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.w0((ggc) obj);
    }

    @Override // tsa
    public final RecyclerView j(View view) {
        ju0 ju0Var = this.a;
        if (ju0Var.a) {
            return ((iu0) view).c;
        }
        ju0Var.L.getClass();
        return ((q7b) view).a;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        ju0 ju0Var = this.a;
        ju0Var.getClass();
        ju0Var.presentFragment(new tfc(6, null));
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        this.a.z0();
    }

    @Override // tsa
    public final /* synthetic */ void r(RecyclerView recyclerView) {
        gp9.d(recyclerView);
    }

    @Override // za4
    public final void I(float f, int i) {
    }
}
