// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ww5 extends grb {
    public final /* synthetic */ xw5 E;
    public final fw3 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww5(xw5 xw5Var, Context context) {
        super(context);
        this.E = xw5Var;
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
