// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vl3 {
    public int a;
    public int b;
    public vmd c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static vl3 b(ul3 ul3Var, cp7 cp7Var) {
        vl3 vl3Var = new vl3();
        vl3Var.a = cp7Var.a;
        vl3Var.b = cp7Var.m;
        String str = cp7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        vmd vmdVar = new vmd(spannableStringBuilder, 10.0f, an.o());
        vmdVar.q(ul3Var);
        vl3Var.c = vmdVar;
        vl3Var.c.p(hh7.O5(o24.m(spannableStringBuilder, vmdVar.a.getFontMetricsInt(), false, null, 0), cp7Var.c, vl3Var.c.a.getFontMetricsInt(), false));
        vl3Var.c.n(26);
        int M = an.M(9.32f);
        vmd vmdVar2 = vl3Var.c;
        vl3Var.g = M + ((int) vmdVar2.c);
        vmdVar2.h();
        int[] iArr = fqd.l8;
        int i = iArr[cp7Var.m % iArr.length];
        vl3Var.f = i;
        vl3Var.e = true;
        vl3Var.d = fqd.v0(null, i, false);
        return vl3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = fqd.v0(null, this.f, false);
        }
        fqd.x0.setColor(fqd.q1(fqd.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, this.g, an.M(14.66f));
        canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), fqd.x0);
        this.c.c(an.M(4.66f), an.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
