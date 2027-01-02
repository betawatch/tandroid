// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zk3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ al3 b;

    public /* synthetic */ zk3(al3 al3Var, byte b) {
        this.a = b;
        this.b = al3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        al3 al3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = al3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == al3Var.e) {
                    al3Var.e = null;
                    break;
                }
                break;
            default:
                Runnable runnable2 = al3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == al3Var.e) {
                    al3Var.e = null;
                    break;
                }
                break;
        }
    }
}
