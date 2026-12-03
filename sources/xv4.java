// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class xv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw4 b;

    public /* synthetic */ xv4(bw4 bw4Var, byte b) {
        this.a = b;
        this.b = bw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        bw4 bw4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = bw4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = bw4Var.d0) != null && valueAnimator.isRunning())) {
                    bw4Var.j(bw4Var.M);
                    break;
                } else {
                    bw4Var.n();
                    break;
                }
                break;
            default:
                bw4Var.l();
                break;
        }
    }
}
