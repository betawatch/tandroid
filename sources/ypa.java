// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ypa extends pg9 {
    public final /* synthetic */ rpa a;
    public final /* synthetic */ rsa b;

    public ypa(rsa rsaVar, rpa rpaVar) {
        this.b = rsaVar;
        this.a = rpaVar;
    }

    @Override // pg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ch9 ch9Var) {
        rpa rpaVar = this.a;
        if (rpaVar.h.getAdapter() == this.b.R) {
            int T = RecyclerView.T(view);
            rect.left = 0;
            rect.bottom = 0;
            spa spaVar = rpaVar.x;
            spaVar.z1();
            if (T <= spaVar.U) {
                rect.top = 0;
            } else {
                rect.top = bm.M(2.0f);
            }
            rect.right = rpaVar.x.C1(T) ? 0 : bm.M(2.0f);
            return;
        }
        if (!(view instanceof usa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        usa usaVar = (usa) view;
        rpaVar.h.getClass();
        int T2 = RecyclerView.T(usaVar);
        int i = rpaVar.x.J;
        usaVar.b0 = T2 < i;
        int i2 = T2 % i;
        usaVar.W = i2 == 0;
        usaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
