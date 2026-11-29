// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xzb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b0c b;

    public /* synthetic */ xzb(b0c b0cVar, byte b) {
        this.a = b;
        this.b = b0cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b0c b0cVar = this.b;
        switch (b) {
            case 0:
                b0cVar.w = 0;
                b0cVar.n.setVisibility(8);
                break;
            case 1:
                b0cVar.w = 0;
                break;
            default:
                b0cVar.G.setVisibility(8);
                break;
        }
    }
}
