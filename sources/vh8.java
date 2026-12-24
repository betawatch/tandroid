// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vh8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh8 b;

    public /* synthetic */ vh8(zh8 zh8Var, byte b) {
        this.a = b;
        this.b = zh8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zh8 zh8Var = this.b;
        switch (b) {
            case 0:
                zh8Var.s1 = null;
                break;
            default:
                zh8Var.t1 = null;
                break;
        }
    }
}
