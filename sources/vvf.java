// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vvf extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wvf b;

    public /* synthetic */ vvf(wvf wvfVar, byte b) {
        this.a = b;
        this.b = wvfVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wvf wvfVar = this.b;
        switch (b) {
            case 0:
                wvfVar.H = null;
                break;
            default:
                wvfVar.H = null;
                break;
        }
    }
}
