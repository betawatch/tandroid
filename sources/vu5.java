// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vu5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu5 b;

    public /* synthetic */ vu5(wu5 wu5Var, byte b) {
        this.a = b;
        this.b = wu5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wu5 wu5Var = this.b;
        switch (b) {
            case 0:
                wu5Var.e.W1 = null;
                wu5Var.requestLayout();
                break;
            default:
                wu5Var.e.W1 = null;
                wu5Var.a = false;
                break;
        }
    }
}
