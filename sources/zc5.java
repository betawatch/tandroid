// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zc5 extends pg9 {
    public final /* synthetic */ vf5 a;

    public zc5(vf5 vf5Var) {
        this.a = vf5Var;
    }

    @Override // pg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ch9 ch9Var) {
        int T = RecyclerView.T(view);
        if (T >= 0) {
            rect.setEmpty();
            qf5 qf5Var = this.a.E1;
            int i = qf5Var.H;
            if (T < i || T >= qf5Var.I) {
                return;
            }
            int i2 = T - i;
            int i3 = vf5.q5 ? 6 : 2;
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
