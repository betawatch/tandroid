// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xp5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ yp5 c;

    public /* synthetic */ xp5(yp5 yp5Var, boolean z, byte b) {
        this.a = b;
        this.c = yp5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        hx1 hx1Var;
        ev evVar;
        byte b = this.a;
        boolean z = this.b;
        yp5 yp5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                yp5Var.x = f;
                yp5Var.e.setTranslationY(f * cm.M(48.0f));
                yp5Var.e.setPadding(0, 0, 0, (int) (yp5Var.x * cm.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                yp5Var.I = f;
                yp5Var.n.setScaleX(cm.U1(0.95f, 1.0f, f));
                yp5Var.n.setScaleY(cm.U1(0.95f, 1.0f, yp5Var.I));
                kt1 kt1Var = yp5Var.f;
                if (kt1Var != null && (hx1Var = kt1Var.a) != null && (evVar = hx1Var.d4) != null) {
                    evVar.setScaleX(cm.U1(1.0f, 0.95f, yp5Var.I));
                    yp5Var.f.a.d4.setScaleY(cm.U1(1.0f, 0.95f, yp5Var.I));
                }
                yp5Var.h.setAlpha(yp5Var.I);
                if (!z) {
                    yp5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
