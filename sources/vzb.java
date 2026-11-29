// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vzb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wzb b;

    public /* synthetic */ vzb(wzb wzbVar, byte b) {
        this.a = b;
        this.b = wzbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wzb wzbVar = this.b;
        switch (b) {
            case 0:
                wzbVar.b.s.setVisibility(8);
                break;
            default:
                wzbVar.b.a.setVisibility(8);
                break;
        }
    }
}
