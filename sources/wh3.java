// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xh3 b;

    public /* synthetic */ wh3(xh3 xh3Var, byte b) {
        this.a = b;
        this.b = xh3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xh3 xh3Var = this.b;
        switch (b) {
            case 0:
                pj3 pj3Var = xh3Var.c0;
                ValueAnimator valueAnimator = pj3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                pj3Var.l0 = null;
                break;
            default:
                xh3Var.x = false;
                xh3Var.invalidate();
                break;
        }
    }
}
