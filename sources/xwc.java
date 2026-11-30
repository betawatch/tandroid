// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class xwc {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final /* synthetic */ ywc h;

    public xwc(ywc ywcVar, xwc xwcVar, float f, boolean z) {
        float A;
        this.h = ywcVar;
        this.f = z;
        this.b = f;
        this.a = xwcVar != null ? xwcVar.a : f;
        this.g = (xwcVar == null || z) ? SystemClock.uptimeMillis() : xwcVar.g;
        float f2 = 0.0f;
        float a = (xwcVar == null || !z) ? 0.0f : xwcVar.a();
        if (xwcVar != null) {
            float f3 = xwcVar.c;
            f2 = me4.A(1.0f, f3, a, f3);
        }
        this.c = f2;
        if (xwcVar == null) {
            A = ywcVar.P;
        } else {
            float f4 = xwcVar.d;
            A = me4.A(1.0f, f4, a, f4);
        }
        this.d = A;
        this.e = xwcVar == null ? (-gl.O(44.0f)) * 0.1f : xwcVar.e * (1.0f - a);
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return ywc.T.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.g) / 320.0f));
    }

    public final void b(Canvas canvas, Paint paint, String str, float f, int i) {
        float a = a();
        boolean z = this.f;
        float f2 = z ? 0.0f : 1.0f;
        float f3 = this.c;
        float A = me4.A(f2, f3, a, f3);
        if (A <= 0.0f) {
            return;
        }
        int alpha = paint.getAlpha();
        float measureText = paint.measureText(str);
        canvas.save();
        float d = d() + f;
        float f4 = i;
        float f5 = this.e;
        canvas.translate(d, me4.A(z ? gl.O(44.0f) * 0.1f : 0.0f, f5, a, f4 + f5));
        float f6 = z ? this.h.P : 1.0f;
        float f7 = this.d;
        float A2 = me4.A(f6, f7, a, f7);
        canvas.scale(A2, A2, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * A));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final xwc c() {
        ywc ywcVar = this.h;
        return ywcVar.J >= 1.0f ? new xwc(ywcVar, d()) : new xwc(ywcVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (ywc.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public xwc(ywc ywcVar, float f) {
        this.h = ywcVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public xwc(ywc ywcVar, float f, xwc xwcVar) {
        this.h = ywcVar;
        this.f = xwcVar.f;
        this.b = f;
        this.a = f;
        this.c = xwcVar.c;
        this.d = xwcVar.d;
        this.e = xwcVar.e;
        this.g = xwcVar.g;
    }
}
