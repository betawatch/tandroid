// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xt4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bu4 b;

    public /* synthetic */ xt4(bu4 bu4Var, byte b) {
        this.a = b;
        this.b = bu4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        bu4 bu4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = bu4Var.h0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = bu4Var.g0) != null && valueAnimator.isRunning())) {
                    bu4Var.j(bu4Var.P);
                    break;
                } else {
                    bu4Var.n();
                    break;
                }
                break;
            default:
                bu4Var.l();
                break;
        }
    }
}
