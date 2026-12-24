// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class x68 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf9 b;

    public /* synthetic */ x68(hf9 hf9Var, byte b) {
        this.a = b;
        this.b = hf9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hf9 hf9Var = this.b;
        switch (b) {
            case 0:
                bm.F2(hf9Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                hf9Var.M0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                hf9Var.R = null;
                hf9Var.o0 = 0.0f;
                hf9Var.m0 = null;
                hf9Var.invalidate();
                break;
        }
    }
}
