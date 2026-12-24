// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class x11 extends b21 {
    @Override // b21
    public final float a() {
        return 1.0f;
    }

    @Override // b21
    public final float c() {
        return 1.0f;
    }

    @Override // b21
    public final int d() {
        return R.raw.photo_eraser;
    }

    @Override // b21
    public final float f() {
        return 0.35f;
    }

    @Override // b21
    public final String h(int i) {
        if (i == 0) {
            return "blitWithMaskEraser";
        }
        if (i == 1) {
            return "compositeWithMaskEraser";
        }
        if (i != 2) {
            return null;
        }
        return "brush";
    }
}
