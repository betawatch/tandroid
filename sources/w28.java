// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class w28 extends mf9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ y28 d;

    public w28(y28 y28Var, Context context) {
        this.d = y28Var;
        this.c = context;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        x28 x28Var = (x28) ig9Var.a;
        ViewGroup.LayoutParams layoutParams = x28Var.getLayoutParams();
        y28 y28Var = this.d;
        layoutParams.height = ((y28Var.getHeight() - y28Var.getPaddingTop()) - y28Var.getPaddingBottom()) / 2;
        ue8 ue8Var = y28Var.j3;
        if (ue8Var != null) {
            x28Var.a = ue8Var.b(i);
            x28Var.invalidate();
            x28Var.b = y28Var.i3 == i ? 1.0f : 0.0f;
            x28Var.invalidate();
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        return new re9(new x28(this.d, this.c));
    }
}
