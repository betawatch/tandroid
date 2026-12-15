// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt0 implements nb4, aua, cua, vd, omc {
    public final /* synthetic */ ju0 a;

    public /* synthetic */ wt0(ju0 ju0Var) {
        this.a = ju0Var;
    }

    @Override // aua
    public final int b() {
        return this.a.n;
    }

    @Override // cua
    public final float d(RecyclerView recyclerView) {
        return eua.j(recyclerView);
    }

    @Override // cua
    public final RecyclerView h(View view) {
        ju0 ju0Var = this.a;
        if (ju0Var.a) {
            return ((iu0) view).c;
        }
        ju0Var.L.getClass();
        return ((d9b) view).a;
    }

    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.w0((zhc) obj);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ju0 ju0Var = this.a;
        ju0Var.getClass();
        ju0Var.presentFragment(new mhc(6, null));
    }

    @Override // cua
    public final /* synthetic */ void r(RecyclerView recyclerView) {
        ms9.d(recyclerView);
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        this.a.z0();
    }

    @Override // nb4
    public final void F(float f, int i) {
    }
}
