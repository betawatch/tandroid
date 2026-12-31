// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class y11 extends c21 {
    @Override // c21
    public final float a() {
        return 1.0f;
    }

    @Override // c21
    public final float c() {
        return 1.0f;
    }

    @Override // c21
    public final int d() {
        return R.raw.photo_eraser;
    }

    @Override // c21
    public final float f() {
        return 0.35f;
    }

    @Override // c21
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
