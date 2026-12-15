// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wc5 extends lg9 {
    public final /* synthetic */ sf5 a;

    public wc5(sf5 sf5Var) {
        this.a = sf5Var;
    }

    @Override // lg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, yg9 yg9Var) {
        int T = RecyclerView.T(view);
        if (T >= 0) {
            rect.setEmpty();
            nf5 nf5Var = this.a.E1;
            int i = nf5Var.H;
            if (T < i || T >= nf5Var.I) {
                return;
            }
            int i2 = T - i;
            int i3 = sf5.q5 ? 6 : 2;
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
