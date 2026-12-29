// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xn3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn3 b;

    public /* synthetic */ xn3(yn3 yn3Var, byte b) {
        this.a = b;
        this.b = yn3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yn3 yn3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = yn3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == yn3Var.e) {
                    yn3Var.e = null;
                    break;
                }
                break;
            default:
                Runnable runnable2 = yn3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == yn3Var.e) {
                    yn3Var.e = null;
                    break;
                }
                break;
        }
    }
}
