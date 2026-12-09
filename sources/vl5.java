// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vl5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zl5 b;

    public /* synthetic */ vl5(zl5 zl5Var, byte b) {
        this.a = b;
        this.b = zl5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zl5 zl5Var = this.b;
        switch (b) {
            case 0:
                zl5Var.d = null;
                k75 k75Var = new k75(this, (byte) 15);
                zl5Var.e = k75Var;
                bm.g3(k75Var, zl5Var.w);
                break;
            default:
                zl5Var.setVisibility(4);
                zl5Var.c = null;
                zl5Var.d = null;
                break;
        }
    }
}
