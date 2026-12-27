// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zxa extends pza {
    public final /* synthetic */ t0b U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zxa(t0b t0bVar, Context context) {
        super(context);
        this.U = t0bVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        pza pzaVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        t0b t0bVar = this.U;
        pza[] pzaVarArr = t0bVar.b0;
        if (pzaVarArr[0] == this) {
            float f2 = translationX - f;
            da5 da5Var = t0bVar.W1;
            if (da5Var != null) {
                float f3 = t0bVar.X1 + f2;
                t0bVar.X1 = f3;
                int i = (int) f3;
                if (i != 0) {
                    t0bVar.X1 = f3 - i;
                    da5Var.h(i, 0);
                }
            }
        }
        if (t0bVar.Z0 && (pzaVar = pzaVarArr[0]) == this) {
            float abs = Math.abs(pzaVar.getTranslationX()) / pzaVarArr[0].getMeasuredWidth();
            t0bVar.m1(abs, pzaVarArr[1].y);
            if (t0bVar.q()) {
                byte b = t0bVar.o0;
                if (b == 2) {
                    t0bVar.f0 = 1.0f - abs;
                } else if (b == 1) {
                    t0bVar.f0 = abs;
                }
                t0bVar.P1(abs);
                float V = t0bVar.V(abs);
                t0bVar.g0 = V;
                t0bVar.i0.setVisibility((V == 0.0f || !t0bVar.q() || t0bVar.n0()) ? 4 : 0);
            } else {
                t0bVar.f0 = 0.0f;
            }
            t0bVar.L1(false);
        }
        t0bVar.C();
        bq3 bq3Var = t0bVar.G0;
        if (bq3Var != null) {
            bq3Var.setTranslationY(t0bVar.B1);
        }
    }
}
