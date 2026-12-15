// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xz9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d0a b;

    public /* synthetic */ xz9(d0a d0aVar, byte b) {
        this.a = b;
        this.b = d0aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d0a d0aVar = this.b;
        switch (b) {
            case 0:
                d0aVar.Y = null;
                break;
            case 1:
                d0aVar.V = null;
                break;
            default:
                d0aVar.p0 = null;
                break;
        }
    }
}
