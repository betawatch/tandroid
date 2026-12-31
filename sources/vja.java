// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vja extends wka {
    public final /* synthetic */ tla U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vja(tla tlaVar, Context context) {
        super(context);
        this.U = tlaVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        wka wkaVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        tla tlaVar = this.U;
        wka[] wkaVarArr = tlaVar.b0;
        if (wkaVarArr[0] == this) {
            float f2 = translationX - f;
            j35 j35Var = tlaVar.W1;
            if (j35Var != null) {
                float f3 = tlaVar.X1 + f2;
                tlaVar.X1 = f3;
                int i = (int) f3;
                if (i != 0) {
                    tlaVar.X1 = f3 - i;
                    j35Var.h(i, 0);
                }
            }
        }
        if (tlaVar.Z0 && (wkaVar = wkaVarArr[0]) == this) {
            float abs = Math.abs(wkaVar.getTranslationX()) / wkaVarArr[0].getMeasuredWidth();
            tlaVar.n1(abs, wkaVarArr[1].y);
            if (tlaVar.q()) {
                byte b = tlaVar.o0;
                if (b == 2) {
                    tlaVar.f0 = 1.0f - abs;
                } else if (b == 1) {
                    tlaVar.f0 = abs;
                }
                tlaVar.Q1(abs);
                float W = tlaVar.W(abs);
                tlaVar.g0 = W;
                tlaVar.i0.setVisibility((W == 0.0f || !tlaVar.q() || tlaVar.o0()) ? 4 : 0);
            } else {
                tlaVar.f0 = 0.0f;
            }
            tlaVar.M1(false);
        }
        tlaVar.C();
        ml3 ml3Var = tlaVar.G0;
        if (ml3Var != null) {
            ml3Var.setTranslationY(tlaVar.B1);
        }
    }
}
