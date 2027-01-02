// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wd5 extends nka {
    public float R0;
    public final /* synthetic */ int S0;
    public final /* synthetic */ zd5 T0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd5(zd5 zd5Var, Context context, int i) {
        super(context);
        this.T0 = zd5Var;
        this.S0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.R0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.R0 = f;
        zd5 zd5Var = this.T0;
        nka[] nkaVarArr = zd5Var.d;
        if (this.S0 != 4) {
            super.setAlpha((1.0f - nkaVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = nkaVarArr[4].getFullAlpha();
        if (zd5Var.c()) {
            float f2 = zd5Var.i0;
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

    @Override // nka
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            nka[] nkaVarArr = this.T0.d;
            if (i >= nkaVarArr.length) {
                return;
            }
            nka nkaVar = nkaVarArr[i];
            nkaVar.setAlpha(nkaVar.getAlpha());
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
