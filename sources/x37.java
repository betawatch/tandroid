// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class x37 extends ga9 {
    public final /* synthetic */ y37 a;

    public x37(y37 y37Var) {
        this.a = y37Var;
    }

    @Override // ga9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        int S;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        ia9 layoutManager = recyclerView.getLayoutManager();
        z37 z37Var = this.a.j3;
        if (layoutManager != z37Var.d || (S = RecyclerView.S(view)) == 0 || z37Var.f.N()) {
            return;
        }
        if (z37Var.f.I() == null && z37Var.f.V == null) {
            rect.top = hm.L(2.0f);
        } else {
            S--;
            s37 s37Var = z37Var.d;
            s37Var.z1();
            if (S > s37Var.U) {
                rect.top = hm.L(2.0f);
            }
        }
        rect.right = z37Var.d.C1(S) ? 0 : hm.L(2.0f);
    }
}
