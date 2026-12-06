// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class w38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a48 b;
    public final /* synthetic */ zja c;

    public /* synthetic */ w38(a48 a48Var, zja zjaVar, byte b) {
        this.a = b;
        this.b = a48Var;
        this.c = zjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zja zjaVar = this.c;
        a48 a48Var = this.b;
        switch (b) {
            case 0:
                a48Var.c = zjaVar;
                RectF rectF = a48Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    a48Var.h = rectF;
                }
                a48Var.c.a(rectF);
                cp8 cp8Var = a48Var.a;
                if (cp8Var != null) {
                    cp8Var.Y();
                    break;
                }
                break;
            default:
                if (zjaVar != null && a48Var.q == 0) {
                    a48Var.q = qub.b(a48Var.g);
                }
                byte b2 = 0;
                if (a48Var.H == (zjaVar != null)) {
                    if (zjaVar != a48Var.d) {
                        a48Var.d = zjaVar;
                        cp8 cp8Var2 = a48Var.a;
                        if (cp8Var2 != null) {
                            cp8Var2.Y();
                            break;
                        }
                    }
                } else {
                    a48Var.H = zjaVar != null;
                    ValueAnimator valueAnimator = a48Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        a48Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(a48Var.I, a48Var.H ? 1.0f : 0.0f);
                    a48Var.K = ofFloat;
                    ofFloat.addUpdateListener(new v38(a48Var, b2));
                    a48Var.K.addListener(new z38(a48Var, b2));
                    a48Var.K.setInterpolator(n63.h);
                    a48Var.K.start();
                    a48Var.d = zjaVar;
                    cp8 cp8Var3 = a48Var.a;
                    if (cp8Var3 != null) {
                        cp8Var3.Y();
                    }
                    if (a48Var.H) {
                        by0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
