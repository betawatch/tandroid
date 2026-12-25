// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wj8 extends Drawable {
    public static final /* synthetic */ int j = 0;
    public float a = cn.O(10.6665f);
    public final boolean b;
    public Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path g;
    private final Path h;
    public final pn i;

    public wj8(int i, int i2, int i3, long j2) {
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
        pn pnVar = new pn(cn.M(14.0f), null);
        this.i = pnVar;
        pnVar.j(j2, false);
    }

    public static wj8 a(int i, int i2) {
        if (i2 < 7) {
            int[] iArr = d7c.l8;
            return new wj8(d7c.v0(null, iArr[i2], false), d7c.v0(null, iArr[i2], false), d7c.v0(null, iArr[i2], false));
        }
        tp7 tp7Var = cq7.w1(i).K3;
        return b(tp7Var != null ? tp7Var.d(i2) : null, false);
    }

    public static wj8 b(sp7 sp7Var, boolean z) {
        if (sp7Var == null) {
            return new wj8(0, 0, 0);
        }
        return new wj8(sp7Var.f(), (!z || sp7Var.o(d7c.I.o())) ? sp7Var.g() : sp7Var.f(), z ? sp7Var.f() : sp7Var.i());
    }

    public static wj8 c(int i, int i2) {
        tp7 tp7Var = cq7.w1(i).L3;
        return b(tp7Var == null ? null : tp7Var.d(i2), true);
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
            RectF rectF = cn.P;
            rectF.set(this.a - cn.M(3.66f), this.a - cn.M(3.66f), this.a + cn.M(3.66f), this.a + cn.M(3.66f));
            float f2 = this.a;
            canvas.rotate(45.0f, f2, f2);
            canvas.drawRoundRect(rectF, cn.M(2.33f), cn.M(2.33f), this.f);
        }
        canvas.restore();
        pn pnVar = this.i;
        if (pnVar != null) {
            int M = cn.M(14.0f) / 2;
            pnVar.setBounds(getBounds().centerX() - M, getBounds().centerY() - M, getBounds().centerX() + M, getBounds().centerY() + M);
            pnVar.draw(canvas);
        }
    }

    public final void e(View view) {
        pn pnVar = this.i;
        if (view != null) {
            if (pnVar != null) {
                pnVar.l(view);
            }
            view.addOnAttachStateChangeListener(new ke(this, (byte) 13));
        } else if (pnVar != null) {
            pnVar.b();
            pnVar.l(null);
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

    public wj8(int i, int i2, int i3) {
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
