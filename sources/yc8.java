// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cd8 b;
    public final /* synthetic */ kua c;

    public /* synthetic */ yc8(cd8 cd8Var, kua kuaVar, byte b) {
        this.a = b;
        this.b = cd8Var;
        this.c = kuaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kua kuaVar = this.c;
        cd8 cd8Var = this.b;
        switch (b) {
            case 0:
                cd8Var.c = kuaVar;
                RectF rectF = cd8Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    cd8Var.h = rectF;
                }
                cd8Var.c.a(rectF);
                d79 d79Var = cd8Var.a;
                if (d79Var != null) {
                    d79Var.n2();
                    break;
                }
                break;
            default:
                if (kuaVar != null && cd8Var.q == 0) {
                    cd8Var.q = epd.b(cd8Var.g);
                }
                byte b2 = 0;
                if (cd8Var.H == (kuaVar != null)) {
                    if (kuaVar != cd8Var.d) {
                        cd8Var.d = kuaVar;
                        d79 d79Var2 = cd8Var.a;
                        if (d79Var2 != null) {
                            d79Var2.n2();
                            break;
                        }
                    }
                } else {
                    cd8Var.H = kuaVar != null;
                    ValueAnimator valueAnimator = cd8Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        cd8Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(cd8Var.I, cd8Var.H ? 1.0f : 0.0f);
                    cd8Var.K = ofFloat;
                    ofFloat.addUpdateListener(new xc8(cd8Var, b2));
                    cd8Var.K.addListener(new bd8(cd8Var, b2));
                    cd8Var.K.setInterpolator(c93.h);
                    cd8Var.K.start();
                    cd8Var.d = kuaVar;
                    d79 d79Var3 = cd8Var.a;
                    if (d79Var3 != null) {
                        d79Var3.n2();
                    }
                    if (cd8Var.H) {
                        oz0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
