// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class v98 {
    public Paint a;
    public Paint b;
    public View c;
    public cs1 d;
    public long e;
    public RectF f;
    public float g;
    public float h;
    public float i;
    private Path j;
    public boolean k;
    public boolean l;

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00e3, code lost:
    
        if (r27.k != r27.l) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, int i) {
        float f;
        Paint paint = this.b;
        View view = this.c;
        RectF rectF = this.f;
        Paint paint2 = this.a;
        int M = cm.M(110.0f);
        int M2 = cm.M(hwa.l1 ? 78.0f : 72.0f);
        float measuredWidth = ((view.getMeasuredWidth() + r2) * this.h) - le9.y(62.0f, 3, M);
        int i2 = M / 2;
        paint2.setColor(j6c.v0(null, j6c.X5, false));
        int i3 = M2 / 2;
        float f2 = measuredWidth + i2;
        canvas.drawRect(0.0f, i - i3, f2, i + i3 + 1, paint2);
        paint2.setColor(-69120);
        float f3 = M + measuredWidth;
        rectF.set(measuredWidth, i - i2, f3, r14 + M);
        float f4 = this.g;
        int v = (int) (f4 < 0.5f ? le9.v(f4, 0.5f, 1.0f, 35.0f) : ((f4 - 0.5f) * 35.0f) / 0.5f);
        float f5 = v;
        float f6 = 360 - (v << 1);
        canvas.drawArc(rectF, f5, f6, true, paint);
        canvas.drawArc(rectF, f5, f6, true, paint2);
        int i4 = -16777216;
        paint2.setColor(-16777216);
        float f7 = 8.0f;
        canvas.drawCircle(f2 - cm.M(8.0f), (M / 4) + r14, cm.M(8.0f), paint2);
        canvas.save();
        float f8 = 20.0f;
        canvas.translate(f3 + cm.M(20.0f), i - cm.M(25.0f));
        int i5 = 0;
        for (int i6 = 3; i5 < i6; i6 = 3) {
            Path path = this.j;
            float f9 = f7;
            if (path != null) {
                f = f8;
            } else {
                f = f8;
                path = new Path();
                this.j = path;
            }
            path.reset();
            boolean z = this.k;
            this.l = z;
            Path path2 = this.j;
            if (z) {
                path2.moveTo(0.0f, cm.M(50.0f));
                this.j.lineTo(0.0f, cm.M(24.0f));
                rectF.set(0.0f, 0.0f, cm.M(42.0f), cm.M(24.0f));
                this.j.arcTo(rectF, 180.0f, 180.0f, false);
                this.j.lineTo(cm.M(42.0f), cm.M(50.0f));
                this.j.lineTo(cm.M(35.0f), cm.M(43.0f));
                this.j.lineTo(cm.M(28.0f), cm.M(50.0f));
                this.j.lineTo(cm.M(21.0f), cm.M(43.0f));
                this.j.lineTo(cm.M(14.0f), cm.M(50.0f));
                this.j.lineTo(cm.M(7.0f), cm.M(43.0f));
            } else {
                path2.moveTo(0.0f, cm.M(43.0f));
                this.j.lineTo(0.0f, cm.M(24.0f));
                rectF.set(0.0f, 0.0f, cm.M(42.0f), cm.M(24.0f));
                this.j.arcTo(rectF, 180.0f, 180.0f, false);
                this.j.lineTo(cm.M(42.0f), cm.M(43.0f));
                this.j.lineTo(cm.M(35.0f), cm.M(50.0f));
                this.j.lineTo(cm.M(28.0f), cm.M(43.0f));
                this.j.lineTo(cm.M(21.0f), cm.M(50.0f));
                this.j.lineTo(cm.M(14.0f), cm.M(43.0f));
                this.j.lineTo(cm.M(7.0f), cm.M(50.0f));
            }
            this.j.close();
            canvas.drawPath(this.j, paint);
            if (i5 == 0) {
                paint2.setColor(-90112);
            } else if (i5 == 1) {
                paint2.setColor(-85326);
            } else {
                paint2.setColor(-16720161);
            }
            canvas.drawPath(this.j, paint2);
            paint2.setColor(-1);
            rectF.set(cm.M(f9), cm.M(14.0f), cm.M(f), cm.M(28.0f));
            canvas.drawOval(rectF, paint2);
            rectF.set(cm.M(24.0f), cm.M(14.0f), cm.M(36.0f), cm.M(28.0f));
            canvas.drawOval(rectF, paint2);
            paint2.setColor(i4);
            rectF.set(cm.M(14.0f), cm.M(18.0f), cm.M(19.0f), cm.M(24.0f));
            canvas.drawOval(rectF, paint2);
            rectF.set(cm.M(30.0f), cm.M(18.0f), cm.M(35.0f), cm.M(24.0f));
            canvas.drawOval(rectF, paint2);
            canvas.translate(cm.M(62.0f), 0.0f);
            i5++;
            f7 = f9;
            f8 = f;
            i4 = -16777216;
        }
        canvas.restore();
        if (this.h >= 1.0f) {
            this.d.run();
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.e;
        this.e = currentTimeMillis;
        if (j > 17) {
            j = 17;
        }
        float f10 = this.g;
        if (f10 >= 1.0f) {
            this.g = 0.0f;
            f10 = 0.0f;
        }
        float f11 = j;
        float f12 = (f11 / 400.0f) + f10;
        this.g = f12;
        if (f12 > 1.0f) {
            this.g = 1.0f;
        }
        float f13 = (f11 / 2000.0f) + this.h;
        this.h = f13;
        if (f13 > 1.0f) {
            this.h = 1.0f;
        }
        float f14 = (f11 / 200.0f) + this.i;
        this.i = f14;
        if (f14 >= 1.0f) {
            this.k = !this.k;
            this.i = 0.0f;
        }
        view.invalidate();
    }
}
