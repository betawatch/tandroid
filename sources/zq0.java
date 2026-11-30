// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zq0 extends x99 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr0 b;

    public /* synthetic */ zq0(gr0 gr0Var, byte b) {
        this.a = b;
        this.b = gr0Var;
    }

    @Override // x99
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
        byte b = this.a;
        gr0 gr0Var = this.b;
        switch (b) {
            case 0:
                if (!(view instanceof vla)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    vla vlaVar = (vla) view;
                    gr0Var.f.getClass();
                    int S = RecyclerView.S(vlaVar);
                    int i = gr0Var.h.J;
                    vlaVar.b0 = S < i;
                    int i2 = S % i;
                    vlaVar.W = i2 == 0;
                    vlaVar.a0 = i2 == i - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
            default:
                if (!(view instanceof vla)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    vla vlaVar2 = (vla) view;
                    gr0Var.r.getClass();
                    int S2 = RecyclerView.S(vlaVar2);
                    int i3 = gr0Var.s.J;
                    vlaVar2.b0 = S2 < i3;
                    int i4 = S2 % i3;
                    vlaVar2.W = i4 == 0;
                    vlaVar2.a0 = i4 == i3 - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
        }
    }
}
