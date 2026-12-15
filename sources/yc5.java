// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yc5 extends og9 {
    public final /* synthetic */ uf5 a;

    public yc5(uf5 uf5Var) {
        this.a = uf5Var;
    }

    @Override // og9
    public final void d(Rect rect, View view, RecyclerView recyclerView, bh9 bh9Var) {
        int T = RecyclerView.T(view);
        if (T >= 0) {
            rect.setEmpty();
            pf5 pf5Var = this.a.E1;
            int i = pf5Var.H;
            if (T < i || T >= pf5Var.I) {
                return;
            }
            int i2 = T - i;
            int i3 = uf5.q5 ? 6 : 2;
            int i4 = i2 % i3;
            if (i4 == 0) {
                rect.right = bm.M(2.0f);
            } else if (i4 == i3 - 1) {
                rect.left = bm.M(2.0f);
            } else {
                rect.left = bm.M(1.0f);
            }
        }
    }
}
