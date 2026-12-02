// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class vla extends ona {
    public final /* synthetic */ uoa Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vla(uoa uoaVar, Context context) {
        super(context);
        this.Q = uoaVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        ona onaVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        uoa uoaVar = this.Q;
        ona[] onaVarArr = uoaVar.n0;
        if (onaVarArr[0] == this) {
            float f2 = translationX - f;
            e25 e25Var = uoaVar.h2;
            if (e25Var != null) {
                float f3 = uoaVar.i2 + f2;
                uoaVar.i2 = f3;
                int i = (int) f3;
                if (i != 0) {
                    uoaVar.i2 = f3 - i;
                    e25Var.h(i, 0);
                }
            }
        }
        if (uoaVar.j1 && (onaVar = onaVarArr[0]) == this) {
            float abs = Math.abs(onaVar.getTranslationX()) / onaVarArr[0].getMeasuredWidth();
            uoaVar.g1(abs, onaVarArr[1].F);
            if (uoaVar.q()) {
                byte b = uoaVar.A0;
                if (b == 2) {
                    uoaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    uoaVar.r0 = abs;
                }
                uoaVar.K1(abs);
                float U = uoaVar.U(abs);
                uoaVar.s0 = U;
                uoaVar.u0.setVisibility((U == 0.0f || !uoaVar.q() || uoaVar.k0()) ? 4 : 0);
            } else {
                uoaVar.r0 = 0.0f;
            }
            uoaVar.G1(false);
        }
        uoaVar.C();
        ul3 ul3Var = uoaVar.S0;
        if (ul3Var != null) {
            ul3Var.setTranslationY(uoaVar.O1);
        }
    }
}
