// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xe5 extends dra {
    public float N0;
    public final /* synthetic */ int O0;
    public final /* synthetic */ af5 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe5(af5 af5Var, Context context, int i) {
        super(context);
        this.P0 = af5Var;
        this.O0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.N0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.N0 = f;
        af5 af5Var = this.P0;
        dra[] draVarArr = af5Var.d;
        if (this.O0 != 4) {
            super.setAlpha((1.0f - draVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = draVarArr[4].getFullAlpha();
        if (af5Var.c()) {
            float f2 = af5Var.f0;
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

    @Override // dra
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            dra[] draVarArr = this.P0.d;
            if (i >= draVarArr.length) {
                return;
            }
            dra draVar = draVarArr[i];
            draVar.setAlpha(draVar.getAlpha());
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
