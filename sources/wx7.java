// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wx7 extends wub {
    public ImageView b0;

    @Override // wub, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = hi6.a0 ? bm.M(17.0f) : (i3 - i) - bm.M(41.0f);
        int E = ct8.E(24.0f, i4 - i2, 2);
        this.b0.layout(M, E, bm.M(24.0f) + M, bm.M(24.0f) + E);
    }

    @Override // wub, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b0.measure(i, i2);
    }
}
