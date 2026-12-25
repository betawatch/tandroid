// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xi5 extends fo9 {
    public final /* synthetic */ ul5 a;

    public xi5(ul5 ul5Var) {
        this.a = ul5Var;
    }

    @Override // fo9
    public final void d(Rect rect, View view, RecyclerView recyclerView, so9 so9Var) {
        int U = RecyclerView.U(view);
        if (U >= 0) {
            rect.setEmpty();
            pl5 pl5Var = this.a.H1;
            int i = pl5Var.K;
            if (U < i || U >= pl5Var.L) {
                return;
            }
            int i2 = U - i;
            int i3 = ul5.t5 ? 6 : 2;
            int i4 = i2 % i3;
            if (i4 == 0) {
                rect.right = cn.M(2.0f);
            } else if (i4 == i3 - 1) {
                rect.left = cn.M(2.0f);
            } else {
                rect.left = cn.M(1.0f);
            }
        }
    }
}
