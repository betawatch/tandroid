// default package

import android.view.TextureView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public abstract class yt5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (wt5.c) {
            wt5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (wt5.c) {
            wt5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
