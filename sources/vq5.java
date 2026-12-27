// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vq5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ wq5 c;

    public /* synthetic */ vq5(wq5 wq5Var, boolean z, byte b) {
        this.a = b;
        this.c = wq5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        zx1 zx1Var;
        cw cwVar;
        byte b = this.a;
        boolean z = this.b;
        wq5 wq5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                wq5Var.x = f;
                wq5Var.e.setTranslationY(f * an.M(48.0f));
                wq5Var.e.setPadding(0, 0, 0, (int) (wq5Var.x * an.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                wq5Var.I = f;
                wq5Var.n.setScaleX(an.V1(0.95f, 1.0f, f));
                wq5Var.n.setScaleY(an.V1(0.95f, 1.0f, wq5Var.I));
                au1 au1Var = wq5Var.f;
                if (au1Var != null && (zx1Var = au1Var.a) != null && (cwVar = zx1Var.e4) != null) {
                    cwVar.setScaleX(an.V1(1.0f, 0.95f, wq5Var.I));
                    wq5Var.f.a.e4.setScaleY(an.V1(1.0f, 0.95f, wq5Var.I));
                }
                wq5Var.h.setAlpha(wq5Var.I);
                if (!z) {
                    wq5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
