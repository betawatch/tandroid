// default package

import android.view.TextureView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class wu5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (uu5.c) {
            uu5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (uu5.c) {
            uu5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
