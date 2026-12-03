// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class wla extends pna {
    public final /* synthetic */ uoa Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wla(uoa uoaVar, Context context) {
        super(context);
        this.Q = uoaVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        pna pnaVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        uoa uoaVar = this.Q;
        pna[] pnaVarArr = uoaVar.n0;
        if (pnaVarArr[0] == this) {
            float f2 = translationX - f;
            f25 f25Var = uoaVar.j2;
            if (f25Var != null) {
                float f3 = uoaVar.k2 + f2;
                uoaVar.k2 = f3;
                int i = (int) f3;
                if (i != 0) {
                    uoaVar.k2 = f3 - i;
                    f25Var.h(i, 0);
                }
            }
        }
        if (uoaVar.j1 && (pnaVar = pnaVarArr[0]) == this) {
            float abs = Math.abs(pnaVar.getTranslationX()) / pnaVarArr[0].getMeasuredWidth();
            uoaVar.k1(abs, pnaVarArr[1].F);
            if (uoaVar.s()) {
                byte b = uoaVar.A0;
                if (b == 2) {
                    uoaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    uoaVar.r0 = abs;
                }
                uoaVar.P1(abs);
                float W = uoaVar.W(abs);
                uoaVar.s0 = W;
                uoaVar.u0.setVisibility((W == 0.0f || !uoaVar.s() || uoaVar.n0()) ? 4 : 0);
            } else {
                uoaVar.r0 = 0.0f;
            }
            uoaVar.L1(false);
        }
        uoaVar.D();
        vl3 vl3Var = uoaVar.S0;
        if (vl3Var != null) {
            vl3Var.setTranslationY(uoaVar.Q1);
        }
    }
}
