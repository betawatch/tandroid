// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wa9 extends oe9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ib9 b;

    public /* synthetic */ wa9(ib9 ib9Var, byte b) {
        this.a = b;
        this.b = ib9Var;
    }

    @Override // oe9
    public final void d(Rect rect, View view, RecyclerView recyclerView, bf9 bf9Var) {
        byte b = this.a;
        ib9 ib9Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, bf9Var);
                if (!ib9Var.n()) {
                    int S = RecyclerView.S(view);
                    if (S == 0) {
                        rect.left = ul.M(6.0f);
                    }
                    rect.right = ul.M(4.0f);
                    if (S == ib9Var.b0.b() - 1) {
                        if ((!ib9Var.V.isEmpty() && !qh7.s1(ib9Var.K).N3()) || ib9Var.n()) {
                            rect.right = ul.M(2.0f);
                            break;
                        } else {
                            rect.right = ul.M(6.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = 0;
                    rect.right = 0;
                    break;
                }
                break;
            default:
                int S2 = RecyclerView.S(view);
                if (S2 == 0) {
                    rect.left = ul.M(8.0f);
                }
                if (S2 == ib9Var.b0.b() - 1) {
                    rect.right = ul.M(8.0f);
                    break;
                }
                break;
        }
    }
}
