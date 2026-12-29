// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zi3 {
    public int a;
    public int b;
    public mie c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static zi3 b(yi3 yi3Var, sj7 sj7Var) {
        zi3 zi3Var = new zi3();
        zi3Var.a = sj7Var.a;
        zi3Var.b = sj7Var.m;
        String str = sj7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        mie mieVar = new mie(spannableStringBuilder, 10.0f, nm.o());
        mieVar.q(yi3Var);
        zi3Var.c = mieVar;
        zi3Var.c.p(dc7.Q5(oz3.m(spannableStringBuilder, mieVar.a.getFontMetricsInt(), false, null, 0), sj7Var.c, zi3Var.c.a.getFontMetricsInt(), false));
        zi3Var.c.n(26);
        int M = nm.M(9.32f);
        mie mieVar2 = zi3Var.c;
        zi3Var.g = M + ((int) mieVar2.c);
        mieVar2.h();
        int[] iArr = yle.l8;
        int i = iArr[sj7Var.m % iArr.length];
        zi3Var.f = i;
        zi3Var.e = true;
        zi3Var.d = yle.v0(null, i, false);
        return zi3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = yle.v0(null, this.f, false);
        }
        yle.x0.setColor(yle.q1(yle.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, this.g, nm.M(14.66f));
        canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), yle.x0);
        this.c.c(nm.M(4.66f), nm.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
