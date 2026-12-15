// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xpa extends og9 {
    public final /* synthetic */ qpa a;
    public final /* synthetic */ qsa b;

    public xpa(qsa qsaVar, qpa qpaVar) {
        this.b = qsaVar;
        this.a = qpaVar;
    }

    @Override // og9
    public final void d(Rect rect, View view, RecyclerView recyclerView, bh9 bh9Var) {
        qpa qpaVar = this.a;
        if (qpaVar.h.getAdapter() == this.b.R) {
            int T = RecyclerView.T(view);
            rect.left = 0;
            rect.bottom = 0;
            rpa rpaVar = qpaVar.x;
            rpaVar.z1();
            if (T <= rpaVar.U) {
                rect.top = 0;
            } else {
                rect.top = bm.M(2.0f);
            }
            rect.right = qpaVar.x.C1(T) ? 0 : bm.M(2.0f);
            return;
        }
        if (!(view instanceof tsa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        tsa tsaVar = (tsa) view;
        qpaVar.h.getClass();
        int T2 = RecyclerView.T(tsaVar);
        int i = qpaVar.x.J;
        tsaVar.b0 = T2 < i;
        int i2 = T2 % i;
        tsaVar.W = i2 == 0;
        tsaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
