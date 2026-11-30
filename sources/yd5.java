// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yd5 extends xpa {
    public float N0;
    public final /* synthetic */ int O0;
    public final /* synthetic */ be5 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd5(be5 be5Var, Context context, int i) {
        super(context);
        this.P0 = be5Var;
        this.O0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.N0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.N0 = f;
        be5 be5Var = this.P0;
        xpa[] xpaVarArr = be5Var.d;
        if (this.O0 != 4) {
            super.setAlpha((1.0f - xpaVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = xpaVarArr[4].getFullAlpha();
        if (be5Var.c()) {
            float f2 = be5Var.f0;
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

    @Override // xpa
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            xpa[] xpaVarArr = this.P0.d;
            if (i >= xpaVarArr.length) {
                return;
            }
            xpa xpaVar = xpaVarArr[i];
            xpaVar.setAlpha(xpaVar.getAlpha());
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
