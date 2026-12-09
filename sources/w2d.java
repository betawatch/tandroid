// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class w2d extends ReplacementSpan {
    public final String a;
    public final String b;
    public final boolean c;
    public float d;
    public int e;
    public int f;
    public y2d h;
    public y2d n;
    public final /* synthetic */ z2d r;

    public w2d(z2d z2dVar, String str, boolean z, boolean z2) {
        this.r = z2dVar;
        this.a = str;
        this.b = z ? z2dVar.Q : "";
        this.c = z2;
    }

    public final int a() {
        return Math.round((z2d.T.getInterpolation(this.r.J) * (this.f - r0)) + this.e);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Canvas canvas2;
        Paint paint2;
        int i6;
        float textSize = paint.getTextSize();
        if (this.c) {
            paint.setTextSize((28.0f * textSize) / 44.0f);
        }
        float f2 = f - this.d;
        y2d y2dVar = this.n;
        if (y2dVar != null) {
            paint2 = paint;
            i6 = i4;
            canvas2 = canvas;
            y2dVar.b(canvas2, paint2, this.b, f2, i6);
        } else {
            canvas2 = canvas;
            paint2 = paint;
            i6 = i4;
        }
        this.h.b(canvas2, paint2, this.a, f2, i6);
        paint2.setTextSize(textSize);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt != null) {
            paint.getFontMetricsInt(fontMetricsInt);
        }
        return a();
    }
}
