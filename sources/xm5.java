// default package

import android.view.TextureView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public abstract class xm5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (vm5.c) {
            vm5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (vm5.c) {
            vm5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
