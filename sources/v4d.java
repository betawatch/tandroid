// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class v4d {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final /* synthetic */ w4d h;

    public v4d(w4d w4dVar, v4d v4dVar, float f, boolean z) {
        float z2;
        this.h = w4dVar;
        this.f = z;
        this.b = f;
        this.a = v4dVar != null ? v4dVar.a : f;
        this.g = (v4dVar == null || z) ? SystemClock.uptimeMillis() : v4dVar.g;
        float f2 = 0.0f;
        float a = (v4dVar == null || !z) ? 0.0f : v4dVar.a();
        if (v4dVar != null) {
            float f3 = v4dVar.c;
            f2 = jo4.z(1.0f, f3, a, f3);
        }
        this.c = f2;
        if (v4dVar == null) {
            z2 = w4dVar.P;
        } else {
            float f4 = v4dVar.d;
            z2 = jo4.z(1.0f, f4, a, f4);
        }
        this.d = z2;
        this.e = v4dVar == null ? (-bm.O(44.0f)) * 0.1f : v4dVar.e * (1.0f - a);
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return w4d.T.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.g) / 320.0f));
    }

    public final void b(Canvas canvas, Paint paint, String str, float f, int i) {
        float a = a();
        boolean z = this.f;
        float f2 = z ? 0.0f : 1.0f;
        float f3 = this.c;
        float z2 = jo4.z(f2, f3, a, f3);
        if (z2 <= 0.0f) {
            return;
        }
        int alpha = paint.getAlpha();
        float measureText = paint.measureText(str);
        canvas.save();
        float d = d() + f;
        float f4 = i;
        float f5 = this.e;
        canvas.translate(d, jo4.z(z ? bm.O(44.0f) * 0.1f : 0.0f, f5, a, f4 + f5));
        float f6 = z ? this.h.P : 1.0f;
        float f7 = this.d;
        float z3 = jo4.z(f6, f7, a, f7);
        canvas.scale(z3, z3, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * z2));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final v4d c() {
        w4d w4dVar = this.h;
        return w4dVar.J >= 1.0f ? new v4d(w4dVar, d()) : new v4d(w4dVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (w4d.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public v4d(w4d w4dVar, float f) {
        this.h = w4dVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public v4d(w4d w4dVar, float f, v4d v4dVar) {
        this.h = w4dVar;
        this.f = v4dVar.f;
        this.b = f;
        this.a = f;
        this.c = v4dVar.c;
        this.d = v4dVar.d;
        this.e = v4dVar.e;
        this.g = v4dVar.g;
    }
}
