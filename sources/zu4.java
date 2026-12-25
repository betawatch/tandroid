// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zu4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dv4 b;

    public /* synthetic */ zu4(dv4 dv4Var, byte b) {
        this.a = b;
        this.b = dv4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                v28.f(yuc.w0).d(new yo4(this, (byte) 12));
                break;
            default:
                v28.f(yuc.w0).d(new yo4(this, (byte) 13));
                break;
        }
    }
}
