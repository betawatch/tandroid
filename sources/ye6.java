// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ye6 extends ReplacementSpan {
    public final int a;
    public View b;
    public final ve6 c;
    public final int d;
    public float e;
    public float f;
    public float h;
    public boolean n;
    public boolean r;

    public ye6(View view, int i, int i2, stb stbVar) {
        this.e = 1.0f;
        this.f = -1.0f;
        this.h = 1.0f;
        this.n = false;
        this.b = view;
        this.a = i;
        this.d = i2;
        ve6 ve6Var = new ve6(stbVar);
        this.c = ve6Var;
        ve6Var.j(4.0f);
    }

    public final void a(int i, int i2) {
        this.r = false;
        Integer valueOf = Integer.valueOf(i);
        ve6 ve6Var = this.c;
        ve6Var.o = valueOf;
        ve6Var.p = Integer.valueOf(i2);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        View view;
        boolean z = this.n;
        int i6 = this.a;
        if (z && (view = this.b) != null && view.getMeasuredWidth() > 0) {
            i6 = ((this.b.getMeasuredWidth() - this.b.getPaddingLeft()) - this.b.getPaddingRight()) - i6;
        }
        float f2 = this.f;
        ve6 ve6Var = this.c;
        if (f2 > 0.0f) {
            float f3 = (i3 + i5) / 2.0f;
            int i7 = (int) f;
            float f4 = f2 / 2.0f;
            ve6Var.setBounds(i7, (int) (f3 - f4), i6 + i7, (int) (f4 + f3));
        } else {
            int i8 = (int) f;
            float A = jg4.A(1.0f, this.e, ny6.x(2.0f, i5, i3) / 2.0f, i3);
            float f5 = this.d;
            ve6Var.setBounds(i8, (int) (A + f5), i6 + i8, (int) (((i5 - ol.M(2.0f)) - ((1.0f - this.e) * (ny6.x(2.0f, i5, i3) / 2.0f))) + f5));
        }
        if (this.r && paint != null) {
            int color = paint.getColor();
            ve6Var.f(xtb.p1(0.1f, color), xtb.p1(0.25f, color));
        }
        ve6Var.setAlpha((int) ((paint == null ? es7.d4 : paint.getAlpha()) * this.h));
        ve6Var.draw(canvas);
        View view2 = this.b;
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        View view;
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = (int) fontMetrics.ascent;
            fontMetricsInt.bottom = (int) fontMetrics.bottom;
            fontMetricsInt.descent = (int) fontMetrics.descent;
            fontMetricsInt.leading = (int) fontMetrics.leading;
            fontMetricsInt.top = (int) fontMetrics.top;
        }
        boolean z = this.r;
        ve6 ve6Var = this.c;
        if (z || (ve6Var.o == null && ve6Var.p == null)) {
            this.r = true;
            int color = paint.getColor();
            ve6Var.f(xtb.p1(0.1f, color), xtb.p1(0.25f, color));
        }
        boolean z2 = this.n;
        int i3 = this.a;
        return (!z2 || (view = this.b) == null || view.getMeasuredWidth() <= 0) ? i3 : ((this.b.getMeasuredWidth() - this.b.getPaddingLeft()) - this.b.getPaddingRight()) - i3;
    }

    public ye6(int i, View view) {
        this(view, i, ol.M(2.0f), null);
    }
}
