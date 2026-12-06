// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wa5 extends oe9 {
    public final /* synthetic */ td5 a;

    public wa5(td5 td5Var) {
        this.a = td5Var;
    }

    @Override // oe9
    public final void d(Rect rect, View view, RecyclerView recyclerView, bf9 bf9Var) {
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            od5 od5Var = this.a.E1;
            int i = od5Var.H;
            if (S < i || S >= od5Var.I) {
                return;
            }
            int i2 = S - i;
            int i3 = td5.q5 ? 6 : 2;
            int i4 = i2 % i3;
            if (i4 == 0) {
                rect.right = ul.M(2.0f);
            } else if (i4 == i3 - 1) {
                rect.left = ul.M(2.0f);
            } else {
                rect.left = ul.M(1.0f);
            }
        }
    }
}
