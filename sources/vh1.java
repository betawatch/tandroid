// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class vh1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public final /* synthetic */ kr7 c;

    public /* synthetic */ vh1(kr7 kr7Var, byte b) {
        this.a = b;
        this.c = kr7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kr7 kr7Var = this.c;
        switch (b) {
            case 0:
                ki1 ki1Var = (ki1) kr7Var;
                ki1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki1Var.n0.invalidate();
                if (!this.b && ki1Var.o0 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 1:
                r88 r88Var = (r88) kr7Var;
                r88Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r88Var.Y.invalidate();
                if (!this.b && r88Var.Z > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 2:
                vgb vgbVar = (vgb) kr7Var;
                vgbVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fgb fgbVar = vgbVar.E2;
                if (fgbVar != null) {
                    fgbVar.invalidate();
                }
                if (!this.b && vgbVar.F2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            default:
                uvb uvbVar = (uvb) kr7Var;
                uvbVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uvbVar.j2.invalidate();
                if (!this.b && uvbVar.k2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
        }
    }
}
