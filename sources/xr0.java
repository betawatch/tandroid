// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xr0 extends ee9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ es0 b;

    public /* synthetic */ xr0(es0 es0Var, byte b) {
        this.a = b;
        this.b = es0Var;
    }

    @Override // ee9
    public final void d(Rect rect, View view, RecyclerView recyclerView, re9 re9Var) {
        byte b = this.a;
        es0 es0Var = this.b;
        switch (b) {
            case 0:
                if (!(view instanceof fqa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    fqa fqaVar = (fqa) view;
                    es0Var.f.getClass();
                    int S = RecyclerView.S(fqaVar);
                    int i = es0Var.h.J;
                    fqaVar.b0 = S < i;
                    int i2 = S % i;
                    fqaVar.W = i2 == 0;
                    fqaVar.a0 = i2 == i - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
            default:
                if (!(view instanceof fqa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    fqa fqaVar2 = (fqa) view;
                    es0Var.r.getClass();
                    int S2 = RecyclerView.S(fqaVar2);
                    int i3 = es0Var.s.J;
                    fqaVar2.b0 = S2 < i3;
                    int i4 = S2 % i3;
                    fqaVar2.W = i4 == 0;
                    fqaVar2.a0 = i4 == i3 - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
        }
    }
}
