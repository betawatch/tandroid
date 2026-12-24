// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vl3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cm3 b;

    public /* synthetic */ vl3(cm3 cm3Var, byte b) {
        this.a = b;
        this.b = cm3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cm3 cm3Var = this.b;
        switch (b) {
            case 0:
                cm3Var.Y3 = 1.0f;
                cm3Var.b4 = null;
                cm3Var.c4 = null;
                cm3Var.d4 = null;
                cm3Var.invalidate();
                break;
            case 1:
                cm3Var.Z3 = 1.0f;
                cm3Var.invalidate();
                break;
            default:
                int i = (cm3Var.V2 ? 1 : 0) + (cm3Var.T2 ? 2 : 0) + (cm3Var.U2 ? 4 : 0);
                int i2 = cm3Var.y4;
                if (i2 != i) {
                    cm3Var.D(i2, i);
                } else {
                    cm3Var.C4 = false;
                    cm3Var.A4 = i2;
                }
                cm3Var.invalidate();
                break;
        }
    }
}
