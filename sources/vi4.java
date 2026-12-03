// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vi4 {
    public int a;
    public CharSequence b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final /* synthetic */ zi4 h;

    public vi4(zi4 zi4Var, int i, CharSequence charSequence, boolean z) {
        this.h = zi4Var;
        this.a = i;
        this.b = charSequence;
        this.g = z;
    }

    public final int a(boolean z) {
        int i;
        int i2;
        CharSequence charSequence = this.b;
        zi4 zi4Var = this.h;
        int ceil = (int) Math.ceil(ek5.h(charSequence, zi4Var.b));
        this.c = ceil;
        int i3 = 0;
        if (z) {
            i = zi4Var.K.u(this.a);
            if (i < 0) {
                i = 0;
            }
            if (z) {
                this.d = i;
            }
        } else {
            i = this.d;
        }
        if (i > 0) {
            i2 = ol.M(-2.0f) + ol.M(10.0f) + Math.max(ol.M(7.333f), (int) Math.ceil(zi4Var.c.measureText(String.format("%d", Integer.valueOf(i)))));
        } else {
            if (!this.e && zi4Var.n) {
                i3 = ol.M(12.333f);
            }
            i2 = i3;
        }
        return Math.max(ol.M(16.0f), ceil + i2);
    }

    public final void b(String str) {
        TextPaint textPaint = this.h.b;
        if (TextUtils.equals(this.b, str)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        this.b = spannableStringBuilder;
        CharSequence m = sx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.b = m;
        this.b = s87.B5(m, null, textPaint.getFontMetricsInt(), false);
        this.g = false;
    }
}
