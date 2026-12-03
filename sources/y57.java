// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class y57 extends zc9 {
    public final /* synthetic */ z57 a;

    public y57(z57 z57Var) {
        this.a = z57Var;
    }

    @Override // zc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        int S;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        ad9 layoutManager = recyclerView.getLayoutManager();
        a67 a67Var = this.a.j3;
        if (layoutManager != a67Var.d || (S = RecyclerView.S(view)) == 0 || a67Var.f.N()) {
            return;
        }
        if (a67Var.f.I() == null && a67Var.f.V == null) {
            rect.top = pl.M(2.0f);
        } else {
            S--;
            t57 t57Var = a67Var.d;
            t57Var.z1();
            if (S > t57Var.U) {
                rect.top = pl.M(2.0f);
            }
        }
        rect.right = a67Var.d.C1(S) ? 0 : pl.M(2.0f);
    }
}
