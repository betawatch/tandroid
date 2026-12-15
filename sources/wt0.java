// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt0 implements pb4, dua, fua, vd, vmc {
    public final /* synthetic */ ju0 a;

    public /* synthetic */ wt0(ju0 ju0Var) {
        this.a = ju0Var;
    }

    @Override // dua
    public final int b() {
        return this.a.n;
    }

    @Override // fua
    public final float d(RecyclerView recyclerView) {
        return hua.j(recyclerView);
    }

    @Override // fua
    public final RecyclerView h(View view) {
        ju0 ju0Var = this.a;
        if (ju0Var.a) {
            return ((iu0) view).c;
        }
        ju0Var.L.getClass();
        return ((g9b) view).a;
    }

    @Override // vmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.w0((gic) obj);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ju0 ju0Var = this.a;
        ju0Var.getClass();
        ju0Var.presentFragment(new thc(6, null));
    }

    @Override // fua
    public final /* synthetic */ void r(RecyclerView recyclerView) {
        ps9.d(recyclerView);
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        this.a.z0();
    }

    @Override // pb4
    public final void E(float f, int i) {
    }
}
