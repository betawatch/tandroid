// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zk3 {
    public int a;
    public int b;
    public y2c c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static zk3 b(yk3 yk3Var, ko7 ko7Var) {
        zk3 zk3Var = new zk3();
        zk3Var.a = ko7Var.a;
        zk3Var.b = ko7Var.m;
        String str = ko7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        y2c y2cVar = new y2c(spannableStringBuilder, 10.0f, cm.o());
        y2cVar.q(yk3Var);
        zk3Var.c = y2cVar;
        zk3Var.c.p(ug7.H5(m14.m(spannableStringBuilder, y2cVar.a.getFontMetricsInt(), false, null, 0), ko7Var.c, zk3Var.c.a.getFontMetricsInt(), false));
        zk3Var.c.n(26);
        int M = cm.M(9.32f);
        y2c y2cVar2 = zk3Var.c;
        zk3Var.g = M + ((int) y2cVar2.c);
        y2cVar2.h();
        int[] iArr = j6c.l8;
        int i = iArr[ko7Var.m % iArr.length];
        zk3Var.f = i;
        zk3Var.e = true;
        zk3Var.d = j6c.v0(null, i, false);
        return zk3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = j6c.v0(null, this.f, false);
        }
        j6c.x0.setColor(j6c.p1(j6c.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = cm.P;
        rectF.set(0.0f, 0.0f, this.g, cm.M(14.66f));
        canvas.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), j6c.x0);
        this.c.c(cm.M(4.66f), cm.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
