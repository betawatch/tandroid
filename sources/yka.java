// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yka extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yma b;

    public /* synthetic */ yka(yma ymaVar, byte b) {
        this.a = b;
        this.b = ymaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yma ymaVar = this.b;
        switch (b) {
            case 0:
                ymaVar.O0 = null;
                break;
            default:
                r7 r7Var = ymaVar.q0;
                ymaVar.i1 = null;
                boolean z = ymaVar.l1;
                tla[] tlaVarArr = ymaVar.n0;
                if (z) {
                    tlaVarArr[1].setVisibility(8);
                    if (r7Var == null || ymaVar.q()) {
                        ymaVar.r0 = ymaVar.V(0.0f);
                        ymaVar.K1(0.0f);
                    } else {
                        ymaVar.setSearchItemVisibility(ymaVar.s0() ? 8 : 4);
                        ymaVar.r0 = 0.0f;
                    }
                    ymaVar.G1(false);
                    ymaVar.A0 = (byte) 0;
                } else {
                    tla tlaVar = tlaVarArr[0];
                    tlaVarArr[0] = tlaVarArr[1];
                    tlaVarArr[1] = tlaVar;
                    tlaVar.setVisibility(8);
                    if (r7Var != null && ymaVar.A0 == 2) {
                        ymaVar.setSearchItemVisibility(ymaVar.s0() ? 8 : 4);
                    }
                    ymaVar.A0 = (byte) 0;
                    ymaVar.g1(1.0f, tlaVarArr[0].F);
                    ymaVar.S0();
                    ymaVar.q1();
                }
                ymaVar.j1 = false;
                ymaVar.B1 = false;
                ymaVar.A1 = false;
                ymaVar.setHeaderEnabled(true);
                ymaVar.L0.setEnabled(true);
                break;
        }
    }
}
