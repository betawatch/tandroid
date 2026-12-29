// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x72 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p82 b;

    public /* synthetic */ x72(p82 p82Var, byte b) {
        this.a = b;
        this.b = p82Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p82 p82Var = this.b;
        switch (b) {
            case 0:
                p82Var.T.setTranslationY(0.0f);
                break;
            case 1:
                p82Var.T.setTranslationY(0.0f);
                break;
            default:
                p82Var.u1 = false;
                p82Var.T.setTranslationY(0.0f);
                p82Var.p0();
                break;
        }
    }
}
