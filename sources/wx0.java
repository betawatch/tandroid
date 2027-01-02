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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class wx0 extends gla implements fz0 {
    public final Paint a0;
    public boolean b0;
    public final RectF c0;
    private final Path d0;
    public final /* synthetic */ xx0 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wx0(xx0 xx0Var, Context context) {
        super(context, null);
        this.e0 = xx0Var;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        this.a0 = new Paint(1);
        this.c0 = new RectF();
        this.d0 = new Path();
    }

    @Override // gla, xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.X5));
        hashSet.add(Integer.valueOf(eve.U6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.o8));
        hashSet.add(Integer.valueOf(eve.A8));
        hashSet.add(Integer.valueOf(eve.y8));
        hashSet.add(Integer.valueOf(eve.z8));
        hashSet.add(Integer.valueOf(eve.C5));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Paint paint;
        xx0 xx0Var = this.e0;
        q28 q28Var = xx0Var.x0;
        Rect rect = xx0Var.n;
        Rect rect2 = xx0Var.h;
        if (this.b0) {
            return;
        }
        int visibility = q28Var.getVisibility();
        Paint paint2 = this.a0;
        if (visibility != 0) {
            float f = xx0Var.k0;
            if (f < 1.0f && f > 0.0f) {
                paint2.setColor(eve.q1(xx0Var.V0, xx0Var.W));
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
        if (xx0Var.w == null || pm.S1()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate((1.0f - xx0Var.k0) * rect.left, 0.0f);
            uy0 uy0Var = xx0Var.w;
            int Y1 = pm.Y1(xx0Var.k0, (getWidth() - rect.left) - rect.right, getWidth());
            getHeight();
            uy0Var.a(canvas, true, false, Y1, 1.0f - xx0Var.k0);
            canvas.translate((1.0f - xx0Var.k0) * (-rect.left), 0.0f);
            z = true;
        }
        super.dispatchDraw(canvas);
        if (z) {
            canvas.restore();
        }
        if (q28Var.getVisibility() != 0) {
            paint2.setColor(eve.q1(xx0Var.V0, xx0Var.W));
            int i2 = rect2.left;
            if (i2 > 0) {
                paint = paint2;
                canvas.drawRect(0.0f, 0.0f, (1.0f - xx0Var.k0) * i2, getHeight(), paint);
            } else {
                paint = paint2;
            }
            if (rect2.top > 0) {
                canvas.drawRect(0.0f, 0.0f, getWidth(), (1.0f - xx0Var.k0) * rect2.top, paint);
            }
            if (rect2.bottom > 0) {
                float height = getHeight();
                float f2 = rect2.bottom;
                tx0 tx0Var = xx0Var.q0;
                canvas.drawRect(0.0f, height - (f2 * ((tx0Var == null || tx0Var.getTotalHeight() <= 0) ? 1.0f - xx0Var.k0 : 1.0f)), getWidth(), getHeight(), paint);
            }
            if (rect2.right > 0) {
                canvas.drawRect(s98.t(1.0f, xx0Var.k0, rect2.right, getWidth()), 0.0f, getWidth(), getHeight(), paint);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        xx0 xx0Var = this.e0;
        Rect rect = xx0Var.n;
        LaunchActivity launchActivity = LaunchActivity.N1;
        yy0 P = launchActivity != null ? launchActivity.P() : null;
        if (P != null && rect != null) {
            int i = (int) ((1.0f - xx0Var.k0) * ((int) P.K));
            if (motionEvent.getY() >= (getHeight() - rect.bottom) - i && motionEvent.getY() <= getHeight() - rect.bottom && !pm.S1()) {
                return P.j(motionEvent.getX(), motionEvent.getY() - ((getHeight() - rect.bottom) - i), motionEvent.getAction());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        xx0 xx0Var = this.e0;
        Rect rect = xx0Var.n;
        Paint paint = xx0Var.S;
        ux0 ux0Var = xx0Var.b0;
        Drawable drawable = xx0Var.d0;
        if (this.b0) {
            return;
        }
        super.draw(canvas);
        float f = pm.S1() ? 0.0f : xx0Var.c;
        paint.setColor(xx0Var.a);
        paint.setAlpha((int) ((1.0f - xx0Var.k0) * (1.0f - (Math.min(0.5f, f) / 0.5f)) * paint.getAlpha()));
        canvas.save();
        float f2 = 1.0f - f;
        boolean S1 = pm.S1();
        px0 px0Var = xx0Var.x;
        float V1 = S1 ? pm.V1(px0Var.getTranslationY() + pm.M(12.0f), pm.m / 2.0f, xx0Var.c) : pm.V1(px0Var.getTranslationY(), (a.getCurrentActionBarHeight() / 2.0f) + pm.m, f) + pm.M(12.0f);
        canvas.scale(f2, f2, getWidth() / 2.0f, V1);
        canvas.drawLine((getWidth() / 2.0f) - pm.M(16.0f), V1, (getWidth() / 2.0f) + pm.M(16.0f), V1, paint);
        canvas.restore();
        drawable.setAlpha((int) (ux0Var.getAlpha() * 255.0f));
        float translationY = ux0Var.getTranslationY() + ux0Var.getY() + ux0Var.getHeight();
        drawable.setBounds(rect.left, (int) translationY, getWidth() - rect.right, (int) (translationY + drawable.getIntrinsicHeight()));
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        xx0 xx0Var = this.e0;
        if (view != xx0Var.x || !xx0Var.m0 || xx0Var.o0 <= 0 || xx0Var.n0 <= 0) {
            z = false;
        } else {
            canvas.save();
            canvas.clipRect(view.getX(), view.getY(), view.getX() + pm.Y1(xx0Var.l0, xx0Var.n0, view.getWidth()), view.getY() + pm.Y1(xx0Var.l0, xx0Var.o0, view.getHeight()));
            z = true;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (z) {
            canvas.restore();
        }
        return drawChild;
    }

    @Override // fz0
    public RectF getRect() {
        px0 px0Var = this.e0.x;
        float left = px0Var.getLeft();
        float translationY = px0Var.getTranslationY() + pm.M(24.0f);
        float right = px0Var.getRight();
        float height = getHeight();
        RectF rectF = this.c0;
        rectF.set(left, translationY, right, height);
        return rectF;
    }

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new j00((byte) 2));
    }

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        xx0 xx0Var = this.e0;
        Paint paint = xx0Var.Y;
        Paint paint2 = xx0Var.U;
        px0 px0Var = xx0Var.x;
        if (this.b0) {
            return;
        }
        super.onDraw(canvas);
        if (xx0Var.x0.getVisibility() != 0) {
            canvas.save();
            uy0 uy0Var = xx0Var.w;
            if (uy0Var != null) {
                int width = getWidth();
                getHeight();
                canvas2 = canvas;
                uy0Var.a(canvas2, false, false, width, 1.0f - xx0Var.k0);
            } else {
                canvas2 = canvas;
            }
            if (!xx0Var.a0) {
                int u0 = eve.u0(eve.X5, xx0Var.J);
                paint2.setColor(u0);
                xx0Var.H.setFlickerViewColor(u0);
                hx hxVar = xx0Var.c1;
                if (hxVar != null) {
                    hxVar.b(pm.B(paint2.getColor()) <= 0.721f, false);
                    xx0Var.c1.setBackgroundColor(paint2.getColor());
                }
            }
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRect(rectF, xx0Var.T);
            yy0 yy0Var = xx0Var.s;
            int i = yy0Var != null ? (int) yy0Var.K : 0;
            paint.setColor(xx0Var.V);
            float M = pm.M(16.0f) * (pm.S1() ? 1.0f : 1.0f - xx0Var.c);
            rectF.set(pm.Y1(xx0Var.k0, px0Var.getLeft(), 0), pm.V1(px0Var.getTranslationY(), 0.0f, xx0Var.c), px0Var.getRight(), px0Var.getTranslationY() + pm.M(24.0f) + M);
            canvas2.drawRoundRect(rectF, M, M, paint);
            rectF.set(pm.Y1(xx0Var.k0, px0Var.getLeft(), 0), px0Var.getTranslationY() + pm.M(24.0f), pm.Y1(xx0Var.k0, px0Var.getRight(), getWidth()), getHeight() - i);
            canvas2.drawRect(rectF, paint2);
            canvas2.restore();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xx0 xx0Var = this.e0;
        px0 px0Var = xx0Var.x;
        if (motionEvent.getAction() != 0 || (motionEvent.getY() > pm.V1(px0Var.getTranslationY() + pm.M(24.0f), 0.0f, xx0Var.c) && motionEvent.getX() <= px0Var.getRight() && motionEvent.getX() >= px0Var.getLeft())) {
            return super.onTouchEvent(motionEvent);
        }
        xx0Var.m(true);
        return true;
    }

    @Override // fz0
    public void setDrawingFromOverlay(boolean z) {
        if (this.b0 != z) {
            this.b0 = z;
            invalidate();
            xx0 xx0Var = this.e0;
            xx0Var.L();
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity == null || !xx0Var.i0) {
                return;
            }
            launchActivity.E0(xx0Var.W);
        }
    }

    @Override // gla, xue
    public final void updateColors() {
        int u0;
        xx0 xx0Var = this.e0;
        Paint paint = xx0Var.U;
        wx0 wx0Var = xx0Var.f;
        ux0 ux0Var = xx0Var.b0;
        ave aveVar = xx0Var.J;
        if (ux0Var == null || wx0Var == null) {
            return;
        }
        try {
            if (xx0Var.H == null || paint == null) {
                return;
            }
            if (!xx0Var.Z) {
                int i = xx0Var.z0;
                if (i < 0) {
                    i = eve.X5;
                }
                int u02 = eve.u0(i, aveVar);
                int i2 = xx0Var.V;
                if (u02 != i2) {
                    xx0Var.V = u02;
                    if ((ux0Var.getBackground() instanceof ColorDrawable) && ((ColorDrawable) ux0Var.getBackground()).getColor() == i2) {
                        ux0Var.setBackgroundColor(xx0Var.V);
                    }
                }
            }
            if (xx0Var.M0 && xx0Var.q0 != null && (u0 = eve.u0(eve.U6, aveVar)) != xx0Var.W) {
                xx0Var.D(u0, false);
                xx0Var.M0 = true;
            }
            if (xx0Var.a == xx0Var.b) {
                int v0 = eve.v0(null, eve.rj, false);
                xx0Var.b = v0;
                xx0Var.a = v0;
            }
            int color = paint.getColor();
            if (!xx0Var.Z) {
                color = (((((((((((color * 31) + eve.u0(eve.A6, aveVar)) * 31) + eve.u0(eve.o8, aveVar)) * 31) + eve.u0(eve.A8, aveVar)) * 31) + eve.u0(eve.y8, aveVar)) * 31) + eve.u0(eve.z8, aveVar)) * 31) + eve.u0(eve.C5, aveVar);
            }
            if (!xx0Var.N0 || color != xx0Var.O0) {
                xx0Var.N0 = true;
                xx0Var.O0 = color;
                xx0Var.F();
            }
            xx0Var.J();
            wx0Var.invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // fz0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        xx0 xx0Var = this.e0;
        px0 px0Var = xx0Var.x;
        float left = px0Var.getLeft();
        float translationY = px0Var.getTranslationY() + pm.M(24.0f);
        float right = px0Var.getRight();
        float height = getHeight();
        RectF rectF3 = this.c0;
        rectF3.set(left, translationY, right, height);
        pm.e2(f, rectF3, rectF, rectF2);
        canvas.save();
        this.d0.rewind();
        float V1 = pm.V1(pm.M(16.0f) * (pm.S1() ? 1.0f : 1.0f - xx0Var.c), pm.M(18.0f), f);
        this.d0.addRoundRect(rectF2, V1, V1, Path.Direction.CW);
        canvas.clipPath(this.d0);
        canvas.drawPaint(xx0Var.U);
        if (px0Var != null) {
            canvas.save();
            canvas.translate(rectF2.left, (f * pm.M(51.0f)) + Math.max(px0Var.getY(), rectF2.top));
            px0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        return V1;
    }
}
