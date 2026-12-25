// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wkd extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xkd b;

    public /* synthetic */ wkd(xkd xkdVar, byte b) {
        this.a = b;
        this.b = xkdVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xkd xkdVar = this.b;
        switch (b) {
            case 0:
                xkdVar.H = null;
                break;
            default:
                xkdVar.H = null;
                break;
        }
    }
}
