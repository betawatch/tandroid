// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class wb2 extends AnimatorListenerAdapter {
    public final /* synthetic */ yc2 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ cc2 f;

    public wb2(cc2 cc2Var, yc2 yc2Var, float f, float f2, float f3, float f4) {
        this.f = cc2Var;
        this.a = yc2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        yc2 yc2Var = this.a;
        yc2Var.getTransitionParams().e();
        yc2Var.getPhotoImage().i0(this.b, this.c, this.d, this.e);
        ab2 ab2Var = this.f.P;
        if (ab2Var != null) {
            ab2Var.h.setAlpha(1.0f);
        }
        yc2Var.invalidate();
    }
}
