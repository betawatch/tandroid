// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class yj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj3 b;

    public /* synthetic */ yj3(zj3 zj3Var, byte b) {
        this.a = b;
        this.b = zj3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zj3 zj3Var = this.b;
        switch (b) {
            case 0:
                rl3 rl3Var = zj3Var.f0;
                ValueAnimator valueAnimator = rl3Var.n0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                rl3Var.o0 = null;
                break;
            default:
                zj3Var.x = false;
                zj3Var.invalidate();
                break;
        }
    }
}
