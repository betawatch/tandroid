// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yh3 {
    public int a;
    public int b;
    public ysb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static yh3 b(xh3 xh3Var, qh7 qh7Var) {
        yh3 yh3Var = new yh3();
        yh3Var.a = qh7Var.a;
        yh3Var.b = qh7Var.m;
        String str = qh7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        ysb ysbVar = new ysb(spannableStringBuilder, 10.0f, am.o());
        ysbVar.q(xh3Var);
        yh3Var.c = ysbVar;
        yh3Var.c.p(ca7.D5(ay3.m(spannableStringBuilder, ysbVar.a.getFontMetricsInt(), false, null, 0), qh7Var.c, yh3Var.c.a.getFontMetricsInt(), false));
        yh3Var.c.n(26);
        int M = am.M(9.32f);
        ysb ysbVar2 = yh3Var.c;
        yh3Var.g = M + ((int) ysbVar2.c);
        ysbVar2.h();
        int[] iArr = jwb.r8;
        int i = iArr[qh7Var.m % iArr.length];
        yh3Var.f = i;
        yh3Var.e = true;
        yh3Var.d = jwb.x0(null, i, false);
        return yh3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = jwb.x0(null, this.f, false);
        }
        jwb.z0.setColor(jwb.r1(jwb.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = am.P;
        rectF.set(0.0f, 0.0f, this.g, am.M(14.66f));
        canvas.drawRoundRect(rectF, am.M(4.0f), am.M(4.0f), jwb.z0);
        this.c.c(am.M(4.66f), am.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
