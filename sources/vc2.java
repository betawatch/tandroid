// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vc2 extends AnimatorListenerAdapter {
    public final /* synthetic */ yd2 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ bd2 f;

    public vc2(bd2 bd2Var, yd2 yd2Var, float f, float f2, float f3, float f4) {
        this.f = bd2Var;
        this.a = yd2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        yd2 yd2Var = this.a;
        yd2Var.getTransitionParams().e();
        yd2Var.getPhotoImage().g0(this.b, this.c, this.d, this.e);
        yb2 yb2Var = this.f.P;
        if (yb2Var != null) {
            yb2Var.h.setAlpha(1.0f);
        }
        yd2Var.invalidate();
    }
}
