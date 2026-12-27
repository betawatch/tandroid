// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w48 extends ymd {
    public ImageView e0;

    @Override // ymd, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = oo6.a0 ? an.M(17.0f) : (i3 - i) - an.M(41.0f);
        int E = g09.E(24.0f, i4 - i2, 2);
        this.e0.layout(M, E, an.M(24.0f) + M, an.M(24.0f) + E);
    }

    @Override // ymd, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.e0.measure(i, i2);
    }
}
