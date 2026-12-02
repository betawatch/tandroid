// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
