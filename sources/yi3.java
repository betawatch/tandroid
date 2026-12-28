// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yi3 {
    public int a;
    public int b;
    public qfe c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static yi3 b(xi3 xi3Var, ni7 ni7Var) {
        yi3 yi3Var = new yi3();
        yi3Var.a = ni7Var.a;
        yi3Var.b = ni7Var.m;
        String str = ni7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        qfe qfeVar = new qfe(spannableStringBuilder, 10.0f, nm.o());
        qfeVar.q(xi3Var);
        yi3Var.c = qfeVar;
        yi3Var.c.p(xa7.P5(nz3.m(spannableStringBuilder, qfeVar.a.getFontMetricsInt(), false, null, 0), ni7Var.c, yi3Var.c.a.getFontMetricsInt(), false));
        yi3Var.c.n(26);
        int M = nm.M(9.32f);
        qfe qfeVar2 = yi3Var.c;
        yi3Var.g = M + ((int) qfeVar2.c);
        qfeVar2.h();
        int[] iArr = aje.l8;
        int i = iArr[ni7Var.m % iArr.length];
        yi3Var.f = i;
        yi3Var.e = true;
        yi3Var.d = aje.v0(null, i, false);
        return yi3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = aje.v0(null, this.f, false);
        }
        aje.x0.setColor(aje.q1(aje.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, this.g, nm.M(14.66f));
        canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), aje.x0);
        this.c.c(nm.M(4.66f), nm.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
