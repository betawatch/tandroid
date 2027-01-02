// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ReplacementSpan;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zj9 extends ReplacementSpan {
    public final xj9 a;
    public final yrc b;
    public final RectF c = new RectF();
    public float d;
    public boolean e;
    public int f;
    public View h;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zj9(al9 al9Var, int i, yrc yrcVar, Boolean bool) {
        boolean z;
        boolean z2;
        this.b = yrcVar;
        qrc qrcVar = yrcVar.text;
        if (qrcVar instanceof asc) {
            asc ascVar = (asc) qrcVar;
            if (!ascVar.texts.isEmpty()) {
                boolean z3 = ascVar.texts.get(0) instanceof bsc;
                z2 = b50.g(1, ascVar.texts) instanceof bsc;
                z = z3;
                orc orcVar = yrcVar.style;
                boolean z4 = orcVar == null && orcVar.link;
                SpannableStringBuilder l = al9Var.l(yrcVar.text, !z4 ? al9.Q(512, 0) : al9.Q(16, 13));
                bxb bxbVar = yrcVar.type;
                xj9 xj9Var = new xj9(al9Var, i, l, null, bxbVar, yrcVar.style, bxbVar instanceof fxb, z, z2, z4, true, bool, new vf9(this, (byte) 5));
                this.a = xj9Var;
                xj9Var.e = xj9Var.h();
            }
        }
        z = false;
        z2 = false;
        orc orcVar2 = yrcVar.style;
        if (orcVar2 == null) {
        }
        SpannableStringBuilder l2 = al9Var.l(yrcVar.text, !z4 ? al9.Q(512, 0) : al9.Q(16, 13));
        bxb bxbVar2 = yrcVar.type;
        xj9 xj9Var2 = new xj9(al9Var, i, l2, null, bxbVar2, yrcVar.style, bxbVar2 instanceof fxb, z, z2, z4, true, bool, new vf9(this, (byte) 5));
        this.a = xj9Var2;
        xj9Var2.e = xj9Var2.h();
    }

    public final void a(View view) {
        this.h = view;
        this.a.a.k(view);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float f2;
        xj9 xj9Var = this.a;
        int i6 = xj9Var.a.s;
        int i7 = (i6 <= 0 || this.f <= 0) ? 0 : 1;
        if (i7 == 0 && i6 > 0 && (charSequence instanceof Spanned)) {
            xk9[] xk9VarArr = (xk9[]) ((Spanned) charSequence).getSpans(i, i2, xk9.class);
            int length = xk9VarArr.length;
            int i8 = 0;
            while (true) {
                if (i8 >= length) {
                    break;
                }
                if ((xk9VarArr[i8].b & 15) == 14) {
                    i7 = 1;
                    break;
                }
                i8++;
            }
        }
        if (i7 != 0) {
            f2 = (i3 + i5) / 2.0f;
        } else {
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            f2 = ((fontMetricsInt.ascent + fontMetricsInt.descent) / 2.0f) + i4;
        }
        canvas.save();
        int round = Math.round(f + (xj9Var.s ? 0 : pm.M(1.0f)));
        int ceil = (int) Math.ceil((f2 - (xj9Var.c() / 2.0f)) + (i7 ^ 1));
        float f3 = round;
        float f4 = ceil;
        this.c.set(f3, f4, round + xj9Var.e, xj9Var.c() + ceil);
        canvas.translate(f3, f4);
        xj9Var.a(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z = this.e && fontMetricsInt != null;
        if (z) {
            i3 = fontMetricsInt.top;
            i4 = fontMetricsInt.ascent;
            i5 = fontMetricsInt.descent;
            i6 = fontMetricsInt.bottom;
            i7 = fontMetricsInt.leading;
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        int M = pm.M(8.0f);
        int M2 = pm.M(10.0f);
        xj9 xj9Var = this.a;
        if (fontMetricsInt != null && xj9Var.s) {
            float f = this.d;
            int i8 = (int) (((-M2) - M) * f);
            fontMetricsInt.top = i8;
            int i9 = (int) ((M2 - M) * f);
            fontMetricsInt.bottom = i9;
            fontMetricsInt.ascent = i8;
            fontMetricsInt.descent = i9;
            fontMetricsInt.leading = 0;
        }
        if (z) {
            fontMetricsInt.top = i3;
            fontMetricsInt.ascent = i4;
            fontMetricsInt.descent = i5;
            fontMetricsInt.bottom = i6;
            fontMetricsInt.leading = i7;
            int i10 = this.f;
            int i11 = i5 - i4;
            if (i10 > i11) {
                int i12 = i10 - i11;
                int i13 = (i12 + 1) / 2;
                int i14 = i4 - i13;
                fontMetricsInt.ascent = i14;
                fontMetricsInt.descent = i5 + (i12 - i13);
                fontMetricsInt.top = Math.min(i3, i14);
                fontMetricsInt.bottom = Math.max(fontMetricsInt.bottom, fontMetricsInt.descent);
            }
        }
        return xj9Var.e + (xj9Var.s ? 0 : pm.M(1.0f) << 1);
    }
}
