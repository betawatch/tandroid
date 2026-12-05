// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zf5 extends gta {
    public float O0;
    public final /* synthetic */ int P0;
    public final /* synthetic */ cg5 Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf5(cg5 cg5Var, Context context, int i) {
        super(context);
        this.Q0 = cg5Var;
        this.P0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.O0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.O0 = f;
        cg5 cg5Var = this.Q0;
        gta[] gtaVarArr = cg5Var.d;
        if (this.P0 != 4) {
            super.setAlpha((1.0f - gtaVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = gtaVarArr[4].getFullAlpha();
        if (cg5Var.c()) {
            float f2 = cg5Var.f0;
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

    @Override // gta
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            gta[] gtaVarArr = this.Q0.d;
            if (i >= gtaVarArr.length) {
                return;
            }
            gta gtaVar = gtaVarArr[i];
            gtaVar.setAlpha(gtaVar.getAlpha());
            i++;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (this.P0 == 4 && getFullAlpha() > 0.0f) {
            f = 0.0f;
        }
        super.setTranslationY(f);
    }
}
