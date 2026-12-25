// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ze2 extends AnimatorListenerAdapter {
    public final /* synthetic */ dg2 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ ff2 f;

    public ze2(ff2 ff2Var, dg2 dg2Var, float f, float f2, float f3, float f4) {
        this.f = ff2Var;
        this.a = dg2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        dg2 dg2Var = this.a;
        dg2Var.getTransitionParams().e();
        dg2Var.getPhotoImage().h0(this.b, this.c, this.d, this.e);
        ce2 ce2Var = this.f.P;
        if (ce2Var != null) {
            ce2Var.h.setAlpha(1.0f);
        }
        dg2Var.invalidate();
    }
}
