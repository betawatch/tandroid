// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w85 extends Drawable {
    public final int a;
    public final RectF b;
    public final Path c;
    public final Paint d;
    public final hjb e;
    public boolean f;
    public bp4 g;
    public eq3 h;
    public boolean i;

    public w85(int i, int i2, boolean z) {
        this.b = new RectF();
        this.c = new Path();
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = i;
        paint.setColor(i2);
        if (!z || Build.VERSION.SDK_INT < 29) {
            this.e = null;
        } else {
            this.e = new hjb(1, 25);
        }
    }

    public final void a() {
        boolean z = this.e != null && this.i && il6.e(131072);
        if (this.f == z) {
            return;
        }
        this.f = z;
        if (z) {
            ql2 e = ql2.e();
            bp4 bp4Var = new bp4(this, (byte) 29);
            this.g = bp4Var;
            e.a(15, bp4Var);
        } else {
            ql2.e().h(this.g);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.drawPath(this.c, this.d);
        hjb hjbVar = this.e;
        if (hjbVar != null) {
            if (this.f || !this.i) {
                canvas.save();
                canvas.clipPath(this.c);
                if (this.g == null) {
                    hjbVar.d();
                }
                hjbVar.a(canvas, this.a);
                canvas.restore();
                if (this.g == null) {
                    invalidateSelf();
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        float min = Math.min(rect.width(), rect.height()) / 2.0f;
        RectF rectF = this.b;
        rectF.set(rect);
        this.c.rewind();
        this.c.addRoundRect(rectF, min, min, Path.Direction.CW);
        hjb hjbVar = this.e;
        if (hjbVar != null) {
            hjbVar.g(rectF);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.d.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.d.setColorFilter(colorFilter);
    }

    public w85(int i) {
        this(gr2.p(i, 128), i, true);
    }
}
