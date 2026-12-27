// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vu4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zu4 b;

    public /* synthetic */ vu4(zu4 zu4Var, byte b) {
        this.a = b;
        this.b = zu4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                e38.f(mfe.w0).d(new bp4(this, (byte) 10));
                break;
            default:
                e38.f(mfe.w0).d(new bp4(this, (byte) 11));
                break;
        }
    }
}
