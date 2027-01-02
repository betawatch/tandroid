// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class va8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xa8 b;

    public /* synthetic */ va8(xa8 xa8Var, byte b) {
        this.a = b;
        this.b = xa8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xa8 xa8Var = this.b;
        switch (b) {
            case 0:
                xa8Var.s = null;
                break;
            default:
                xa8Var.w = null;
                break;
        }
    }
}
