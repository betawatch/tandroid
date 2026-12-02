// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class we5 extends era {
    public float N0;
    public final /* synthetic */ int O0;
    public final /* synthetic */ ze5 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we5(ze5 ze5Var, Context context, int i) {
        super(context);
        this.P0 = ze5Var;
        this.O0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.N0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.N0 = f;
        ze5 ze5Var = this.P0;
        era[] eraVarArr = ze5Var.d;
        if (this.O0 != 4) {
            super.setAlpha((1.0f - eraVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = eraVarArr[4].getFullAlpha();
        if (ze5Var.c()) {
            float f2 = ze5Var.f0;
            if (f2 > 0.0f) {
                super.setAlpha(1.0f - f2);
                return;
            }
        }
        if (fullAlpha > 0.0f) {
            super.setAlpha(Math.max(f, fullAlpha));
        } else {
            super.setAlpha(f);
        }
    }

    @Override // era
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            era[] eraVarArr = this.P0.d;
            if (i >= eraVarArr.length) {
                return;
            }
            era eraVar = eraVarArr[i];
            eraVar.setAlpha(eraVar.getAlpha());
            i++;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (this.O0 == 4 && getFullAlpha() > 0.0f) {
            f = 0.0f;
        }
        super.setTranslationY(f);
    }
}
