// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zv4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aw4 b;

    public /* synthetic */ zv4(aw4 aw4Var, byte b) {
        this.a = b;
        this.b = aw4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        aw4 aw4Var = this.b;
        switch (b) {
            case 0:
                int[] iArr = aw4Var.Q;
                aw4Var.P = iArr;
                aw4Var.R = 0.0f;
                aw4Var.c(iArr, 0);
                if (aw4Var.isAttachedToWindow()) {
                    nm.i3(aw4Var.U, 2000L);
                    break;
                }
                break;
            default:
                aw4Var.c0 = 1.0f;
                aw4Var.invalidate();
                break;
        }
    }
}
