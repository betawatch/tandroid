// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wa8 extends zn9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ ya8 d;

    public wa8(ya8 ya8Var, Context context) {
        this.d = ya8Var;
        this.c = context;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        xa8 xa8Var = (xa8) vo9Var.a;
        ViewGroup.LayoutParams layoutParams = xa8Var.getLayoutParams();
        ya8 ya8Var = this.d;
        layoutParams.height = ((ya8Var.getHeight() - ya8Var.getPaddingTop()) - ya8Var.getPaddingBottom()) / 2;
        vm8 vm8Var = ya8Var.l3;
        if (vm8Var != null) {
            xa8Var.a = vm8Var.b(i);
            xa8Var.invalidate();
            xa8Var.b = ya8Var.k3 == i ? 1.0f : 0.0f;
            xa8Var.invalidate();
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        return new en9(new xa8(this.d, this.c));
    }
}
