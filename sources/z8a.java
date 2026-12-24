// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class z8a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f9a b;

    public /* synthetic */ z8a(f9a f9aVar, byte b) {
        this.a = b;
        this.b = f9aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f9a f9aVar = this.b;
        switch (b) {
            case 0:
                f9aVar.b0 = null;
                break;
            case 1:
                f9aVar.Y = null;
                break;
            default:
                f9aVar.s0 = null;
                break;
        }
    }
}
