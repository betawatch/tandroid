// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zq0 extends db9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr0 b;

    public /* synthetic */ zq0(gr0 gr0Var, byte b) {
        this.a = b;
        this.b = gr0Var;
    }

    @Override // db9
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
        byte b = this.a;
        gr0 gr0Var = this.b;
        switch (b) {
            case 0:
                if (!(view instanceof cna)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    cna cnaVar = (cna) view;
                    gr0Var.f.getClass();
                    int S = RecyclerView.S(cnaVar);
                    int i = gr0Var.h.J;
                    cnaVar.b0 = S < i;
                    int i2 = S % i;
                    cnaVar.W = i2 == 0;
                    cnaVar.a0 = i2 == i - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
            default:
                if (!(view instanceof cna)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    cna cnaVar2 = (cna) view;
                    gr0Var.r.getClass();
                    int S2 = RecyclerView.S(cnaVar2);
                    int i3 = gr0Var.s.J;
                    cnaVar2.b0 = S2 < i3;
                    int i4 = S2 % i3;
                    cnaVar2.W = i4 == 0;
                    cnaVar2.a0 = i4 == i3 - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
        }
    }
}
