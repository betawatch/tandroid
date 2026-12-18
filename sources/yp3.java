// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yp3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp3 b;

    public /* synthetic */ yp3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = zp3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == zp3Var.e) {
                    zp3Var.e = null;
                    break;
                }
                break;
            default:
                Runnable runnable2 = zp3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == zp3Var.e) {
                    zp3Var.e = null;
                    break;
                }
                break;
        }
    }
}
