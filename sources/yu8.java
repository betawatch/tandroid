// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yu8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv8 b;

    public /* synthetic */ yu8(cv8 cv8Var, byte b) {
        this.a = b;
        this.b = cv8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cv8 cv8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (cv8Var.getParent() != null) {
                    ((ViewGroup) cv8Var.getParent()).removeView(cv8Var);
                    break;
                }
                break;
            case 1:
                if (cv8Var.getParent() != null) {
                    ((ViewGroup) cv8Var.getParent()).removeView(cv8Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (cv8Var.getParent() != null) {
                    ((ViewGroup) cv8Var.getParent()).removeView(cv8Var);
                    break;
                }
                break;
        }
    }
}
