// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class yo4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cp4 b;

    public /* synthetic */ yo4(cp4 cp4Var, byte b) {
        this.a = b;
        this.b = cp4Var;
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
