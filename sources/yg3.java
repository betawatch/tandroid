// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yg3 {
    public int a;
    public int b;
    public qnb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static yg3 b(xg3 xg3Var, ee7 ee7Var) {
        yg3 yg3Var = new yg3();
        yg3Var.a = ee7Var.a;
        yg3Var.b = ee7Var.m;
        String str = ee7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        qnb qnbVar = new qnb(spannableStringBuilder, 10.0f, hm.o());
        qnbVar.q(xg3Var);
        yg3Var.c = qnbVar;
        yg3Var.c.p(s67.A5(uw3.m(spannableStringBuilder, qnbVar.a.getFontMetricsInt(), false, null, 0), ee7Var.c, yg3Var.c.a.getFontMetricsInt(), false));
        yg3Var.c.n(26);
        int L = hm.L(9.32f);
        qnb qnbVar2 = yg3Var.c;
        yg3Var.g = L + ((int) qnbVar2.c);
        qnbVar2.h();
        int[] iArr = brb.r8;
        int i = iArr[ee7Var.m % iArr.length];
        yg3Var.f = i;
        yg3Var.e = true;
        yg3Var.d = brb.w0(null, i, false);
        return yg3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = brb.w0(null, this.f, false);
        }
        brb.z0.setColor(brb.p1(brb.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = hm.P;
        rectF.set(0.0f, 0.0f, this.g, hm.L(14.66f));
        canvas.drawRoundRect(rectF, hm.L(4.0f), hm.L(4.0f), brb.z0);
        this.c.c(hm.L(4.66f), hm.L(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
