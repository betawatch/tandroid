// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class yp9 extends MetricAffectingSpan {
    public final bq9 a;
    public final int b;
    public final boolean c;
    public boolean d;
    public int e;

    public yp9(bq9 bq9Var, int i, boolean z) {
        this.a = bq9Var;
        this.b = i;
        this.c = z;
    }

    public final void a(TextPaint textPaint) {
        Typeface o1;
        int M;
        int v0;
        int i = this.b;
        int i2 = i & 15;
        if (i2 == 8) {
            o1 = Typeface.MONOSPACE;
        } else if (i2 == 11) {
            o1 = gl.o();
        } else if (i2 >= 1 && i2 <= 6) {
            o1 = TLObject.hasFlag(i, 32) ? gl.o1("fonts/rmediumitalic.ttf") : gl.o();
        } else if (TLObject.hasFlag(i, 256)) {
            o1 = Typeface.MONOSPACE;
        } else {
            boolean hasFlag = TLObject.hasFlag(i, 16);
            boolean z = TLObject.hasFlag(i, 32) || i2 == 12;
            o1 = hasFlag ? z ? gl.o1("fonts/rmediumitalic.ttf") : gl.o() : z ? gl.o1("fonts/ritalic.ttf") : null;
        }
        if (o1 != null) {
            textPaint.setTypeface(o1);
        }
        int i3 = wja.S0;
        if (i2 != 14 || !this.d) {
            switch (i2) {
                case 1:
                    M = gl.M(i3 + 4);
                    break;
                case 2:
                    M = gl.M(i3 + 2);
                    break;
                case 3:
                    M = gl.M(i3 + 1);
                    break;
                case 4:
                case 5:
                case 6:
                    M = gl.M(i3);
                    break;
                case 7:
                case 13:
                    M = gl.M(i3 - 2);
                    break;
                case 8:
                    int i4 = i3 - 2;
                    M = gl.M(Math.max(Math.min(10, i4), i4 - this.e));
                    break;
                case 9:
                case 11:
                case 12:
                    M = gl.M(i3 - 2);
                    break;
                case 10:
                    M = gl.M(i3 - 2);
                    break;
                case 14:
                    M = gl.M(Math.max(8, i3 - 2));
                    break;
                case 15:
                    M = gl.M(i3 - 2);
                    break;
                default:
                    M = gl.M(i3);
                    break;
            }
        } else {
            M = gl.M(i3);
        }
        if (TLObject.hasFlag(i, 6144)) {
            M -= gl.M(4.0f);
        }
        textPaint.setTextSize(M);
        if (!this.c) {
            textPaint.setFlags(TLObject.setFlag(TLObject.setFlag(textPaint.getFlags(), 8, TLObject.hasFlag(i, 64)), 16, TLObject.hasFlag(i, 128)));
            if (i2 != 8) {
                bq9 bq9Var = this.a;
                if (i2 == 11) {
                    v0 = etb.v0(bq9Var.D() ? etb.Tb : etb.Nd, bq9Var.D);
                } else if (i2 == 10) {
                    v0 = etb.p1(0.5f, etb.v0(bq9Var.D() ? etb.Wc : etb.Vc, bq9Var.D));
                } else {
                    v0 = etb.v0(bq9Var.D() ? etb.Wc : etb.Vc, bq9Var.D);
                }
                textPaint.setColor(v0);
            }
        }
        if (TLObject.hasFlag(i, TLObject.FLAG_12)) {
            textPaint.baselineShift -= gl.M(6.0f);
        } else if (TLObject.hasFlag(i, 2048)) {
            textPaint.baselineShift = gl.M(2.0f) + textPaint.baselineShift;
        }
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        a(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        a(textPaint);
    }
}
