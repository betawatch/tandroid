// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zs0 implements y94, tpa, vpa, ed, thc {
    public final /* synthetic */ mt0 a;

    public /* synthetic */ zs0(mt0 mt0Var) {
        this.a = mt0Var;
    }

    @Override // vpa
    public final float b(RecyclerView recyclerView) {
        return xpa.j(recyclerView);
    }

    @Override // tpa
    public final int c() {
        return this.a.n;
    }

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.v0((hdc) obj);
    }

    @Override // vpa
    public final RecyclerView i(View view) {
        mt0 mt0Var = this.a;
        if (mt0Var.a) {
            return ((lt0) view).c;
        }
        mt0Var.L.getClass();
        return ((j4b) view).a;
    }

    @Override // vpa
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        nm9.d(recyclerView);
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        mt0 mt0Var = this.a;
        mt0Var.getClass();
        mt0Var.presentFragment(new ucc(6, null));
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        this.a.y0();
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
