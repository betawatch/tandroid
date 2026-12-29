// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yl5 extends c5b {
    public final /* synthetic */ am5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yl5(am5 am5Var, Context context) {
        super(context);
        this.r = am5Var;
    }

    @Override // c5b, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.b.setPaused(false);
    }

    @Override // c5b, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.b.setPaused(true);
    }

    @Override // c5b, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - nm.M(52.0f));
    }
}
