// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vr7 extends tnb {
    public ImageView a0;

    @Override // tnb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int L = nd6.a0 ? hm.L(17.0f) : (i3 - i) - hm.L(41.0f);
        int D = um8.D(24.0f, i4 - i2, 2);
        this.a0.layout(L, D, hm.L(24.0f) + L, hm.L(24.0f) + D);
    }

    @Override // tnb, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a0.measure(i, i2);
    }
}
