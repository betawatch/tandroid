// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class y02 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ i12 c;

    public /* synthetic */ y02(i12 i12Var, boolean z, byte b) {
        this.a = b;
        this.c = i12Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        i12 i12Var = this.c;
        switch (b) {
            case 0:
                j22 j22Var = i12Var.e;
                if (z) {
                    j22Var.B2.setVisibility(8);
                    M = gl.M(36.0f);
                } else {
                    j22Var.I2.setVisibility(8);
                    M = 0;
                }
                for (int i = 0; i < j22Var.G1.size(); i++) {
                    ((e32) j22Var.G1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (i12Var.a == animator) {
                    i12Var.a = null;
                    break;
                }
                break;
            default:
                j22 j22Var2 = i12Var.e;
                j22Var2.F2 = z;
                if (!z) {
                    j22Var2.G2.setVisibility(8);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                j22 j22Var = this.c.e;
                if (this.b) {
                    j22Var.I2.setAlpha(0.0f);
                    j22Var.I2.setVisibility(0);
                    int M = gl.M(36.0f);
                    for (int i = 0; i < j22Var.G1.size(); i++) {
                        ((e32) j22Var.G1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    break;
                } else {
                    j22Var.B2.setAlpha(0.0f);
                    j22Var.B2.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
