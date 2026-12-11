// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ww7 extends btb {
    public ImageView b0;

    @Override // btb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = jh6.a0 ? am.M(17.0f) : (i3 - i) - am.M(41.0f);
        int E = zr8.E(24.0f, i4 - i2, 2);
        this.b0.layout(M, E, am.M(24.0f) + M, am.M(24.0f) + E);
    }

    @Override // btb, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b0.measure(i, i2);
    }
}
