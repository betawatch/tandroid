// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class z0d extends View {
    public ValueAnimator E;
    public final dxc F;
    public ValueAnimator G;
    public float H;
    public float I;
    public float J;
    public cd9 a;
    public cd9 b;
    public cd9 c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path h;
    public final int n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public y0d y;

    public z0d(Context context, dxc dxcVar) {
        super(context);
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        this.h = new Path();
        int M = bm.M(26.0f);
        this.n = M;
        this.r = M;
        this.s = 0;
        this.w = false;
        this.x = 0;
        this.H = 1.0f;
        this.F = dxcVar;
        dxcVar.a(this);
        setLayerType(1, null);
        paint2.setColor(-1);
        paint.setColor(-16777216);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint3.setColor(-16777216);
        paint3.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP));
        paint3.setAlpha(35);
    }

    private void setPressedBtn(boolean z) {
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, z ? 0.8f : 1.0f);
        this.G = ofFloat;
        ofFloat.addUpdateListener(new w0d(this, (byte) 0));
        this.G.setDuration(150L);
        this.G.start();
    }

    public final void a(int i, boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.E.removeAllUpdateListeners();
            this.E.cancel();
            z2 = false;
        }
        int i2 = this.n;
        if (z2) {
            cd9 cd9Var = this.c;
            ValueAnimator valueAnimator2 = this.E;
            if (cd9Var != null) {
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllUpdateListeners();
                    this.E.cancel();
                }
                ValueAnimator ofInt = z ? ValueAnimator.ofInt(20, 100) : ValueAnimator.ofInt(100, 20);
                this.E = ofInt;
                ofInt.addUpdateListener(new w0d(this, (byte) 1));
                this.E.setDuration(200L);
                this.E.start();
                if (i == 2) {
                    this.c.J(0, false, false);
                    this.c.start();
                }
            } else {
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllUpdateListeners();
                    this.E.cancel();
                }
                ValueAnimator ofInt2 = ValueAnimator.ofInt(0, i2);
                this.E = ofInt2;
                if (z) {
                    this.r = i2;
                    ofInt2.addUpdateListener(new w0d(this, (byte) 2));
                    this.E.addListener(new x0d(this, (byte) 0));
                    this.E.setDuration(200L);
                    this.E.start();
                    this.b.J(0, false, false);
                    this.b.start();
                } else {
                    this.s = i2;
                    ofInt2.addUpdateListener(new w0d(this, (byte) 3));
                    this.E.setDuration(200L);
                    this.E.addListener(new x0d(this, (byte) 1));
                    this.E.start();
                }
            }
        } else if (z) {
            this.s = i2;
            this.r = 0;
            this.x = 100;
            if (i == 3 || i == 1) {
                cd9 cd9Var2 = this.b;
                cd9Var2.J(cd9Var2.e[0] - 1, false, false);
            }
        } else {
            this.s = 0;
            this.r = i2;
            this.x = 20;
        }
        this.w = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        float f = this.H;
        canvas.scale(f, f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) ((View) getParent()).getParent()).getY() + getY();
        dxc dxcVar = this.F;
        int i = dxcVar.g;
        Paint paint = dxcVar.j;
        eq eqVar = dxcVar.a;
        float f2 = dxcVar.g;
        float f3 = 1.12f * f2;
        float f4 = (f3 - dxcVar.f) / 2.0f;
        float f5 = (f3 - f2) / 2.0f;
        float f6 = -x;
        float f7 = f6 - f4;
        float f8 = -y;
        eqVar.l(f7, f8 - f5, (i * 1.12f) / ((Bitmap) eqVar.c).getHeight(), dxcVar.h);
        dxcVar.c.j(f6, f8, dxcVar.f - x, dxcVar.g - y);
        cd9 cd9Var = this.c;
        Paint paint2 = this.e;
        Paint paint3 = this.d;
        int i2 = this.n;
        if (cd9Var != null) {
            if (this.x > 20) {
                Paint paint4 = this.f;
                paint4.setAlpha((int) ((r4 * 35) / 100.0f));
                paint2.setAlpha((int) ((this.x * xw7.d4) / 100.0f));
                canvas.drawCircle(width, height, i2, paint2);
                this.c.m(canvas, paint3, 0L);
                this.c.m(canvas, paint4, 0L);
                return;
            }
            float f9 = i2;
            if (!dxcVar.i) {
                paint = (Paint) eqVar.a;
            }
            canvas.drawCircle(width, height, f9, paint);
            if (dxcVar.e) {
                canvas.drawCircle(width, height, f9, (Paint) dxcVar.c.a);
            }
            this.c.draw(canvas);
            return;
        }
        if (this.b == null || this.a == null) {
            return;
        }
        int i3 = this.r;
        boolean z = i3 == i2 && this.s == 0;
        int i4 = this.s;
        boolean z2 = i4 == i2 && i3 == 0;
        if (i4 == i2 && i3 > 0 && i3 != i2) {
            canvas.drawCircle(width, height, i4, paint2);
            canvas.drawCircle(width, height, this.r, paint3);
            this.b.setAlpha(xw7.d4);
            this.b.m(canvas, paint3, 0L);
            this.b.setAlpha(35);
            this.b.draw(canvas);
            this.h.reset();
            this.h.addCircle(width, height, this.r, Path.Direction.CW);
            canvas.clipPath(this.h);
            canvas.drawCircle(width, height, this.r, paint3);
        }
        if (z || this.r > 0) {
            float f10 = this.r;
            if (!dxcVar.i) {
                paint = (Paint) eqVar.a;
            }
            canvas.drawCircle(width, height, f10, paint);
            if (dxcVar.e) {
                canvas.drawCircle(width, height, this.r, (Paint) dxcVar.c.a);
            }
            this.a.draw(canvas);
        }
        if (z2 || (this.s > 0 && this.r == i2)) {
            this.h.reset();
            this.h.addCircle(width, height, this.s, Path.Direction.CW);
            canvas.clipPath(this.h);
            canvas.drawCircle(width, height, this.s, paint2);
            this.b.setAlpha(xw7.d4);
            this.b.m(canvas, paint3, 0L);
            this.b.setAlpha(35);
            this.b.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        y0d y0dVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            setPressedBtn(true);
            this.I = motionEvent.getX();
            this.J = motionEvent.getY();
            return true;
        }
        boolean z = false;
        if (action == 1) {
            setPressedBtn(false);
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float f = this.I;
            float f2 = this.J;
            float abs = Math.abs(f - x);
            float abs2 = Math.abs(f2 - y);
            if (abs <= bm.M(48.0f) && abs2 <= bm.M(48.0f)) {
                int i = this.r;
                int i2 = this.n;
                boolean z2 = i == i2 && this.s == 0;
                if (this.s == i2 && i == 0) {
                    z = true;
                }
                if ((z2 || z) && (y0dVar = this.y) != null) {
                    y0dVar.c(this);
                }
            }
        } else if (action == 3) {
            setPressedBtn(false);
            return true;
        }
        return true;
    }

    public void setOnBtnClickedListener(y0d y0dVar) {
        this.y = y0dVar;
    }
}
