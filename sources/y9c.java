// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class y9c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cac b;

    public /* synthetic */ y9c(cac cacVar, byte b) {
        this.a = b;
        this.b = cacVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cac cacVar = this.b;
        switch (b) {
            case 0:
                cacVar.w = 0;
                cacVar.n.setVisibility(8);
                break;
            case 1:
                cacVar.w = 0;
                break;
            default:
                cacVar.G.setVisibility(8);
                break;
        }
    }
}
