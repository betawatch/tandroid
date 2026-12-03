// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv4 b;

    public /* synthetic */ vv4(zv4 zv4Var, byte b) {
        this.a = b;
        this.b = zv4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        zv4 zv4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = zv4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = zv4Var.d0) != null && valueAnimator.isRunning())) {
                    zv4Var.j(zv4Var.M);
                    break;
                } else {
                    zv4Var.n();
                    break;
                }
                break;
            default:
                zv4Var.l();
                break;
        }
    }
}
