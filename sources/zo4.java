// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class zo4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dp4 b;

    public /* synthetic */ zo4(dp4 dp4Var, byte b) {
        this.a = b;
        this.b = dp4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                es7.f(ygc.t0).d(new vl4(this, (byte) 6));
                break;
            default:
                es7.f(ygc.t0).d(new vl4(this, (byte) 7));
                break;
        }
    }
}
