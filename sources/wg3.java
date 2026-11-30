// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wg3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg3 b;

    public /* synthetic */ wg3(xg3 xg3Var, byte b) {
        this.a = b;
        this.b = xg3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xg3 xg3Var = this.b;
        switch (b) {
            case 0:
                ri3 ri3Var = xg3Var.c0;
                ValueAnimator valueAnimator = ri3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                ri3Var.l0 = null;
                break;
            default:
                xg3Var.x = false;
                xg3Var.invalidate();
                break;
        }
    }
}
