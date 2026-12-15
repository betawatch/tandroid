// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wc2 extends AnimatorListenerAdapter {
    public final /* synthetic */ yd2 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ cd2 f;

    public wc2(cd2 cd2Var, yd2 yd2Var, float f, float f2, float f3, float f4) {
        this.f = cd2Var;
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
        yd2Var.getPhotoImage().i0(this.b, this.c, this.d, this.e);
        zb2 zb2Var = this.f.P;
        if (zb2Var != null) {
            zb2Var.h.setAlpha(1.0f);
        }
        yd2Var.invalidate();
    }
}
