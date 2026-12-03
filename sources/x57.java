// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class x57 extends zc9 {
    public final /* synthetic */ y57 a;

    public x57(y57 y57Var) {
        this.a = y57Var;
    }

    @Override // zc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        int S;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        ad9 layoutManager = recyclerView.getLayoutManager();
        z57 z57Var = this.a.j3;
        if (layoutManager != z57Var.d || (S = RecyclerView.S(view)) == 0 || z57Var.f.N()) {
            return;
        }
        if (z57Var.f.I() == null && z57Var.f.V == null) {
            rect.top = ol.M(2.0f);
        } else {
            S--;
            s57 s57Var = z57Var.d;
            s57Var.z1();
            if (S > s57Var.U) {
                rect.top = ol.M(2.0f);
            }
        }
        rect.right = z57Var.d.C1(S) ? 0 : ol.M(2.0f);
    }
}
