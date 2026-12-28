// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yj3 b;

    public /* synthetic */ xj3(yj3 yj3Var, byte b) {
        this.a = b;
        this.b = yj3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yj3 yj3Var = this.b;
        switch (b) {
            case 0:
                ql3 ql3Var = yj3Var.f0;
                ValueAnimator valueAnimator = ql3Var.n0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                ql3Var.o0 = null;
                break;
            default:
                yj3Var.x = false;
                yj3Var.invalidate();
                break;
        }
    }
}
