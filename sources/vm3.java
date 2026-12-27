// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wm3 b;

    public /* synthetic */ vm3(wm3 wm3Var, byte b) {
        this.a = b;
        this.b = wm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wm3 wm3Var = this.b;
        switch (b) {
            case 0:
                oo3 oo3Var = wm3Var.f0;
                ValueAnimator valueAnimator = oo3Var.n0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                oo3Var.o0 = null;
                break;
            default:
                wm3Var.x = false;
                wm3Var.invalidate();
                break;
        }
    }
}
