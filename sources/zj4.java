// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zj4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ i52 b;

    public zj4(i52 i52Var) {
        this.b = i52Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i52 i52Var = this.b;
        switch (b) {
            case 0:
                ((kk4) i52Var.d).m0.e();
                break;
            default:
                bo4 bo4Var = i52Var.b;
                bo4Var.setAlpha(1.0f);
                tf9.w0(bo4Var);
                ((kk4) i52Var.d).b.removeView(bo4Var);
                break;
        }
    }

    public zj4(i52 i52Var, tf9 tf9Var) {
        this.b = i52Var;
    }
}
