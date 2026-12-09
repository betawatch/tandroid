// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ys9 extends MetricAffectingSpan {
    public final bt9 a;
    public final int b;
    public final boolean c;
    public boolean d;
    public int e;

    public ys9(bt9 bt9Var, int i, boolean z) {
        this.a = bt9Var;
        this.b = i;
        this.c = z;
    }

    public final void a(TextPaint textPaint) {
        Typeface q1;
        int M;
        int w0;
        int i = this.b;
        int i2 = i & 15;
        if (i2 == 8) {
            q1 = Typeface.MONOSPACE;
        } else if (i2 == 11) {
            q1 = bm.o();
        } else if (i2 >= 1 && i2 <= 6) {
            q1 = TLObject.hasFlag(i, 32) ? bm.q1("fonts/rmediumitalic.ttf") : bm.o();
        } else if (TLObject.hasFlag(i, 256)) {
            q1 = Typeface.MONOSPACE;
        } else {
            boolean hasFlag = TLObject.hasFlag(i, 16);
            boolean z = TLObject.hasFlag(i, 32) || i2 == 12;
            q1 = hasFlag ? z ? bm.q1("fonts/rmediumitalic.ttf") : bm.o() : z ? bm.q1("fonts/ritalic.ttf") : null;
        }
        if (q1 != null) {
            textPaint.setTypeface(q1);
        }
        int i3 = bna.R0;
        if (i2 != 14 || !this.d) {
            switch (i2) {
                case 1:
                    M = bm.M(i3 + 4);
                    break;
                case 2:
                    M = bm.M(i3 + 2);
                    break;
                case 3:
                    M = bm.M(i3 + 1);
                    break;
                case 4:
                case 5:
                case 6:
                    M = bm.M(i3);
                    break;
                case 7:
                case 13:
                    M = bm.M(i3 - 2);
                    break;
                case 8:
                    int i4 = i3 - 2;
                    M = bm.M(Math.max(Math.min(10, i4), i4 - this.e));
                    break;
                case 9:
                case 11:
                case 12:
                    M = bm.M(i3 - 2);
                    break;
                case 10:
                    M = bm.M(i3 - 2);
                    break;
                case 14:
                    M = bm.M(Math.max(8, i3 - 2));
                    break;
                case 15:
                    M = bm.M(i3 - 2);
                    break;
                default:
                    M = bm.M(i3);
                    break;
            }
        } else {
            M = bm.M(i3);
        }
        if (TLObject.hasFlag(i, 6144)) {
            M -= bm.M(4.0f);
        }
        textPaint.setTextSize(M);
        if (!this.c) {
            textPaint.setFlags(TLObject.setFlag(TLObject.setFlag(textPaint.getFlags(), 8, TLObject.hasFlag(i, 64)), 16, TLObject.hasFlag(i, 128)));
            if (i2 != 8) {
                bt9 bt9Var = this.a;
                if (i2 == 11) {
                    w0 = nwb.w0(bt9Var.D() ? nwb.Tb : nwb.Nd, bt9Var.D);
                } else if (i2 == 10) {
                    w0 = nwb.r1(0.5f, nwb.w0(bt9Var.D() ? nwb.Wc : nwb.Vc, bt9Var.D));
                } else {
                    w0 = nwb.w0(bt9Var.D() ? nwb.Wc : nwb.Vc, bt9Var.D);
                }
                textPaint.setColor(w0);
            }
        }
        if (TLObject.hasFlag(i, TLObject.FLAG_12)) {
            textPaint.baselineShift -= bm.M(6.0f);
        } else if (TLObject.hasFlag(i, 2048)) {
            textPaint.baselineShift = bm.M(2.0f) + textPaint.baselineShift;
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
