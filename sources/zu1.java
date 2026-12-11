// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class zu1 extends ye9 implements seb {
    public final /* synthetic */ hw1 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zu1(hw1 hw1Var, Context context, fw1 fw1Var) {
        super(context, fw1Var);
        this.g3 = hw1Var;
    }

    @Override // seb
    public final void b(int[] iArr) {
        hw1 hw1Var = this.g3;
        iArr[0] = ((int) hw1Var.R9) - am.M(4.0f);
        iArr[1] = gp9.f(3.0f, hw1Var.A0.getPaddingBottom(), hw1Var.A0.getMeasuredHeight());
    }
}
