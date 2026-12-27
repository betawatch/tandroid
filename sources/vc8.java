// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vc8 extends View {
    public final go H;
    public ar9 I;
    public float J;
    public float K;
    public ezb L;
    public Runnable M;
    public boolean N;
    public uc8 O;
    public final Paint a;
    public final Paint b;
    private Path c;
    public final gk3 d;
    public final RectF e;
    public boolean f;
    public boolean h;
    public float n;
    public float r;
    public long s;
    public boolean w;
    public final go x;
    public final go y;

    public vc8(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.c = new Path();
        this.e = new RectF();
        this.w = true;
        this.x = new go(this);
        this.y = new go(this);
        this.H = new go(this);
        this.L = new ezb(1.0f, 0.016773745f, -1);
        this.N = true;
        this.d = new gk3(context, new tc8(this));
        paint2.setColor(-1);
        paint2.setShadowLayer(an.M(4.0f), 0.0f, an.M(2.0f), 1342177280);
        paint.setColor(1090519039);
        paint.setShadowLayer(an.M(3.0f), 0.0f, an.M(1.0f), 637534208);
    }

    public final void a(float f, float f2, float f3, Canvas canvas, boolean z) {
        if (z) {
            RectF rectF = an.P;
            rectF.set((f - f3) - an.M(6.0f), (f2 - f3) - an.M(6.0f), f + f3 + an.M(6.0f), f2 + f3 + an.M(6.0f));
            canvas.saveLayerAlpha(rectF, (int) (this.r * 255.0f), 31);
        }
        canvas.drawCircle(f, f2, f3, this.b);
        if (z) {
            canvas.restore();
        }
    }

    public final void b(float f, float f2) {
        this.J = f;
        this.K = f2;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        long min = Math.min(16L, System.currentTimeMillis() - this.s);
        this.s = System.currentTimeMillis();
        uc8 uc8Var = this.O;
        float f = this.x.f(false, uc8Var != null ? uc8Var.get() : this.L.c);
        float f2 = this.y.f(false, this.J);
        float f3 = this.H.f(false, this.K);
        boolean z = this.h;
        float f4 = this.n;
        if (z) {
            if (f4 != 1.0f) {
                this.n = cz6.A(min, 200.0f, f4, 1.0f);
                invalidate();
            }
        } else if (f4 != 0.0f) {
            this.n = wr1.v(min, 200.0f, f4, 0.0f);
            invalidate();
        }
        boolean z2 = this.f;
        float f5 = this.r;
        if (z2) {
            if (f5 != 1.0f) {
                this.r = cz6.A(min, 200.0f, f5, 1.0f);
                invalidate();
            }
        } else if (f5 != 0.0f) {
            this.r = wr1.v(min, 200.0f, f5, 0.0f);
            invalidate();
        }
        RectF rectF = this.e;
        float height = rectF.height();
        int M = an.M(16.0f);
        int M2 = an.M(3.0f);
        int M3 = an.M(3.0f);
        this.c.rewind();
        this.c.moveTo(0.0f, 0.0f);
        RectF rectF2 = an.P;
        int i = -M3;
        int i2 = -M;
        rectF2.set(an.Y1(this.r, i, i2), 0.0f, an.Y1(this.r, M3, M), an.Y1(this.r, M3, M) << 1);
        this.c.arcTo(rectF2, -90.0f, 90.0f);
        this.c.lineTo(an.Y1(this.r, M3, M2), height);
        rectF2.set(an.Y1(this.r, i, -M2), height - (M2 << 1), an.Y1(this.r, M3, M2), height);
        this.c.arcTo(rectF2, 0.0f, 180.0f);
        float f6 = M;
        this.c.lineTo(an.Y1(this.r, i, i2), f6);
        rectF2.set(an.Y1(this.r, i, i2), 0.0f, an.Y1(this.r, M3, M), M << 1);
        this.c.arcTo(rectF2, -180.0f, 90.0f);
        this.c.close();
        if (this.n != 0.0f) {
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF2, (int) ((1.0f - this.n) * 255.0f), 31);
        }
        canvas.save();
        float M4 = an.M(32.0f);
        c93 c93Var = c93.f;
        canvas.translate(c93Var.getInterpolation(this.r) * M4, rectF.top);
        canvas.drawPath(this.c, this.a);
        canvas.restore();
        float f7 = (f - f2) / (f3 - f2);
        float f8 = M2 * 1.5f;
        a(c93Var.getInterpolation(this.r) * an.M(32.0f), lzg.a(jl4.z(1.0f, f7, rectF.height(), rectF.top), rectF.top + f6, rectF.bottom - Math.min(f8, f6)), an.V1(an.M(12.0f), an.V1(Math.min(f8, f6), f6, f7), this.r), canvas, false);
        if (this.N && this.r != 0.0f && this.w && this.I != null) {
            ar9 ar9Var = this.I;
            float f9 = ar9Var.c.g.a;
            a(getWidth() / 2.0f, getHeight() / 2.0f, ar9Var.getCurrentBrush().g() * w50.y(f9, 0.043945312f, f, 0.00390625f * f9) * this.I.getCurrentBrush().f(), canvas, true);
        }
        if (this.n != 0.0f) {
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int height = (int) (getHeight() * 0.3f);
        this.e.set(0.0f, (getHeight() - height) / 2.0f, an.M(32.0f), (getHeight() + height) / 2.0f);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = ((GestureDetector) this.d.b).onTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
            return onTouchEvent;
        }
        this.f = false;
        invalidate();
        return onTouchEvent;
    }

    public void setBrushWeight(float f) {
        this.L.c = f;
        invalidate();
    }

    public void setColorSwatch(ezb ezbVar) {
        this.L = ezbVar;
        invalidate();
    }

    public void setDrawCenter(boolean z) {
        this.N = z;
        invalidate();
    }

    public void setOnUpdate(Runnable runnable) {
        this.M = runnable;
    }

    public void setRenderView(ar9 ar9Var) {
        this.I = ar9Var;
    }

    public void setShowPreview(boolean z) {
        this.w = z;
        invalidate();
    }

    public void setValueOverride(uc8 uc8Var) {
        this.O = uc8Var;
        invalidate();
    }

    public void setViewHidden(boolean z) {
        this.h = z;
        invalidate();
    }
}
