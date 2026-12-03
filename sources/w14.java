// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class w14 extends zc9 {
    public final /* synthetic */ s44 a;

    public w14(s44 s44Var) {
        this.a = s44Var;
    }

    @Override // zc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        int S = RecyclerView.S(view);
        s44 s44Var = this.a;
        sc9 adapter = s44Var.i0.getAdapter();
        x34 x34Var = s44Var.o0;
        if (adapter == x34Var && S == x34Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (S == 0) {
            x34Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = pl.M(2.0f);
        y34 y34Var = s44Var.j0;
        x34Var.getClass();
        rect.right = y34Var.C1(S) ? 0 : pl.M(2.0f);
    }
}
