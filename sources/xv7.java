// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xv7 extends dsb {
    public ImageView a0;

    @Override // dsb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = ag6.a0 ? pl.M(17.0f) : (i3 - i) - pl.M(41.0f);
        int D = xq8.D(24.0f, i4 - i2, 2);
        this.a0.layout(M, D, pl.M(24.0f) + M, pl.M(24.0f) + D);
    }

    @Override // dsb, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a0.measure(i, i2);
    }
}
