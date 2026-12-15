// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class yu1 extends eg9 implements igb {
    public final /* synthetic */ gw1 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yu1(gw1 gw1Var, Context context, ew1 ew1Var) {
        super(context, ew1Var);
        this.g3 = gw1Var;
    }

    @Override // igb
    public final void b(int[] iArr) {
        gw1 gw1Var = this.g3;
        iArr[0] = ((int) gw1Var.R9) - bm.M(4.0f);
        iArr[1] = qs9.f(3.0f, gw1Var.A0.getPaddingBottom(), gw1Var.A0.getMeasuredHeight());
    }
}
