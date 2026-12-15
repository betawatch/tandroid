// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xpa extends pg9 {
    public final /* synthetic */ rpa a;

    public xpa(rpa rpaVar) {
        this.a = rpaVar;
    }

    @Override // pg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ch9 ch9Var) {
        if (!(view instanceof usa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        usa usaVar = (usa) view;
        rpa rpaVar = this.a;
        rpaVar.n.getClass();
        int T = RecyclerView.T(usaVar);
        int i = rpaVar.r.J;
        usaVar.b0 = T < i;
        int i2 = T % i;
        usaVar.W = i2 == 0;
        usaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
