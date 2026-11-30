// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zg3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah3 b;

    public /* synthetic */ zg3(ah3 ah3Var, byte b) {
        this.a = b;
        this.b = ah3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ah3 ah3Var = this.b;
        switch (b) {
            case 0:
                ui3 ui3Var = ah3Var.c0;
                ValueAnimator valueAnimator = ui3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                ui3Var.l0 = null;
                break;
            default:
                ah3Var.x = false;
                ah3Var.invalidate();
                break;
        }
    }
}
