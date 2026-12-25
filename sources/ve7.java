// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ve7 extends fo9 {
    public final /* synthetic */ we7 a;

    public ve7(we7 we7Var) {
        this.a = we7Var;
    }

    @Override // fo9
    public final void d(Rect rect, View view, RecyclerView recyclerView, so9 so9Var) {
        int U;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        go9 layoutManager = recyclerView.getLayoutManager();
        xe7 xe7Var = this.a.m3;
        if (layoutManager != xe7Var.d || (U = RecyclerView.U(view)) == 0 || xe7Var.f.N()) {
            return;
        }
        if (xe7Var.f.I() == null && xe7Var.f.Y == null) {
            rect.top = cn.M(2.0f);
        } else {
            U--;
            qe7 qe7Var = xe7Var.d;
            qe7Var.z1();
            if (U > qe7Var.U) {
                rect.top = cn.M(2.0f);
            }
        }
        rect.right = xe7Var.d.C1(U) ? 0 : cn.M(2.0f);
    }
}
