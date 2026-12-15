// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wpa extends og9 {
    public final /* synthetic */ qpa a;

    public wpa(qpa qpaVar) {
        this.a = qpaVar;
    }

    @Override // og9
    public final void d(Rect rect, View view, RecyclerView recyclerView, bh9 bh9Var) {
        if (!(view instanceof tsa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        tsa tsaVar = (tsa) view;
        qpa qpaVar = this.a;
        qpaVar.n.getClass();
        int T = RecyclerView.T(tsaVar);
        int i = qpaVar.r.J;
        tsaVar.b0 = T < i;
        int i2 = T % i;
        tsaVar.W = i2 == 0;
        tsaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
