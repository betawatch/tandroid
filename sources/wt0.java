// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt0 implements qb4, eua, gua, vd, xmc {
    public final /* synthetic */ ju0 a;

    public /* synthetic */ wt0(ju0 ju0Var) {
        this.a = ju0Var;
    }

    @Override // eua
    public final int b() {
        return this.a.n;
    }

    @Override // gua
    public final float d(RecyclerView recyclerView) {
        return iua.j(recyclerView);
    }

    @Override // gua
    public final RecyclerView h(View view) {
        ju0 ju0Var = this.a;
        if (ju0Var.a) {
            return ((iu0) view).c;
        }
        ju0Var.L.getClass();
        return ((h9b) view).a;
    }

    @Override // xmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.w0((iic) obj);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ju0 ju0Var = this.a;
        ju0Var.getClass();
        ju0Var.presentFragment(new vhc(6, null));
    }

    @Override // gua
    public final /* synthetic */ void r(RecyclerView recyclerView) {
        qs9.d(recyclerView);
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        this.a.z0();
    }

    @Override // qb4
    public final void E(float f, int i) {
    }
}
