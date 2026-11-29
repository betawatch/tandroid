// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vnb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ xnb c;

    public /* synthetic */ vnb(xnb xnbVar, int i, byte b) {
        this.a = b;
        this.c = xnbVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        xnb xnbVar = this.c;
        switch (b) {
            case 0:
                xnbVar.r = 0;
                xnbVar.setBackgroundColor(i);
                xnbVar.invalidate();
                break;
            default:
                xnbVar.setBackgroundColor(i);
                xnbVar.r = 0;
                xnbVar.invalidate();
                break;
        }
    }
}
