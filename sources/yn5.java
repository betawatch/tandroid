// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yn5 extends j4b {
    public float R0;
    public final /* synthetic */ int S0;
    public final /* synthetic */ bo5 T0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn5(bo5 bo5Var, Context context, int i) {
        super(context);
        this.T0 = bo5Var;
        this.S0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.R0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.R0 = f;
        bo5 bo5Var = this.T0;
        j4b[] j4bVarArr = bo5Var.d;
        if (this.S0 != 4) {
            super.setAlpha((1.0f - j4bVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = j4bVarArr[4].getFullAlpha();
        if (bo5Var.c()) {
            float f2 = bo5Var.i0;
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

    @Override // j4b
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            j4b[] j4bVarArr = this.T0.d;
            if (i >= j4bVarArr.length) {
                return;
            }
            j4b j4bVar = j4bVarArr[i];
            j4bVar.setAlpha(j4bVar.getAlpha());
            i++;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (this.S0 == 4 && getFullAlpha() > 0.0f) {
            f = 0.0f;
        }
        super.setTranslationY(f);
    }
}
