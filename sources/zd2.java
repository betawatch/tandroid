// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zd2 extends AnimatorListenerAdapter {
    public final /* synthetic */ bf2 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ fe2 f;

    public zd2(fe2 fe2Var, bf2 bf2Var, float f, float f2, float f3, float f4) {
        this.f = fe2Var;
        this.a = bf2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        bf2 bf2Var = this.a;
        bf2Var.getTransitionParams().e();
        bf2Var.getPhotoImage().h0(this.b, this.c, this.d, this.e);
        cd2 cd2Var = this.f.P;
        if (cd2Var != null) {
            cd2Var.h.setAlpha(1.0f);
        }
        bf2Var.invalidate();
    }
}
