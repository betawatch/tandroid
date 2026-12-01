// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wt7 extends vpb {
    public ImageView a0;

    @Override // vpb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = ve6.a0 ? gl.M(17.0f) : (i3 - i) - gl.M(41.0f);
        int D = yo8.D(24.0f, i4 - i2, 2);
        this.a0.layout(M, D, gl.M(24.0f) + M, gl.M(24.0f) + D);
    }

    @Override // vpb, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a0.measure(i, i2);
    }
}
