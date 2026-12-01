// default package

import android.view.TextureView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public abstract class vl5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (tl5.c) {
            tl5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (tl5.c) {
            tl5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
