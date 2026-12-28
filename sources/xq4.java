// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xq4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ br4 b;

    public /* synthetic */ xq4(br4 br4Var, byte b) {
        this.a = b;
        this.b = br4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                yv7.f(b6f.w0).d(new zk4(this, (byte) 12));
                break;
            default:
                yv7.f(b6f.w0).d(new zk4(this, (byte) 13));
                break;
        }
    }
}
