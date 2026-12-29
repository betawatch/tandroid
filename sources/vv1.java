// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vv1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp7 b;

    public /* synthetic */ vv1(bp7 bp7Var, byte b) {
        this.a = b;
        this.b = bp7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bp7 bp7Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                bp7Var.u(1.0f);
                break;
            default:
                super.onAnimationEnd(animator);
                bp7Var.u(1.0f);
                break;
        }
    }
}
