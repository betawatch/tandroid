// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class wt1 extends rb9 implements z8b {
    public final /* synthetic */ wu1 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wt1(wu1 wu1Var, Context context, uu1 uu1Var) {
        super(context, uu1Var);
        this.i3 = wu1Var;
    }

    @Override // z8b
    public final void b(int[] iArr) {
        wu1 wu1Var = this.i3;
        iArr[0] = ((int) wu1Var.Y9) - pm.M(4.0f);
        iArr[1] = dd8.e(3.0f, wu1Var.E0.getPaddingBottom(), wu1Var.E0.getMeasuredHeight());
    }
}
