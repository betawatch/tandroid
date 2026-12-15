// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wcb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xcb b;

    public /* synthetic */ wcb(xcb xcbVar, byte b) {
        this.a = b;
        this.b = xcbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xcb xcbVar = this.b;
        switch (b) {
            case 0:
                xcbVar.s.setVisibility(8);
                break;
            case 1:
                xcbVar.s.setVisibility(8);
                break;
            default:
                xcbVar.s.setVisibility(8);
                break;
        }
    }
}
