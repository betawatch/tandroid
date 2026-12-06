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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class zx0 extends kua implements iz0 {
    public final Paint T;
    public boolean U;
    public final RectF V;
    private final Path W;
    public final /* synthetic */ ay0 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zx0(ay0 ay0Var, Context context) {
        super(context, null);
        this.a0 = ay0Var;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        this.T = new Paint(1);
        this.V = new RectF();
        this.W = new Path();
    }

    @Override // kua, kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.d6));
        hashSet.add(Integer.valueOf(svb.a7));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.u8));
        hashSet.add(Integer.valueOf(svb.G8));
        hashSet.add(Integer.valueOf(svb.E8));
        hashSet.add(Integer.valueOf(svb.F8));
        hashSet.add(Integer.valueOf(svb.I5));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Paint paint;
        ay0 ay0Var = this.a0;
        v58 v58Var = ay0Var.u0;
        Rect rect = ay0Var.n;
        Rect rect2 = ay0Var.h;
        if (this.U) {
            return;
        }
        int visibility = v58Var.getVisibility();
        Paint paint2 = this.T;
        if (visibility != 0) {
            float f = ay0Var.h0;
            if (f < 1.0f && f > 0.0f) {
                paint2.setColor(svb.r1(ay0Var.S0, ay0Var.T));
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
        if (ay0Var.w == null || ul.Q1()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate((1.0f - ay0Var.h0) * rect.left, 0.0f);
            yy0 yy0Var = ay0Var.w;
            int W1 = ul.W1(ay0Var.h0, (getWidth() - rect.left) - rect.right, getWidth());
            getHeight();
            yy0Var.a(canvas, true, false, W1, 1.0f - ay0Var.h0);
            canvas.translate((1.0f - ay0Var.h0) * (-rect.left), 0.0f);
            z = true;
        }
        super.dispatchDraw(canvas);
        if (z) {
            canvas.restore();
        }
        if (v58Var.getVisibility() != 0) {
            paint2.setColor(svb.r1(ay0Var.S0, ay0Var.T));
            int i2 = rect2.left;
            if (i2 > 0) {
                paint = paint2;
                canvas.drawRect(0.0f, 0.0f, (1.0f - ay0Var.h0) * i2, getHeight(), paint);
            } else {
                paint = paint2;
            }
            if (rect2.top > 0) {
                canvas.drawRect(0.0f, 0.0f, getWidth(), (1.0f - ay0Var.h0) * rect2.top, paint);
            }
            if (rect2.bottom > 0) {
                float height = getHeight();
                float f2 = rect2.bottom;
                wx0 wx0Var = ay0Var.n0;
                canvas.drawRect(0.0f, height - (f2 * ((wx0Var == null || wx0Var.getTotalHeight() <= 0) ? 1.0f - ay0Var.h0 : 1.0f)), getWidth(), getHeight(), paint);
            }
            if (rect2.right > 0) {
                canvas.drawRect(ez6.B(1.0f, ay0Var.h0, rect2.right, getWidth()), 0.0f, getWidth(), getHeight(), paint);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ay0 ay0Var = this.a0;
        Rect rect = ay0Var.n;
        LaunchActivity launchActivity = LaunchActivity.H1;
        cz0 O = launchActivity != null ? launchActivity.O() : null;
        if (O != null && rect != null) {
            int i = (int) ((1.0f - ay0Var.h0) * ((int) O.H));
            if (motionEvent.getY() >= (getHeight() - rect.bottom) - i && motionEvent.getY() <= getHeight() - rect.bottom && !ul.Q1()) {
                return O.j(motionEvent.getX(), motionEvent.getY() - ((getHeight() - rect.bottom) - i), motionEvent.getAction());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        ay0 ay0Var = this.a0;
        Rect rect = ay0Var.n;
        Paint paint = ay0Var.P;
        xx0 xx0Var = ay0Var.Y;
        Drawable drawable = ay0Var.a0;
        if (this.U) {
            return;
        }
        super.draw(canvas);
        float f = ul.Q1() ? 0.0f : ay0Var.c;
        paint.setColor(ay0Var.a);
        paint.setAlpha((int) ((1.0f - ay0Var.h0) * (1.0f - (Math.min(0.5f, f) / 0.5f)) * paint.getAlpha()));
        canvas.save();
        float f2 = 1.0f - f;
        boolean Q1 = ul.Q1();
        rx0 rx0Var = ay0Var.x;
        float T1 = Q1 ? ul.T1(rx0Var.getTranslationY() + ul.M(12.0f), ul.m / 2.0f, ay0Var.c) : ul.T1(rx0Var.getTranslationY(), (a.getCurrentActionBarHeight() / 2.0f) + ul.m, f) + ul.M(12.0f);
        canvas.scale(f2, f2, getWidth() / 2.0f, T1);
        canvas.drawLine((getWidth() / 2.0f) - ul.M(16.0f), T1, (getWidth() / 2.0f) + ul.M(16.0f), T1, paint);
        canvas.restore();
        drawable.setAlpha((int) (xx0Var.getAlpha() * 255.0f));
        float translationY = xx0Var.getTranslationY() + xx0Var.getY() + xx0Var.getHeight();
        drawable.setBounds(rect.left, (int) translationY, getWidth() - rect.right, (int) (translationY + drawable.getIntrinsicHeight()));
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        ay0 ay0Var = this.a0;
        if (view != ay0Var.x || !ay0Var.j0 || ay0Var.l0 <= 0 || ay0Var.k0 <= 0) {
            z = false;
        } else {
            canvas.save();
            canvas.clipRect(view.getX(), view.getY(), view.getX() + ul.W1(ay0Var.i0, ay0Var.k0, view.getWidth()), view.getY() + ul.W1(ay0Var.i0, ay0Var.l0, view.getHeight()));
            z = true;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (z) {
            canvas.restore();
        }
        return drawChild;
    }

    @Override // iz0
    public RectF getRect() {
        rx0 rx0Var = this.a0.x;
        float left = rx0Var.getLeft();
        float translationY = rx0Var.getTranslationY() + ul.M(24.0f);
        float right = rx0Var.getRight();
        float height = getHeight();
        RectF rectF = this.V;
        rectF.set(left, translationY, right, height);
        return rectF;
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new tz((byte) 2));
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        ay0 ay0Var = this.a0;
        Paint paint = ay0Var.V;
        Paint paint2 = ay0Var.R;
        rx0 rx0Var = ay0Var.x;
        if (this.U) {
            return;
        }
        super.onDraw(canvas);
        if (ay0Var.u0.getVisibility() != 0) {
            canvas.save();
            yy0 yy0Var = ay0Var.w;
            if (yy0Var != null) {
                int width = getWidth();
                getHeight();
                canvas2 = canvas;
                yy0Var.a(canvas2, false, false, width, 1.0f - ay0Var.h0);
            } else {
                canvas2 = canvas;
            }
            if (!ay0Var.X) {
                int w0 = svb.w0(svb.d6, ay0Var.G);
                paint2.setColor(w0);
                ay0Var.E.setFlickerViewColor(w0);
                uw uwVar = ay0Var.Z0;
                if (uwVar != null) {
                    uwVar.b(ul.B(paint2.getColor()) <= 0.721f, false);
                    ay0Var.Z0.setBackgroundColor(paint2.getColor());
                }
            }
            RectF rectF = ul.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRect(rectF, ay0Var.Q);
            cz0 cz0Var = ay0Var.s;
            int i = cz0Var != null ? (int) cz0Var.H : 0;
            paint.setColor(ay0Var.S);
            float M = ul.M(16.0f) * (ul.Q1() ? 1.0f : 1.0f - ay0Var.c);
            rectF.set(ul.W1(ay0Var.h0, rx0Var.getLeft(), 0), ul.T1(rx0Var.getTranslationY(), 0.0f, ay0Var.c), rx0Var.getRight(), rx0Var.getTranslationY() + ul.M(24.0f) + M);
            canvas2.drawRoundRect(rectF, M, M, paint);
            rectF.set(ul.W1(ay0Var.h0, rx0Var.getLeft(), 0), rx0Var.getTranslationY() + ul.M(24.0f), ul.W1(ay0Var.h0, rx0Var.getRight(), getWidth()), getHeight() - i);
            canvas2.drawRect(rectF, paint2);
            canvas2.restore();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ay0 ay0Var = this.a0;
        rx0 rx0Var = ay0Var.x;
        if (motionEvent.getAction() != 0 || (motionEvent.getY() > ul.T1(rx0Var.getTranslationY() + ul.M(24.0f), 0.0f, ay0Var.c) && motionEvent.getX() <= rx0Var.getRight() && motionEvent.getX() >= rx0Var.getLeft())) {
            return super.onTouchEvent(motionEvent);
        }
        ay0Var.m(true);
        return true;
    }

    @Override // iz0
    public void setDrawingFromOverlay(boolean z) {
        if (this.U != z) {
            this.U = z;
            invalidate();
            ay0 ay0Var = this.a0;
            ay0Var.L();
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || !ay0Var.f0) {
                return;
            }
            launchActivity.D0(ay0Var.T);
        }
    }

    @Override // kua, kvb
    public final void updateColors() {
        int w0;
        ay0 ay0Var = this.a0;
        Paint paint = ay0Var.R;
        zx0 zx0Var = ay0Var.f;
        xx0 xx0Var = ay0Var.Y;
        nvb nvbVar = ay0Var.G;
        if (xx0Var == null || zx0Var == null) {
            return;
        }
        try {
            if (ay0Var.E == null || paint == null) {
                return;
            }
            if (!ay0Var.W) {
                int i = ay0Var.w0;
                if (i < 0) {
                    i = svb.d6;
                }
                int w02 = svb.w0(i, nvbVar);
                int i2 = ay0Var.S;
                if (w02 != i2) {
                    ay0Var.S = w02;
                    if ((xx0Var.getBackground() instanceof ColorDrawable) && ((ColorDrawable) xx0Var.getBackground()).getColor() == i2) {
                        xx0Var.setBackgroundColor(ay0Var.S);
                    }
                }
            }
            if (ay0Var.J0 && ay0Var.n0 != null && (w0 = svb.w0(svb.a7, nvbVar)) != ay0Var.T) {
                ay0Var.D(w0, false);
                ay0Var.J0 = true;
            }
            if (ay0Var.a == ay0Var.b) {
                int x0 = svb.x0(null, svb.xj, false);
                ay0Var.b = x0;
                ay0Var.a = x0;
            }
            int color = paint.getColor();
            if (!ay0Var.W) {
                color = (((((((((((color * 31) + svb.w0(svb.G6, nvbVar)) * 31) + svb.w0(svb.u8, nvbVar)) * 31) + svb.w0(svb.G8, nvbVar)) * 31) + svb.w0(svb.E8, nvbVar)) * 31) + svb.w0(svb.F8, nvbVar)) * 31) + svb.w0(svb.I5, nvbVar);
            }
            if (!ay0Var.K0 || color != ay0Var.L0) {
                ay0Var.K0 = true;
                ay0Var.L0 = color;
                ay0Var.F();
            }
            ay0Var.J();
            zx0Var.invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // iz0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        ay0 ay0Var = this.a0;
        rx0 rx0Var = ay0Var.x;
        float left = rx0Var.getLeft();
        float translationY = rx0Var.getTranslationY() + ul.M(24.0f);
        float right = rx0Var.getRight();
        float height = getHeight();
        RectF rectF3 = this.V;
        rectF3.set(left, translationY, right, height);
        ul.c2(f, rectF3, rectF, rectF2);
        canvas.save();
        this.W.rewind();
        float T1 = ul.T1(ul.M(16.0f) * (ul.Q1() ? 1.0f : 1.0f - ay0Var.c), ul.M(18.0f), f);
        this.W.addRoundRect(rectF2, T1, T1, Path.Direction.CW);
        canvas.clipPath(this.W);
        canvas.drawPaint(ay0Var.R);
        if (rx0Var != null) {
            canvas.save();
            canvas.translate(rectF2.left, (f * ul.M(51.0f)) + Math.max(rx0Var.getY(), rectF2.top));
            rx0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        return T1;
    }
}
