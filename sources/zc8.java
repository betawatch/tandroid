// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class zc8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie8 b;

    public /* synthetic */ zc8(ie8 ie8Var, byte b) {
        this.a = b;
        this.b = ie8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        dd8 dd8Var;
        Runnable runnable;
        byte b = this.a;
        ie8 ie8Var = this.b;
        switch (b) {
            case 0:
                ie8Var.T2 = 0.0f;
                ie8Var.R2.setAlpha(1.0f);
                ie8Var.R2.setVisibility(8);
                ie8Var.R2.k();
                break;
            default:
                super.onAnimationEnd(animator);
                ie8Var.n2.e();
                ie8Var.h2 = ie8Var.O1;
                bd8 bd8Var = ie8Var.B1;
                if (bd8Var != null && (runnable = bd8Var.x) != null) {
                    runnable.run();
                    bd8Var.x = null;
                }
                if (ie8Var.k1 && !ie8Var.V1) {
                    zkb zkbVar = ((qkb) ie8Var.q1).d;
                    if (zkbVar.y) {
                        zkbVar.y = false;
                        zkbVar.U();
                    }
                }
                if (!ie8Var.V1 && (dd8Var = ie8Var.D2) != null) {
                    dd8Var.setVisibility(8);
                }
                ie8Var.v2 = true;
                ie8Var.invalidate();
                break;
        }
    }
}
