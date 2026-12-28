// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vm5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm5 b;

    public /* synthetic */ vm5(zm5 zm5Var, byte b) {
        this.a = b;
        this.b = zm5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zm5 zm5Var = this.b;
        switch (b) {
            case 0:
                zm5Var.d = null;
                r45 r45Var = new r45(this, (byte) 22);
                zm5Var.e = r45Var;
                nm.i3(r45Var, zm5Var.w);
                break;
            default:
                zm5Var.setVisibility(4);
                zm5Var.c = null;
                zm5Var.d = null;
                break;
        }
    }
}
