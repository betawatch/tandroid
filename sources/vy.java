// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vy {
    public final Drawable a;
    public final int b;
    public final Paint c = new Paint();
    public final Paint d = new Paint(1);
    public final RectF e = new RectF();
    private final Path f = new Path();
    public final float[] g = new float[8];
    public float h = Float.NaN;
    public float i;
    public float j;
    public float k;
    public float l;

    public vy(int i, Drawable drawable) {
        this.a = drawable;
        this.b = i;
    }

    public final void a(Canvas canvas, hz hzVar) {
        float M = am.M(12.0f) * hzVar.v;
        float M2 = am.M(45.0f) + hzVar.e;
        if (M < 1.0f) {
            canvas.clipRect(hzVar.h, hzVar.u, hzVar.i, M2);
            return;
        }
        float f = this.h;
        float f2 = hzVar.u;
        if (f != f2 || this.i != M || this.j != hzVar.h || this.k != hzVar.i || this.l != M2) {
            this.h = f2;
            this.i = M;
            this.j = hzVar.h;
            this.k = hzVar.i;
            this.l = M2;
            this.f.rewind();
            float f3 = hzVar.h;
            float f4 = hzVar.u;
            float f5 = hzVar.i;
            RectF rectF = this.e;
            rectF.set(f3, f4, f5, M2);
            float[] fArr = this.g;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
        }
        canvas.clipPath(this.f);
    }

    public final void b(Canvas canvas, hz hzVar, int i, int i2) {
        Drawable drawable = this.a;
        drawable.setAlpha(ru7.d4);
        int i3 = this.b;
        drawable.setBounds(0, i2 - i3, i, gp9.w(45.0f, hzVar.e, i3));
        drawable.draw(canvas);
        if (hzVar.v < 1.0f) {
            int i4 = hzVar.w;
            Paint paint = this.c;
            paint.setColor(i4);
            paint.setAlpha((int) ((1.0f - hzVar.v) * Color.alpha(hzVar.w)));
            int M = am.M(24.0f);
            float f = i2;
            float f2 = i2 + M;
            canvas.drawRect(hzVar.h, f, r10 + M, f2, paint);
            canvas.drawRect(r8 - M, f, hzVar.i, f2, paint);
        }
    }

    public final void c(Canvas canvas, hz hzVar, int i, int i2, float f, float f2, float f3, float f4) {
        if (f3 <= f || f4 <= f2) {
            return;
        }
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        b(canvas, hzVar, i, i2);
        canvas.restore();
    }
}
