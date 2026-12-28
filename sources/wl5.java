// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wl5 extends j3b {
    public final /* synthetic */ yl5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wl5(yl5 yl5Var, Context context) {
        super(context);
        this.r = yl5Var;
    }

    @Override // j3b, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.b.setPaused(false);
    }

    @Override // j3b, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.b.setPaused(true);
    }

    @Override // j3b, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - nm.M(52.0f));
    }
}
