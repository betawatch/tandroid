// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w68 extends Drawable {
    public static final /* synthetic */ int j = 0;
    public float a = pm.O(10.6665f);
    public final boolean b;
    public Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path g;
    private final Path h;
    public final cn i;

    public w68(int i, int i2, int i3, long j2) {
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        this.g = new Path();
        this.h = new Path();
        this.b = i3 != i;
        paint.setColor(i);
        paint2.setColor(i2);
        paint3.setColor(i3);
        d();
        cn cnVar = new cn(pm.M(14.0f), null);
        this.i = cnVar;
        cnVar.j(j2, false);
    }

    public static w68 a(int i, int i2) {
        if (i2 < 7) {
            int[] iArr = eve.l8;
            return new w68(eve.v0(null, iArr[i2], false), eve.v0(null, iArr[i2], false), eve.v0(null, iArr[i2], false));
        }
        vz0 vz0Var = rd7.w1(i).K3;
        return b(vz0Var != null ? vz0Var.g(i2) : null, false);
    }

    public static w68 b(hd7 hd7Var, boolean z) {
        if (hd7Var == null) {
            return new w68(0, 0, 0);
        }
        return new w68(hd7Var.f(), (!z || hd7Var.o(eve.I.o())) ? hd7Var.g() : hd7Var.f(), z ? hd7Var.f() : hd7Var.i());
    }

    public static w68 c(int i, int i2) {
        vz0 vz0Var = rd7.w1(i).L3;
        return b(vz0Var == null ? null : vz0Var.g(i2), true);
    }

    public final void d() {
        this.h.rewind();
        Path path = this.h;
        float f = this.a;
        path.addCircle(f, f, f, Path.Direction.CW);
        this.g.rewind();
        this.g.moveTo(this.a * 2.0f, 0.0f);
        Path path2 = this.g;
        float f2 = this.a;
        path2.lineTo(f2 * 2.0f, f2 * 2.0f);
        this.g.lineTo(0.0f, this.a * 2.0f);
        this.g.close();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(getBounds().centerX() - this.a, getBounds().centerY() - this.a);
        Paint paint = this.c;
        if (paint != null) {
            float f = this.a;
            canvas.drawCircle(f, f, f, paint);
        }
        canvas.clipPath(this.h);
        canvas.drawPaint(this.d);
        canvas.drawPath(this.g, this.e);
        if (this.b) {
            RectF rectF = pm.P;
            rectF.set(this.a - pm.M(3.66f), this.a - pm.M(3.66f), this.a + pm.M(3.66f), this.a + pm.M(3.66f));
            float f2 = this.a;
            canvas.rotate(45.0f, f2, f2);
            canvas.drawRoundRect(rectF, pm.M(2.33f), pm.M(2.33f), this.f);
        }
        canvas.restore();
        cn cnVar = this.i;
        if (cnVar != null) {
            int M = pm.M(14.0f) / 2;
            cnVar.setBounds(getBounds().centerX() - M, getBounds().centerY() - M, getBounds().centerX() + M, getBounds().centerY() + M);
            cnVar.draw(canvas);
        }
    }

    public final void e(View view) {
        cn cnVar = this.i;
        if (view != null) {
            if (cnVar != null) {
                cnVar.l(view);
            }
            view.addOnAttachStateChangeListener(new ie(this, (byte) 13));
        } else if (cnVar != null) {
            cnVar.b();
            cnVar.l(null);
        }
    }

    public final void f(float f, int i) {
        if (this.c == null) {
            Paint paint = new Paint(1);
            this.c = paint;
            paint.setStyle(Paint.Style.STROKE);
        }
        this.c.setStrokeWidth(f);
        this.c.setColor(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) (this.a * 2.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return (int) (this.a * 2.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public w68(int i, int i2, int i3) {
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        this.g = new Path();
        this.h = new Path();
        this.b = i3 != i;
        paint.setColor(i);
        paint2.setColor(i2);
        paint3.setColor(i3);
        this.i = null;
        d();
    }
}
