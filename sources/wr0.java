// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wr0 extends yc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ds0 b;

    public /* synthetic */ wr0(ds0 ds0Var, byte b) {
        this.a = b;
        this.b = ds0Var;
    }

    @Override // yc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ld9 ld9Var) {
        byte b = this.a;
        ds0 ds0Var = this.b;
        switch (b) {
            case 0:
                if (!(view instanceof xoa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    xoa xoaVar = (xoa) view;
                    ds0Var.f.getClass();
                    int S = RecyclerView.S(xoaVar);
                    int i = ds0Var.h.J;
                    xoaVar.b0 = S < i;
                    int i2 = S % i;
                    xoaVar.W = i2 == 0;
                    xoaVar.a0 = i2 == i - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
            default:
                if (!(view instanceof xoa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    xoa xoaVar2 = (xoa) view;
                    ds0Var.r.getClass();
                    int S2 = RecyclerView.S(xoaVar2);
                    int i3 = ds0Var.s.J;
                    xoaVar2.b0 = S2 < i3;
                    int i4 = S2 % i3;
                    xoaVar2.W = i4 == 0;
                    xoaVar2.a0 = i4 == i3 - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
        }
    }
}
