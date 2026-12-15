// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class yu1 extends dg9 implements hgb {
    public final /* synthetic */ gw1 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yu1(gw1 gw1Var, Context context, ew1 ew1Var) {
        super(context, ew1Var);
        this.g3 = gw1Var;
    }

    @Override // hgb
    public final void b(int[] iArr) {
        gw1 gw1Var = this.g3;
        iArr[0] = ((int) gw1Var.R9) - bm.M(4.0f);
        iArr[1] = ps9.f(3.0f, gw1Var.A0.getPaddingBottom(), gw1Var.A0.getMeasuredHeight());
    }
}
