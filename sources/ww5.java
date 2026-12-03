// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
