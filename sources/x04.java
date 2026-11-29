// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class x04 extends ga9 {
    public final /* synthetic */ t34 a;

    public x04(t34 t34Var) {
        this.a = t34Var;
    }

    @Override // ga9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        int S = RecyclerView.S(view);
        t34 t34Var = this.a;
        aa9 adapter = t34Var.i0.getAdapter();
        y24 y24Var = t34Var.o0;
        if (adapter == y24Var && S == y24Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (S == 0) {
            y24Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = hm.L(2.0f);
        z24 z24Var = t34Var.j0;
        y24Var.getClass();
        rect.right = z24Var.C1(S) ? 0 : hm.L(2.0f);
    }
}
