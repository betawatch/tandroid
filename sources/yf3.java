// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yf3 {
    public int a;
    public int b;
    public enb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static yf3 b(xf3 xf3Var, id7 id7Var) {
        yf3 yf3Var = new yf3();
        yf3Var.a = id7Var.a;
        yf3Var.b = id7Var.m;
        String str = id7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        enb enbVar = new enb(spannableStringBuilder, 10.0f, gl.o());
        enbVar.q(xf3Var);
        yf3Var.c = enbVar;
        yf3Var.c.p(y57.A5(yv3.m(spannableStringBuilder, enbVar.a.getFontMetricsInt(), false, null, 0), id7Var.c, yf3Var.c.a.getFontMetricsInt(), false));
        yf3Var.c.n(26);
        int M = gl.M(9.32f);
        enb enbVar2 = yf3Var.c;
        yf3Var.g = M + ((int) enbVar2.c);
        enbVar2.h();
        int[] iArr = pqb.r8;
        int i = iArr[id7Var.m % iArr.length];
        yf3Var.f = i;
        yf3Var.e = true;
        yf3Var.d = pqb.w0(null, i, false);
        return yf3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = pqb.w0(null, this.f, false);
        }
        pqb.z0.setColor(pqb.p1(pqb.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, this.g, gl.M(14.66f));
        canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), pqb.z0);
        this.c.c(gl.M(4.66f), gl.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
