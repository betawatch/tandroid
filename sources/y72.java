// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class y72 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q82 b;

    public /* synthetic */ y72(q82 q82Var, byte b) {
        this.a = b;
        this.b = q82Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q82 q82Var = this.b;
        switch (b) {
            case 0:
                q82Var.Q.setTranslationY(0.0f);
                break;
            case 1:
                q82Var.Q.setTranslationY(0.0f);
                break;
            default:
                q82Var.r1 = false;
                q82Var.Q.setTranslationY(0.0f);
                q82Var.p0();
                break;
        }
    }
}
