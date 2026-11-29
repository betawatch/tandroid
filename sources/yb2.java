// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yb2 extends AnimatorListenerAdapter {
    public final /* synthetic */ bd2 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ fc2 f;

    public yb2(fc2 fc2Var, bd2 bd2Var, float f, float f2, float f3, float f4) {
        this.f = fc2Var;
        this.a = bd2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        bd2 bd2Var = this.a;
        bd2Var.getTransitionParams().e();
        bd2Var.getPhotoImage().i0(this.b, this.c, this.d, this.e);
        cb2 cb2Var = this.f.P;
        if (cb2Var != null) {
            cb2Var.h.setAlpha(1.0f);
        }
        bd2Var.invalidate();
    }
}
