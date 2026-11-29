// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class xeb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zeb b;

    public /* synthetic */ xeb(zeb zebVar, byte b) {
        this.a = b;
        this.b = zebVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zeb zebVar = this.b;
        switch (b) {
            case 0:
                lfb lfbVar = zebVar.y0;
                lfbVar.Y = 0.0f;
                lfbVar.V();
                break;
            default:
                lfb lfbVar2 = zebVar.y0;
                lfbVar2.X = 0.0f;
                lfbVar2.a0 = 0.0f;
                lfbVar2.V();
                break;
        }
    }
}
