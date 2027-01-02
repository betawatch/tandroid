// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class w08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a18 b;
    public final /* synthetic */ wba c;

    public /* synthetic */ w08(a18 a18Var, wba wbaVar, byte b) {
        this.a = b;
        this.b = a18Var;
        this.c = wbaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wba wbaVar = this.c;
        a18 a18Var = this.b;
        switch (b) {
            case 0:
                a18Var.c = wbaVar;
                RectF rectF = a18Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    a18Var.h = rectF;
                }
                a18Var.c.a(rectF);
                i88 i88Var = a18Var.a;
                if (i88Var != null) {
                    i88Var.O();
                    break;
                }
                break;
            default:
                if (wbaVar != null && a18Var.q == 0) {
                    a18Var.q = due.b(a18Var.g);
                }
                byte b2 = 0;
                if (a18Var.H == (wbaVar != null)) {
                    if (wbaVar != a18Var.d) {
                        a18Var.d = wbaVar;
                        i88 i88Var2 = a18Var.a;
                        if (i88Var2 != null) {
                            i88Var2.O();
                            break;
                        }
                    }
                } else {
                    a18Var.H = wbaVar != null;
                    ValueAnimator valueAnimator = a18Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        a18Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(a18Var.I, a18Var.H ? 1.0f : 0.0f);
                    a18Var.K = ofFloat;
                    ofFloat.addUpdateListener(new v08(a18Var, b2));
                    a18Var.K.addListener(new z08(a18Var, b2));
                    a18Var.K.setInterpolator(q33.h);
                    a18Var.K.start();
                    a18Var.d = wbaVar;
                    i88 i88Var3 = a18Var.a;
                    if (i88Var3 != null) {
                        i88Var3.O();
                    }
                    if (a18Var.H) {
                        yx0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
