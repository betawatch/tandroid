// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xk8 extends a89 {
    public final j45 i3;
    public long j3;
    public final /* synthetic */ el8 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk8(el8 el8Var, Context context) {
        super(context, null);
        this.k3 = el8Var;
        this.i3 = new j45(8);
    }

    @Override // a89
    public final boolean L0(float f) {
        return f >= ((float) (this.k3.x1 + pm.m));
    }

    @Override // a89, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        el8 el8Var = this.k3;
        if (el8Var.E1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.j3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.j3 = elapsedRealtime;
            el8Var.C1 = tm6.f(abs, el8Var.D1, 1800.0f, el8Var.C1);
            while (true) {
                f = el8Var.C1;
                float f2 = el8Var.D1 * 2.0f;
                if (f < f2) {
                    break;
                } else {
                    el8Var.C1 = f - f2;
                }
            }
            el8Var.B1.setTranslate(f, 0.0f);
            el8Var.A1.setLocalMatrix(el8Var.B1);
            n1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - pm.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        j45 j45Var = this.i3;
        j45Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        j45Var.b(eve.u0(eve.c5, this.r2));
        j45Var.draw(canvas);
    }
}
