// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zs0 implements z94, spa, upa, ed, qhc {
    public final /* synthetic */ mt0 a;

    public /* synthetic */ zs0(mt0 mt0Var) {
        this.a = mt0Var;
    }

    @Override // spa
    public final int b() {
        return this.a.n;
    }

    @Override // upa
    public final float d(RecyclerView recyclerView) {
        return wpa.j(recyclerView);
    }

    @Override // upa
    public final RecyclerView f(View view) {
        mt0 mt0Var = this.a;
        if (mt0Var.a) {
            return ((lt0) view).c;
        }
        mt0Var.L.getClass();
        return ((i4b) view).a;
    }

    @Override // qhc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.u0((fdc) obj);
    }

    @Override // upa
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        mm9.d(recyclerView);
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        mt0 mt0Var = this.a;
        mt0Var.getClass();
        mt0Var.presentFragment(new scc(6, null));
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        this.a.x0();
    }

    @Override // z94
    public final void D(float f, int i) {
    }
}
