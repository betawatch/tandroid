// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ww0 extends jpa implements fy0 {
    public final Paint g0;
    public boolean h0;
    public final RectF i0;
    private final Path j0;
    public final /* synthetic */ xw0 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww0(xw0 xw0Var, Context context) {
        super(context, null);
        this.k0 = xw0Var;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        this.g0 = new Paint(1);
        this.i0 = new RectF();
        this.j0 = new Path();
    }

    @Override // jpa, hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.d6));
        hashSet.add(Integer.valueOf(pqb.a7));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.u8));
        hashSet.add(Integer.valueOf(pqb.G8));
        hashSet.add(Integer.valueOf(pqb.E8));
        hashSet.add(Integer.valueOf(pqb.F8));
        hashSet.add(Integer.valueOf(pqb.I5));
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Paint paint;
        xw0 xw0Var = this.k0;
        e18 e18Var = xw0Var.u0;
        Rect rect = xw0Var.n;
        Rect rect2 = xw0Var.h;
        if (this.h0) {
            return;
        }
        int visibility = e18Var.getVisibility();
        Paint paint2 = this.g0;
        if (visibility != 0) {
            float f = xw0Var.h0;
            if (f < 1.0f && f > 0.0f) {
                paint2.setColor(pqb.p1(xw0Var.S0, xw0Var.T));
                int i = rect2.left;
                if (i > 0) {
                    canvas.drawRect(0.0f, 0.0f, i, getHeight(), paint2);
                }
                if (rect2.top > 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), rect2.top, paint2);
                }
                if (rect2.bottom > 0) {
                    canvas.drawRect(0.0f, getHeight() - rect2.bottom, getWidth(), getHeight(), paint2);
                }
                if (rect2.right > 0) {
                    canvas.drawRect(getWidth() - rect2.right, 0.0f, getWidth(), getHeight(), paint2);
                }
            }
        }
        if (xw0Var.w == null || gl.P1()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate((1.0f - xw0Var.h0) * rect.left, 0.0f);
            vx0 vx0Var = xw0Var.w;
            int V1 = gl.V1(xw0Var.h0, (getWidth() - rect.left) - rect.right, getWidth());
            getHeight();
            vx0Var.a(canvas, true, false, V1, 1.0f - xw0Var.h0);
            canvas.translate((1.0f - xw0Var.h0) * (-rect.left), 0.0f);
            z = true;
        }
        super.dispatchDraw(canvas);
        if (z) {
            canvas.restore();
        }
        if (e18Var.getVisibility() != 0) {
            paint2.setColor(pqb.p1(xw0Var.S0, xw0Var.T));
            int i2 = rect2.left;
            if (i2 > 0) {
                paint = paint2;
                canvas.drawRect(0.0f, 0.0f, (1.0f - xw0Var.h0) * i2, getHeight(), paint);
            } else {
                paint = paint2;
            }
            if (rect2.top > 0) {
                canvas.drawRect(0.0f, 0.0f, getWidth(), (1.0f - xw0Var.h0) * rect2.top, paint);
            }
            if (rect2.bottom > 0) {
                float height = getHeight();
                float f2 = rect2.bottom;
                tw0 tw0Var = xw0Var.n0;
                canvas.drawRect(0.0f, height - (f2 * ((tw0Var == null || tw0Var.getTotalHeight() <= 0) ? 1.0f - xw0Var.h0 : 1.0f)), getWidth(), getHeight(), paint);
            }
            if (rect2.right > 0) {
                canvas.drawRect(uv6.B(1.0f, xw0Var.h0, rect2.right, getWidth()), 0.0f, getWidth(), getHeight(), paint);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        xw0 xw0Var = this.k0;
        Rect rect = xw0Var.n;
        LaunchActivity launchActivity = LaunchActivity.H1;
        zx0 O = launchActivity != null ? launchActivity.O() : null;
        if (O != null && rect != null) {
            int i = (int) ((1.0f - xw0Var.h0) * ((int) O.H));
            if (motionEvent.getY() >= (getHeight() - rect.bottom) - i && motionEvent.getY() <= getHeight() - rect.bottom && !gl.P1()) {
                return O.j(motionEvent.getX(), motionEvent.getY() - ((getHeight() - rect.bottom) - i), motionEvent.getAction());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        xw0 xw0Var = this.k0;
        Rect rect = xw0Var.n;
        Paint paint = xw0Var.P;
        uw0 uw0Var = xw0Var.Y;
        Drawable drawable = xw0Var.a0;
        if (this.h0) {
            return;
        }
        super.draw(canvas);
        float f = gl.P1() ? 0.0f : xw0Var.c;
        paint.setColor(xw0Var.a);
        paint.setAlpha((int) ((1.0f - xw0Var.h0) * (1.0f - (Math.min(0.5f, f) / 0.5f)) * paint.getAlpha()));
        canvas.save();
        float f2 = 1.0f - f;
        boolean P1 = gl.P1();
        ow0 ow0Var = xw0Var.x;
        float S1 = P1 ? gl.S1(ow0Var.getTranslationY() + gl.M(12.0f), gl.m / 2.0f, xw0Var.c) : gl.S1(ow0Var.getTranslationY(), (a.getCurrentActionBarHeight() / 2.0f) + gl.m, f) + gl.M(12.0f);
        canvas.scale(f2, f2, getWidth() / 2.0f, S1);
        canvas.drawLine((getWidth() / 2.0f) - gl.M(16.0f), S1, (getWidth() / 2.0f) + gl.M(16.0f), S1, paint);
        canvas.restore();
        drawable.setAlpha((int) (uw0Var.getAlpha() * 255.0f));
        float translationY = uw0Var.getTranslationY() + uw0Var.getY() + uw0Var.getHeight();
        drawable.setBounds(rect.left, (int) translationY, getWidth() - rect.right, (int) (translationY + drawable.getIntrinsicHeight()));
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        xw0 xw0Var = this.k0;
        if (view != xw0Var.x || !xw0Var.j0 || xw0Var.l0 <= 0 || xw0Var.k0 <= 0) {
            z = false;
        } else {
            canvas.save();
            canvas.clipRect(view.getX(), view.getY(), view.getX() + gl.V1(xw0Var.i0, xw0Var.k0, view.getWidth()), view.getY() + gl.V1(xw0Var.i0, xw0Var.l0, view.getHeight()));
            z = true;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (z) {
            canvas.restore();
        }
        return drawChild;
    }

    @Override // fy0
    public RectF getRect() {
        ow0 ow0Var = this.k0.x;
        float left = ow0Var.getLeft();
        float translationY = ow0Var.getTranslationY() + gl.M(24.0f);
        float right = ow0Var.getRight();
        float height = getHeight();
        RectF rectF = this.i0;
        rectF.set(left, translationY, right, height);
        return rectF;
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new oy((byte) 2));
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        xw0 xw0Var = this.k0;
        Paint paint = xw0Var.V;
        Paint paint2 = xw0Var.R;
        ow0 ow0Var = xw0Var.x;
        if (this.h0) {
            return;
        }
        super.onDraw(canvas);
        if (xw0Var.u0.getVisibility() != 0) {
            canvas.save();
            vx0 vx0Var = xw0Var.w;
            if (vx0Var != null) {
                int width = getWidth();
                getHeight();
                canvas2 = canvas;
                vx0Var.a(canvas2, false, false, width, 1.0f - xw0Var.h0);
            } else {
                canvas2 = canvas;
            }
            if (!xw0Var.X) {
                int v0 = pqb.v0(pqb.d6, xw0Var.G);
                paint2.setColor(v0);
                xw0Var.E.setFlickerViewColor(v0);
                cw cwVar = xw0Var.Z0;
                if (cwVar != null) {
                    cwVar.b(gl.B(paint2.getColor()) <= 0.721f, false);
                    xw0Var.Z0.setBackgroundColor(paint2.getColor());
                }
            }
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRect(rectF, xw0Var.Q);
            zx0 zx0Var = xw0Var.s;
            int i = zx0Var != null ? (int) zx0Var.H : 0;
            paint.setColor(xw0Var.S);
            float M = gl.M(16.0f) * (gl.P1() ? 1.0f : 1.0f - xw0Var.c);
            rectF.set(gl.V1(xw0Var.h0, ow0Var.getLeft(), 0), gl.S1(ow0Var.getTranslationY(), 0.0f, xw0Var.c), ow0Var.getRight(), ow0Var.getTranslationY() + gl.M(24.0f) + M);
            canvas2.drawRoundRect(rectF, M, M, paint);
            rectF.set(gl.V1(xw0Var.h0, ow0Var.getLeft(), 0), ow0Var.getTranslationY() + gl.M(24.0f), gl.V1(xw0Var.h0, ow0Var.getRight(), getWidth()), getHeight() - i);
            canvas2.drawRect(rectF, paint2);
            canvas2.restore();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xw0 xw0Var = this.k0;
        ow0 ow0Var = xw0Var.x;
        if (motionEvent.getAction() != 0 || (motionEvent.getY() > gl.S1(ow0Var.getTranslationY() + gl.M(24.0f), 0.0f, xw0Var.c) && motionEvent.getX() <= ow0Var.getRight() && motionEvent.getX() >= ow0Var.getLeft())) {
            return super.onTouchEvent(motionEvent);
        }
        xw0Var.m(true);
        return true;
    }

    @Override // fy0
    public void setDrawingFromOverlay(boolean z) {
        if (this.h0 != z) {
            this.h0 = z;
            invalidate();
            xw0 xw0Var = this.k0;
            xw0Var.L();
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || !xw0Var.f0) {
                return;
            }
            launchActivity.D0(xw0Var.T);
        }
    }

    @Override // jpa, hqb
    public final void updateColors() {
        int v0;
        xw0 xw0Var = this.k0;
        Paint paint = xw0Var.R;
        ww0 ww0Var = xw0Var.f;
        uw0 uw0Var = xw0Var.Y;
        kqb kqbVar = xw0Var.G;
        if (uw0Var == null || ww0Var == null) {
            return;
        }
        try {
            if (xw0Var.E == null || paint == null) {
                return;
            }
            if (!xw0Var.W) {
                int i = xw0Var.w0;
                if (i < 0) {
                    i = pqb.d6;
                }
                int v02 = pqb.v0(i, kqbVar);
                int i2 = xw0Var.S;
                if (v02 != i2) {
                    xw0Var.S = v02;
                    if ((uw0Var.getBackground() instanceof ColorDrawable) && ((ColorDrawable) uw0Var.getBackground()).getColor() == i2) {
                        uw0Var.setBackgroundColor(xw0Var.S);
                    }
                }
            }
            if (xw0Var.J0 && xw0Var.n0 != null && (v0 = pqb.v0(pqb.a7, kqbVar)) != xw0Var.T) {
                xw0Var.D(v0, false);
                xw0Var.J0 = true;
            }
            if (xw0Var.a == xw0Var.b) {
                int w0 = pqb.w0(null, pqb.zj, false);
                xw0Var.b = w0;
                xw0Var.a = w0;
            }
            int color = paint.getColor();
            if (!xw0Var.W) {
                color = (((((((((((color * 31) + pqb.v0(pqb.G6, kqbVar)) * 31) + pqb.v0(pqb.u8, kqbVar)) * 31) + pqb.v0(pqb.G8, kqbVar)) * 31) + pqb.v0(pqb.E8, kqbVar)) * 31) + pqb.v0(pqb.F8, kqbVar)) * 31) + pqb.v0(pqb.I5, kqbVar);
            }
            if (!xw0Var.K0 || color != xw0Var.L0) {
                xw0Var.K0 = true;
                xw0Var.L0 = color;
                xw0Var.F();
            }
            xw0Var.J();
            ww0Var.invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // fy0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        xw0 xw0Var = this.k0;
        ow0 ow0Var = xw0Var.x;
        float left = ow0Var.getLeft();
        float translationY = ow0Var.getTranslationY() + gl.M(24.0f);
        float right = ow0Var.getRight();
        float height = getHeight();
        RectF rectF3 = this.i0;
        rectF3.set(left, translationY, right, height);
        gl.b2(f, rectF3, rectF, rectF2);
        canvas.save();
        this.j0.rewind();
        float S1 = gl.S1(gl.M(16.0f) * (gl.P1() ? 1.0f : 1.0f - xw0Var.c), gl.M(18.0f), f);
        this.j0.addRoundRect(rectF2, S1, S1, Path.Direction.CW);
        canvas.clipPath(this.j0);
        canvas.drawPaint(xw0Var.R);
        if (ow0Var != null) {
            canvas.save();
            canvas.translate(rectF2.left, (f * gl.M(51.0f)) + Math.max(ow0Var.getY(), rectF2.top));
            ow0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        return S1;
    }
}
