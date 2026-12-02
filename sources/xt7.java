// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class xt7 extends xpb {
    public ImageView a0;

    @Override // xpb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = ue6.a0 ? gl.M(17.0f) : (i3 - i) - gl.M(41.0f);
        int D = zo8.D(24.0f, i4 - i2, 2);
        this.a0.layout(M, D, gl.M(24.0f) + M, gl.M(24.0f) + D);
    }

    @Override // xpb, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a0.measure(i, i2);
    }
}
