// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt0 implements ab4, ysa, ata, vd, elc {
    public final /* synthetic */ ju0 a;

    public /* synthetic */ wt0(ju0 ju0Var) {
        this.a = ju0Var;
    }

    @Override // ysa
    public final int b() {
        return this.a.n;
    }

    @Override // ata
    public final float f(RecyclerView recyclerView) {
        return cta.j(recyclerView);
    }

    @Override // ata
    public final RecyclerView h(View view) {
        ju0 ju0Var = this.a;
        if (ju0Var.a) {
            return ((iu0) view).c;
        }
        ju0Var.L.getClass();
        return ((v7b) view).a;
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.v0((sgc) obj);
    }

    @Override // vd
    public final void m(de deVar, int i) {
        ju0 ju0Var = this.a;
        ju0Var.getClass();
        ju0Var.presentFragment(new fgc(6, null));
    }

    @Override // ata
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        op9.d(recyclerView);
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        this.a.y0();
    }

    @Override // ab4
    public final void D(float f, int i) {
    }
}
