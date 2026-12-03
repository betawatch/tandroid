// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vw5 extends frb {
    public final /* synthetic */ ww5 E;
    public final fw3 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vw5(ww5 ww5Var, Context context) {
        super(context);
        this.E = ww5Var;
        this.x = new fw3(this, (byte) 18);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        fw3 fw3Var = this.x;
        ol.r(fw3Var);
        if (this.y) {
            ol.e3(fw3Var, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ol.r(this.x);
    }
}
