// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w92 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oa2 b;

    public /* synthetic */ w92(oa2 oa2Var, byte b) {
        this.a = b;
        this.b = oa2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oa2 oa2Var = this.b;
        switch (b) {
            case 0:
                oa2Var.T.setTranslationY(0.0f);
                break;
            case 1:
                oa2Var.T.setTranslationY(0.0f);
                break;
            default:
                oa2Var.u1 = false;
                oa2Var.T.setTranslationY(0.0f);
                oa2Var.p0();
                break;
        }
    }
}
