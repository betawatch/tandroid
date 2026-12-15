// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class yu1 extends gg9 implements kgb {
    public final /* synthetic */ gw1 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yu1(gw1 gw1Var, Context context, ew1 ew1Var) {
        super(context, ew1Var);
        this.g3 = gw1Var;
    }

    @Override // kgb
    public final void b(int[] iArr) {
        gw1 gw1Var = this.g3;
        iArr[0] = ((int) gw1Var.R9) - bm.M(4.0f);
        iArr[1] = ss9.f(3.0f, gw1Var.A0.getPaddingBottom(), gw1Var.A0.getMeasuredHeight());
    }
}
