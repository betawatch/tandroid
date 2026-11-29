// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zja extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zla b;

    public /* synthetic */ zja(zla zlaVar, byte b) {
        this.a = b;
        this.b = zlaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zla zlaVar = this.b;
        switch (b) {
            case 0:
                zlaVar.O0 = null;
                break;
            default:
                r7 r7Var = zlaVar.q0;
                zlaVar.i1 = null;
                boolean z = zlaVar.l1;
                uka[] ukaVarArr = zlaVar.n0;
                if (z) {
                    ukaVarArr[1].setVisibility(8);
                    if (r7Var == null || zlaVar.q()) {
                        zlaVar.r0 = zlaVar.V(0.0f);
                        zlaVar.K1(0.0f);
                    } else {
                        zlaVar.setSearchItemVisibility(zlaVar.s0() ? 8 : 4);
                        zlaVar.r0 = 0.0f;
                    }
                    zlaVar.G1(false);
                    zlaVar.A0 = (byte) 0;
                } else {
                    uka ukaVar = ukaVarArr[0];
                    ukaVarArr[0] = ukaVarArr[1];
                    ukaVarArr[1] = ukaVar;
                    ukaVar.setVisibility(8);
                    if (r7Var != null && zlaVar.A0 == 2) {
                        zlaVar.setSearchItemVisibility(zlaVar.s0() ? 8 : 4);
                    }
                    zlaVar.A0 = (byte) 0;
                    zlaVar.g1(1.0f, ukaVarArr[0].F);
                    zlaVar.S0();
                    zlaVar.q1();
                }
                zlaVar.j1 = false;
                zlaVar.B1 = false;
                zlaVar.A1 = false;
                zlaVar.setHeaderEnabled(true);
                zlaVar.L0.setEnabled(true);
                break;
        }
    }
}
