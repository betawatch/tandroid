// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class w78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a88 b;
    public final /* synthetic */ vma c;

    public /* synthetic */ w78(a88 a88Var, vma vmaVar, byte b) {
        this.a = b;
        this.b = a88Var;
        this.c = vmaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vma vmaVar = this.c;
        a88 a88Var = this.b;
        switch (b) {
            case 0:
                a88Var.c = vmaVar;
                RectF rectF = a88Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    a88Var.h = rectF;
                }
                a88Var.c.a(rectF);
                v87 v87Var = a88Var.a;
                if (v87Var != null) {
                    v87Var.b0();
                    break;
                }
                break;
            default:
                if (vmaVar != null && a88Var.q == 0) {
                    a88Var.q = xke.b(a88Var.g);
                }
                byte b2 = 0;
                if (a88Var.H == (vmaVar != null)) {
                    if (vmaVar != a88Var.d) {
                        a88Var.d = vmaVar;
                        v87 v87Var2 = a88Var.a;
                        if (v87Var2 != null) {
                            v87Var2.b0();
                            break;
                        }
                    }
                } else {
                    a88Var.H = vmaVar != null;
                    ValueAnimator valueAnimator = a88Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        a88Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(a88Var.I, a88Var.H ? 1.0f : 0.0f);
                    a88Var.K = ofFloat;
                    ofFloat.addUpdateListener(new v78(a88Var, b2));
                    a88Var.K.addListener(new z78(a88Var, b2));
                    a88Var.K.setInterpolator(i63.h);
                    a88Var.K.start();
                    a88Var.d = vmaVar;
                    v87 v87Var3 = a88Var.a;
                    if (v87Var3 != null) {
                        v87Var3.b0();
                    }
                    if (a88Var.H) {
                        oy0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
