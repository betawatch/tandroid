// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zj4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ e52 b;

    public zj4(e52 e52Var) {
        this.b = e52Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e52 e52Var = this.b;
        switch (b) {
            case 0:
                ((kk4) e52Var.d).m0.e();
                break;
            default:
                ao4 ao4Var = e52Var.b;
                ao4Var.setAlpha(1.0f);
                kf9.w0(ao4Var);
                ((kk4) e52Var.d).b.removeView(ao4Var);
                break;
        }
    }

    public zj4(e52 e52Var, kf9 kf9Var) {
        this.b = e52Var;
    }
}
