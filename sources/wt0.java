// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt0 implements qb4, gua, iua, vd, anc {
    public final /* synthetic */ ju0 a;

    public /* synthetic */ wt0(ju0 ju0Var) {
        this.a = ju0Var;
    }

    @Override // gua
    public final int b() {
        return this.a.n;
    }

    @Override // iua
    public final float d(RecyclerView recyclerView) {
        return kua.j(recyclerView);
    }

    @Override // iua
    public final RecyclerView h(View view) {
        ju0 ju0Var = this.a;
        if (ju0Var.a) {
            return ((iu0) view).c;
        }
        ju0Var.L.getClass();
        return ((j9b) view).a;
    }

    @Override // anc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.w0((kic) obj);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ju0 ju0Var = this.a;
        ju0Var.getClass();
        ju0Var.presentFragment(new xhc(6, null));
    }

    @Override // iua
    public final /* synthetic */ void r(RecyclerView recyclerView) {
        ss9.d(recyclerView);
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        this.a.z0();
    }

    @Override // qb4
    public final void E(float f, int i) {
    }
}
