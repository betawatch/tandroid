// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class yu1 extends ag9 implements egb {
    public final /* synthetic */ gw1 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yu1(gw1 gw1Var, Context context, ew1 ew1Var) {
        super(context, ew1Var);
        this.g3 = gw1Var;
    }

    @Override // egb
    public final void b(int[] iArr) {
        gw1 gw1Var = this.g3;
        iArr[0] = ((int) gw1Var.R9) - bm.M(4.0f);
        iArr[1] = ms9.f(3.0f, gw1Var.A0.getPaddingBottom(), gw1Var.A0.getMeasuredHeight());
    }
}
