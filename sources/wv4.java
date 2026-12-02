// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class wv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aw4 b;

    public /* synthetic */ wv4(aw4 aw4Var, byte b) {
        this.a = b;
        this.b = aw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        aw4 aw4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = aw4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = aw4Var.d0) != null && valueAnimator.isRunning())) {
                    aw4Var.j(aw4Var.M);
                    break;
                } else {
                    aw4Var.n();
                    break;
                }
                break;
            default:
                aw4Var.l();
                break;
        }
    }
}
