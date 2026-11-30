// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class vfb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xfb b;

    public /* synthetic */ vfb(xfb xfbVar, byte b) {
        this.a = b;
        this.b = xfbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xfb xfbVar = this.b;
        switch (b) {
            case 0:
                jgb jgbVar = xfbVar.y0;
                jgbVar.Y = 0.0f;
                jgbVar.V();
                break;
            default:
                jgb jgbVar2 = xfbVar.y0;
                jgbVar2.X = 0.0f;
                jgbVar2.a0 = 0.0f;
                jgbVar2.V();
                break;
        }
    }
}
