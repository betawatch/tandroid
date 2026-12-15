// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xx7 extends yub {
    public ImageView b0;

    @Override // yub, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = ii6.a0 ? bm.M(17.0f) : (i3 - i) - bm.M(41.0f);
        int E = dt8.E(24.0f, i4 - i2, 2);
        this.b0.layout(M, E, bm.M(24.0f) + M, bm.M(24.0f) + E);
    }

    @Override // yub, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b0.measure(i, i2);
    }
}
