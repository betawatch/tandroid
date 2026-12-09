// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zh3 {
    public int a;
    public int b;
    public dtb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static zh3 b(yh3 yh3Var, di7 di7Var) {
        zh3 zh3Var = new zh3();
        zh3Var.a = di7Var.a;
        zh3Var.b = di7Var.m;
        String str = di7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        dtb dtbVar = new dtb(spannableStringBuilder, 10.0f, bm.o());
        dtbVar.q(yh3Var);
        zh3Var.c = dtbVar;
        zh3Var.c.p(pa7.C5(dy3.m(spannableStringBuilder, dtbVar.a.getFontMetricsInt(), false, null, 0), di7Var.c, zh3Var.c.a.getFontMetricsInt(), false));
        zh3Var.c.n(26);
        int M = bm.M(9.32f);
        dtb dtbVar2 = zh3Var.c;
        zh3Var.g = M + ((int) dtbVar2.c);
        dtbVar2.h();
        int[] iArr = nwb.r8;
        int i = iArr[di7Var.m % iArr.length];
        zh3Var.f = i;
        zh3Var.e = true;
        zh3Var.d = nwb.x0(null, i, false);
        return zh3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = nwb.x0(null, this.f, false);
        }
        nwb.z0.setColor(nwb.r1(nwb.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, this.g, bm.M(14.66f));
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), nwb.z0);
        this.c.c(bm.M(4.66f), bm.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
