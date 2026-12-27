// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yz4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zz4 b;

    public /* synthetic */ yz4(zz4 zz4Var, byte b) {
        this.a = b;
        this.b = zz4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zz4 zz4Var = this.b;
        switch (b) {
            case 0:
                int[] iArr = zz4Var.Q;
                zz4Var.P = iArr;
                zz4Var.R = 0.0f;
                zz4Var.c(iArr, 0);
                if (zz4Var.isAttachedToWindow()) {
                    an.i3(zz4Var.U, 2000L);
                    break;
                }
                break;
            default:
                zz4Var.c0 = 1.0f;
                zz4Var.invalidate();
                break;
        }
    }
}
