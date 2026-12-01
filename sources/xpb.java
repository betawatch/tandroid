// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xpb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ zpb c;

    public /* synthetic */ xpb(zpb zpbVar, int i, byte b) {
        this.a = b;
        this.c = zpbVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        zpb zpbVar = this.c;
        switch (b) {
            case 0:
                zpbVar.r = 0;
                zpbVar.setBackgroundColor(i);
                zpbVar.invalidate();
                break;
            default:
                zpbVar.setBackgroundColor(i);
                zpbVar.r = 0;
                zpbVar.invalidate();
                break;
        }
    }
}
