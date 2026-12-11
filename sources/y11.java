// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class y11 extends e21 {
    @Override // e21
    public final float a() {
        return 1.0f;
    }

    @Override // e21
    public final float c() {
        return 1.0f;
    }

    @Override // e21
    public final int d() {
        return R.raw.photo_blur;
    }

    @Override // e21
    public final float f() {
        return 0.35f;
    }

    @Override // e21
    public final String h(int i) {
        if (i == 0) {
            return "blitWithMaskBlurer";
        }
        if (i == 1) {
            return "compositeWithMaskBlurer";
        }
        if (i != 2) {
            return null;
        }
        return "brush";
    }
}
