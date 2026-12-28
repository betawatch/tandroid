// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xf8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zf8 b;

    public /* synthetic */ xf8(zf8 zf8Var, byte b) {
        this.a = b;
        this.b = zf8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zf8 zf8Var = this.b;
        switch (b) {
            case 0:
                zf8Var.v1 = null;
                break;
            default:
                zf8Var.w1 = null;
                break;
        }
    }
}
