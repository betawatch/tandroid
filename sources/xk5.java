// default package

import android.view.TextureView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public abstract class xk5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (vk5.c) {
            vk5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (vk5.c) {
            vk5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
