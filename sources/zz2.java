// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zz2 extends View {
    public final yz2 a;

    public zz2(Context context, wie wieVar) {
        super(context);
        setVisibility(8);
        yz2 yz2Var = new yz2(wieVar, this, true);
        this.a = yz2Var;
        yz2Var.E = true;
    }

    public float getEnterProgress() {
        int i;
        yz2 yz2Var = this.a;
        float f = yz2Var.k;
        return (f == 1.0f || !((i = yz2Var.c) == 0 || i == 1)) ? yz2Var.g == 0 ? 0.0f : 1.0f : i == 0 ? f : 1.0f - f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.a(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.d(getMeasuredHeight(), getMeasuredWidth());
    }

    public void setGravity(int i) {
        this.a.y = i;
    }

    public void setReverse(boolean z) {
        this.a.B = z;
    }
}
