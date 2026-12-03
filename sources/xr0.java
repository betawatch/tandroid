// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class xr0 extends zc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ es0 b;

    public /* synthetic */ xr0(es0 es0Var, byte b) {
        this.a = b;
        this.b = es0Var;
    }

    @Override // zc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        byte b = this.a;
        es0 es0Var = this.b;
        switch (b) {
            case 0:
                if (!(view instanceof yoa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    yoa yoaVar = (yoa) view;
                    es0Var.f.getClass();
                    int S = RecyclerView.S(yoaVar);
                    int i = es0Var.h.J;
                    yoaVar.b0 = S < i;
                    int i2 = S % i;
                    yoaVar.W = i2 == 0;
                    yoaVar.a0 = i2 == i - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
            default:
                if (!(view instanceof yoa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    yoa yoaVar2 = (yoa) view;
                    es0Var.r.getClass();
                    int S2 = RecyclerView.S(yoaVar2);
                    int i3 = es0Var.s.J;
                    yoaVar2.b0 = S2 < i3;
                    int i4 = S2 % i3;
                    yoaVar2.W = i4 == 0;
                    yoaVar2.a0 = i4 == i3 - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
        }
    }
}
