// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wl3 {
    public int a;
    public int b;
    public eod c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static wl3 b(vl3 vl3Var, qp7 qp7Var) {
        wl3 wl3Var = new wl3();
        wl3Var.a = qp7Var.a;
        wl3Var.b = qp7Var.m;
        String str = qp7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        eod eodVar = new eod(spannableStringBuilder, 10.0f, an.o());
        eodVar.q(vl3Var);
        wl3Var.c = eodVar;
        wl3Var.c.p(vh7.O5(p24.m(spannableStringBuilder, eodVar.a.getFontMetricsInt(), false, null, 0), qp7Var.c, wl3Var.c.a.getFontMetricsInt(), false));
        wl3Var.c.n(26);
        int M = an.M(9.32f);
        eod eodVar2 = wl3Var.c;
        wl3Var.g = M + ((int) eodVar2.c);
        eodVar2.h();
        int[] iArr = ord.l8;
        int i = iArr[qp7Var.m % iArr.length];
        wl3Var.f = i;
        wl3Var.e = true;
        wl3Var.d = ord.v0(null, i, false);
        return wl3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = ord.v0(null, this.f, false);
        }
        ord.x0.setColor(ord.q1(ord.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, this.g, an.M(14.66f));
        canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), ord.x0);
        this.c.c(an.M(4.66f), an.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
