// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class w2c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a3c b;

    public /* synthetic */ w2c(a3c a3cVar, byte b) {
        this.a = b;
        this.b = a3cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a3c a3cVar = this.b;
        switch (b) {
            case 0:
                a3cVar.w = 0;
                a3cVar.n.setVisibility(8);
                break;
            case 1:
                a3cVar.w = 0;
                break;
            default:
                a3cVar.G.setVisibility(8);
                break;
        }
    }
}
