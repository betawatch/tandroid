// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class xw5 extends grb {
    public final /* synthetic */ yw5 E;
    public final gw3 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xw5(yw5 yw5Var, Context context) {
        super(context);
        this.E = yw5Var;
        this.x = new gw3(this, (byte) 18);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gw3 gw3Var = this.x;
        pl.r(gw3Var);
        if (this.y) {
            pl.f3(gw3Var, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pl.r(this.x);
    }
}
