// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vg6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg6 b;
    public final /* synthetic */ xg6 c;

    public /* synthetic */ vg6(xg6 xg6Var, wg6 wg6Var, byte b) {
        this.a = b;
        this.c = xg6Var;
        this.b = wg6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xg6 xg6Var = this.c;
        wg6 wg6Var = this.b;
        switch (b) {
            case 0:
                wg6Var.f = null;
                xg6Var.a();
                break;
            default:
                wg6Var.f = null;
                xg6Var.a();
                break;
        }
    }
}
