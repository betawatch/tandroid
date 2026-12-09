// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wy {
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

    public wy(int i, Drawable drawable) {
        this.a = drawable;
        this.b = i;
    }

    public final void a(Canvas canvas, jz jzVar) {
        float M = bm.M(12.0f) * jzVar.v;
        float M2 = bm.M(45.0f) + jzVar.e;
        if (M < 1.0f) {
            canvas.clipRect(jzVar.h, jzVar.u, jzVar.i, M2);
            return;
        }
        float f = this.h;
        float f2 = jzVar.u;
        if (f != f2 || this.i != M || this.j != jzVar.h || this.k != jzVar.i || this.l != M2) {
            this.h = f2;
            this.i = M;
            this.j = jzVar.h;
            this.k = jzVar.i;
            this.l = M2;
            this.f.rewind();
            float f3 = jzVar.h;
            float f4 = jzVar.u;
            float f5 = jzVar.i;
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

    public final void b(Canvas canvas, jz jzVar, int i, int i2) {
        Drawable drawable = this.a;
        drawable.setAlpha(dv7.d4);
        int i3 = this.b;
        drawable.setBounds(0, i2 - i3, i, op9.w(45.0f, jzVar.e, i3));
        drawable.draw(canvas);
        if (jzVar.v < 1.0f) {
            int i4 = jzVar.w;
            Paint paint = this.c;
            paint.setColor(i4);
            paint.setAlpha((int) ((1.0f - jzVar.v) * Color.alpha(jzVar.w)));
            int M = bm.M(24.0f);
            float f = i2;
            float f2 = i2 + M;
            canvas.drawRect(jzVar.h, f, r10 + M, f2, paint);
            canvas.drawRect(r8 - M, f, jzVar.i, f2, paint);
        }
    }

    public final void c(Canvas canvas, jz jzVar, int i, int i2, float f, float f2, float f3, float f4) {
        if (f3 <= f || f4 <= f2) {
            return;
        }
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        b(canvas, jzVar, i, i2);
        canvas.restore();
    }
}
