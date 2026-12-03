// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class y72 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p82 b;

    public /* synthetic */ y72(p82 p82Var, byte b) {
        this.a = b;
        this.b = p82Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p82 p82Var = this.b;
        switch (b) {
            case 0:
                p82Var.Q.setTranslationY(0.0f);
                break;
            case 1:
                p82Var.Q.setTranslationY(0.0f);
                break;
            default:
                p82Var.r1 = false;
                p82Var.Q.setTranslationY(0.0f);
                p82Var.o0();
                break;
        }
    }
}
