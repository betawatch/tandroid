// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xd7 extends mn9 {
    public final /* synthetic */ yd7 a;

    public xd7(yd7 yd7Var) {
        this.a = yd7Var;
    }

    @Override // mn9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zn9 zn9Var) {
        int U;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        nn9 layoutManager = recyclerView.getLayoutManager();
        zd7 zd7Var = this.a.n3;
        if (layoutManager != zd7Var.d || (U = RecyclerView.U(view)) == 0 || zd7Var.f.N()) {
            return;
        }
        if (zd7Var.f.I() == null && zd7Var.f.Y == null) {
            rect.top = cm.M(2.0f);
        } else {
            U--;
            sd7 sd7Var = zd7Var.d;
            sd7Var.z1();
            if (U > sd7Var.U) {
                rect.top = cm.M(2.0f);
            }
        }
        rect.right = zd7Var.d.C1(U) ? 0 : cm.M(2.0f);
    }
}
