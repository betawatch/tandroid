// default package

import android.animation.ValueAnimator;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.os.SystemClock;
import android.view.Display;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wv9 extends FrameLayout {
    public float E;
    public int F;
    public boolean G;
    public boolean H;
    public int I;
    public float J;
    public final Paint K;
    public boolean L;
    public float M;
    public float N;
    public boolean O;
    public final /* synthetic */ xv9 P;
    public final Paint a;
    public final Paint b;
    public BlurMaskFilter c;
    public final RectF d;
    public final Rect e;
    public final Point f;
    public final int h;
    public VelocityTracker n;
    public final OverScroller r;
    public final vv9 s;
    public final int w;
    public final int x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv9(xv9 xv9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.P = xv9Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.d = new RectF();
        this.e = new Rect();
        this.f = new Point();
        this.s = new vv9(this, (byte) 1);
        this.K = new Paint(1);
        setWillNotDraw(false);
        paint.setColor(-14933463);
        this.h = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
        this.r = new OverScroller(launchActivity);
        this.w = ViewConfiguration.get(launchActivity).getScaledMinimumFlingVelocity();
        this.x = ViewConfiguration.get(launchActivity).getScaledMaximumFlingVelocity();
    }

    public final void a(float f, long j, ev9 ev9Var) {
        float max = Math.max(-f(), f);
        b();
        xv9 xv9Var = this.P;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(xv9Var.i0 + xv9Var.j0, max);
        xv9Var.k0 = ofFloat;
        ofFloat.setDuration(j);
        xv9Var.k0.setInterpolator(q53.h);
        xv9Var.k0.addUpdateListener(new w79(this, (byte) 11));
        xv9Var.k0.addListener(new pw(this, ev9Var, (byte) 10));
        xv9Var.k0.start();
    }

    public final void b() {
        xv9 xv9Var = this.P;
        tua tuaVar = xv9Var.l0;
        if (tuaVar != null) {
            xv9Var.l0 = null;
            tuaVar.d();
        }
        OverScroller overScroller = this.r;
        if (!overScroller.isFinished()) {
            overScroller.abortAnimation();
            removeCallbacks(this.s);
        }
        ValueAnimator valueAnimator = xv9Var.k0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            xv9Var.k0 = null;
        }
    }

    public final int c(MotionEvent motionEvent) {
        xv9 xv9Var = this.P;
        if (xv9Var.T && motionEvent.getPointerCount() >= 2) {
            return 3;
        }
        float rawY = motionEvent.getRawY() - this.E;
        if (Math.abs(rawY) <= this.h || Math.abs(rawY) <= Math.abs(motionEvent.getX() - this.y)) {
            return 0;
        }
        return xv9Var.T ? 2 : 1;
    }

    public final void d(Canvas canvas) {
        xv9 xv9Var = this.P;
        float f = xv9Var.U;
        if (f < 1.0f) {
            float g = g();
            float min = Math.min(1.0f, g / Math.max(1, xv9Var.R.b)) * xv9Var.g0;
            float width = getWidth();
            float height = getHeight() + xv9Var.g0;
            RectF rectF = this.d;
            rectF.set(0.0f, g, width, height);
            canvas.drawRoundRect(rectF, min, min, this.a);
            if ((xv9Var.z0 != 0 || xv9Var.A0 != 0) && Build.VERSION.SDK_INT >= 28) {
                float f2 = xv9Var.j0 * 0.5f;
                Rect rect = this.e;
                rectF.set(rect.left, rect.top + f2, rect.right, rect.bottom + f2);
                BlurMaskFilter blurMaskFilter = this.c;
                Paint paint = this.b;
                if (blurMaskFilter == null) {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(gl.M(36.0f), BlurMaskFilter.Blur.NORMAL);
                    this.c = blurMaskFilter2;
                    paint.setMaskFilter(blurMaskFilter2);
                }
                paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, xv9Var.z0 | (-16777216), xv9Var.A0 | (-16777216), Shader.TileMode.CLAMP));
                paint.setAlpha((int) ((1.0f - f) * (Color.alpha(xv9Var.z0) / 255.0f) * 176.0f));
                canvas.drawRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), paint);
            }
        }
        if (f > 0.0f) {
            canvas.drawColor(yn2.o(-16777216, (int) (f * 255.0f)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        uv9 uv9Var;
        xv9 xv9Var = this.P;
        wv9 wv9Var = xv9Var.f;
        if (Build.VERSION.SDK_INT >= 31 && (uv9Var = xv9Var.s) != null && wv9Var != null) {
            uv9Var.a(wv9Var.getWidth(), wv9Var.getHeight());
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        this.F = 0;
        xv9 xv9Var = this.P;
        TextureView textureView = xv9Var.n;
        int height = textureView.getHeight();
        if (!xv9Var.g() || height <= 0 || xv9Var.c0 <= xv9Var.b0) {
            textureView.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(q53.f).start();
            xv9Var.j();
            return;
        }
        float scaleX = textureView.getScaleX();
        float f = height;
        float f2 = f * scaleX;
        boolean z = Math.abs(f2 - xv9Var.c0) < Math.abs(f2 - xv9Var.b0);
        float f3 = (z ? xv9Var.c0 : xv9Var.b0) / f;
        float width = textureView.getWidth() / 2.0f;
        float f4 = f / 2.0f;
        float f5 = 1.0f - scaleX;
        textureView.setTranslationX(((textureView.getPivotX() - width) * f5) + textureView.getTranslationX());
        textureView.setTranslationY(((textureView.getPivotY() - f4) * f5) + textureView.getTranslationY());
        textureView.setPivotX(width);
        textureView.setPivotY(f4);
        ValueAnimator valueAnimator = xv9Var.Y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            xv9Var.Y = null;
        }
        xv9Var.W = z;
        textureView.animate().scaleX(f3).scaleY(f3).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(q53.f).withEndAction(new a88((byte) 8, (Object) this, z)).start();
        xv9Var.j();
    }

    public final float f() {
        return Math.max(1, this.P.e0);
    }

    public final int g() {
        return Math.max(0, Math.round(Math.min(0.0f, this.P.i0) + r2.e0));
    }

    public final boolean h(float f) {
        return !this.P.T && f < ((float) g());
    }

    public final void i() {
        this.F = 0;
        xv9 xv9Var = this.P;
        xv9Var.j0 = 0.0f;
        xv9Var.F.setTranslationY(0.0f);
        FrameLayout frameLayout = xv9Var.h;
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(0.0f);
        TextureView textureView = xv9Var.n;
        textureView.animate().cancel();
        textureView.setScaleX(1.0f);
        textureView.setScaleY(1.0f);
        textureView.setTranslationX(0.0f);
        textureView.setTranslationY(0.0f);
        this.L = false;
        if (xv9Var.Y == null) {
            float f = xv9Var.X;
            boolean z = xv9Var.W;
            if (f != (z ? 1.0f : 0.0f)) {
                xv9Var.X = z ? 1.0f : 0.0f;
                requestLayout();
            }
        }
    }

    public final void j(float f) {
        float max = Math.max(-f(), f);
        xv9 xv9Var = this.P;
        float f2 = xv9Var.i0;
        if (f2 != max) {
            float max2 = Math.max(0.0f, Math.min(1.0f, (-f2) / f()));
            xv9Var.i0 = max;
            setTranslationY(Math.max(0.0f, max));
            xv9Var.u();
            if (max2 != Math.max(0.0f, Math.min(1.0f, (-xv9Var.i0) / f()))) {
                requestLayout();
                invalidate();
                xv9Var.t();
            }
        }
    }

    public final void k(float f) {
        float f2 = -f();
        float min = Math.min(0.0f, f - f2);
        j(Math.max(f2, f));
        xv9 xv9Var = this.P;
        if (xv9Var.j0 != min) {
            xv9Var.j0 = min;
            if (xv9Var.T) {
                return;
            }
            float f3 = min * 0.5f;
            xv9Var.F.setTranslationY(f3);
            xv9Var.h.setTranslationY(f3);
            invalidate();
        }
    }

    public final void l(float f, float f2, float f3) {
        b();
        xv9 xv9Var = this.P;
        tua tuaVar = new tua(new wm4(xv9Var.i0 + xv9Var.j0));
        tuaVar.m = pp1.j(f, f3, 1.0f);
        tuaVar.a = f2;
        tuaVar.f(1.0f);
        tuaVar.b(new s10(this, (byte) 14));
        tuaVar.a(new a32(this, f, (byte) 1));
        xv9Var.l0 = tuaVar;
        tuaVar.h();
    }

    public final void m(int i, MotionEvent motionEvent) {
        xv9 xv9Var = this.P;
        FrameLayout frameLayout = xv9Var.h;
        TextureView textureView = xv9Var.n;
        this.F = i;
        if (i == 1) {
            b();
            this.E = motionEvent.getRawY() - (xv9Var.i0 + xv9Var.j0);
            VelocityTracker velocityTracker = this.n;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.n = velocityTracker;
            }
            velocityTracker.clear();
            return;
        }
        if (i == 2) {
            this.E = motionEvent.getRawY();
            return;
        }
        if (i == 3) {
            this.J = Math.max(1.0f, (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0)));
            this.M = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
            this.N = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
            textureView.animate().cancel();
            textureView.setPivotX((this.M - frameLayout.getLeft()) - textureView.getLeft());
            textureView.setPivotY((this.N - frameLayout.getTop()) - textureView.getTop());
            frameLayout.setTranslationY(0.0f);
            gl.r(xv9Var.q0);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        uv9 uv9Var;
        super.onDescendantInvalidated(view, view2);
        xv9 xv9Var = this.P;
        if (view2 == xv9Var.n) {
            if (xv9Var.F0 >= 0) {
                float min = Math.min(1.0f, (SystemClock.uptimeMillis() - xv9Var.F0) / 600.0f);
                float cos = ((float) (Math.cos((min + 1.0f) * 3.141592653589793d) / 2.0d)) + 0.5f;
                xv9Var.z0 = yn2.f(cos, xv9Var.B0, xv9Var.D0);
                xv9Var.A0 = yn2.f(cos, xv9Var.C0, xv9Var.E0);
                if (min >= 1.0f) {
                    xv9Var.F0 = -1L;
                }
                invalidate();
            }
            wv9 wv9Var = xv9Var.f;
            if (Build.VERSION.SDK_INT < 31 || (uv9Var = xv9Var.s) == null || wv9Var == null) {
                return;
            }
            uv9Var.a(wv9Var.getWidth(), wv9Var.getHeight());
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        d(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int c;
        xv9 xv9Var = this.P;
        if (!xv9Var.J0 && !xv9Var.K.I && xv9Var.V == null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.y = motionEvent.getX();
                this.E = motionEvent.getRawY();
                this.F = 0;
                this.G = h(motionEvent.getY());
                if (!this.r.isFinished()) {
                    b();
                    m(1, motionEvent);
                    return true;
                }
                if (this.G) {
                    return true;
                }
            } else if ((actionMasked == 2 || actionMasked == 5) && this.F == 0 && (c = c(motionEvent)) != 0) {
                m(c, motionEvent);
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        xv9 xv9Var = this.P;
        LinearLayout linearLayout = xv9Var.G;
        kqa kqaVar = xv9Var.F;
        TextureView textureView = xv9Var.n;
        UndoView undoView = xv9Var.J;
        lt5 lt5Var = xv9Var.R;
        FrameLayout frameLayout = xv9Var.h;
        Rect rect = this.e;
        frameLayout.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.L) {
            this.L = false;
            textureView.setScaleX(1.0f);
            textureView.setScaleY(1.0f);
        }
        View view = xv9Var.y;
        view.layout(0, 0, i5, view.getMeasuredHeight());
        View view2 = xv9Var.E;
        view2.layout(0, i6 - view2.getMeasuredHeight(), i5, i6);
        int i7 = lt5Var.a;
        kqaVar.layout(i7, this.I, kqaVar.getMeasuredWidth() + i7, kqaVar.getMeasuredHeight() + this.I);
        int M = (i6 - lt5Var.d) - gl.M(8.0f);
        int measuredHeight = M - linearLayout.getMeasuredHeight();
        linearLayout.layout(i7, measuredHeight, linearLayout.getMeasuredWidth() + i7, M);
        int M2 = measuredHeight - gl.M(8.0f);
        undoView.layout(gl.M(8.0f) + i7, M2 - undoView.getMeasuredHeight(), undoView.getMeasuredWidth() + gl.M(8.0f) + i7, M2);
        xv9Var.K.layout(0, 0, i5, i6);
        frameLayout.invalidateOutline();
        if (this.O) {
            this.O = false;
            if (xv9Var.T) {
                setAlpha(0.0f);
                animate().alpha(1.0f).setDuration(180L).withEndAction(new ev9(xv9Var, (byte) 8)).start();
            } else {
                j(getHeight() - xv9Var.e0);
                a(0.0f, 350L, null);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        xv9 xv9Var = this.P;
        FrameLayout frameLayout = xv9Var.h;
        tqa tqaVar = xv9Var.K;
        kqa kqaVar = xv9Var.F;
        Display defaultDisplay = xv9Var.a.getWindowManager().getDefaultDisplay();
        Point point = this.f;
        defaultDisplay.getRealSize(point);
        boolean z = point.x > point.y;
        if (xv9Var.S != z || !this.H) {
            boolean z2 = this.H;
            xv9Var.S = z;
            this.H = true;
            b();
            i();
            xv9Var.i0 = 0.0f;
            setTranslationY(0.0f);
            setAlpha(1.0f);
            tqaVar.a(false);
            if (z2 && !gl.P1() && xv9Var.S == xv9Var.h() && !xv9Var.T) {
                xv9Var.m(true, false);
            }
            if (!xv9Var.g()) {
                xv9Var.a0 = false;
                gl.r(xv9Var.Z);
                xv9Var.l(false, false);
            }
            xv9Var.k(true, false);
            xv9Var.r();
            xv9Var.t();
            invalidate();
        }
        lt5 lt5Var = xv9Var.R;
        int i3 = lt5Var.a;
        int i4 = lt5Var.d;
        int i5 = lt5Var.b;
        int i6 = (size - i3) - lt5Var.c;
        float f = xv9Var.U;
        kqaVar.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), 0);
        xv9Var.G.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(92.0f), TLObject.FLAG_30));
        xv9Var.J.measure(yo8.f(16.0f, i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
        tqaVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        xv9Var.y.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(64.0f) + kqaVar.getMeasuredHeight() + i5, TLObject.FLAG_30));
        xv9Var.E.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(164.0f) + i4, TLObject.FLAG_30));
        View backButton = kqaVar.getBackButton();
        if (backButton != null && backButton.getHeight() > 0) {
            int left = backButton.getLeft();
            int height = backButton.getHeight() / 2;
            int top = left - backButton.getTop();
            xv9Var.h0 = kqaVar.getMeasuredHeight() - backButton.getBottom();
            if (xv9Var.f0 != top || xv9Var.g0 != height + left) {
                xv9Var.f0 = top;
                xv9Var.g0 = height + left;
                invalidate();
            }
        } else if (xv9Var.g0 == 0) {
            xv9Var.g0 = gl.M(29.0f);
            post(new vv9(this, (byte) 0));
        }
        float M = i6 - (gl.M(7.0f) << 1);
        float f2 = xv9Var.t0;
        if (f2 <= 0.0f) {
            f2 = 1.7777778f;
        }
        xv9Var.e0 = Math.max(i5, size2 - ((gl.M(8.0f) + (gl.M(92.0f) + (gl.M(16.0f) + (((gl.M(7.0f) + (kqaVar.getMeasuredHeight() + xv9Var.f0)) - xv9Var.h0) + Math.min(Math.round(M / f2), (int) (size2 * 0.45f)))))) + i4));
        xv9Var.d0 = Math.max(g() + xv9Var.f0, i5);
        this.I = Math.round(gl.V1(f, r10, i5));
        int M2 = gl.M(7.0f) + lt5Var.a;
        int M3 = (gl.M(7.0f) + (kqaVar.getMeasuredHeight() + xv9Var.d0)) - xv9Var.h0;
        int round = Math.round(gl.V1(f, M2, 0));
        int round2 = Math.round(gl.V1(f, M3, 0));
        int round3 = Math.round(gl.V1(f, M2 + r8, size));
        int round4 = Math.round(gl.V1(f, M3 + r9, size2));
        Rect rect = this.e;
        rect.set(round, round2, round3, round4);
        float f3 = xv9Var.t0;
        float f4 = f3 > 0.0f ? f3 : 1.7777778f;
        float min = Math.min(rect.width() / f4, rect.height());
        float max = Math.max(rect.width() / f4, rect.height());
        xv9Var.b0 = min;
        xv9Var.c0 = max;
        float S1 = gl.S1(min, max, xv9Var.X);
        int round5 = Math.round(S1);
        int round6 = Math.round(S1 * f4);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) xv9Var.n.getLayoutParams();
        if (layoutParams.width != round6 || layoutParams.height != round5) {
            layoutParams.width = round6;
            layoutParams.height = round5;
            frameLayout.forceLayout();
        }
        frameLayout.measure(View.MeasureSpec.makeMeasureSpec(rect.width(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(rect.height(), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f;
        int c;
        xv9 xv9Var = this.P;
        FrameLayout frameLayout = xv9Var.h;
        TextureView textureView = xv9Var.n;
        if (!xv9Var.J0) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.y = motionEvent.getX();
                this.E = motionEvent.getRawY();
                this.F = 0;
                this.G = h(motionEvent.getY());
                return true;
            }
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6 && this.F == 3) {
                                e();
                                return true;
                            }
                        }
                    }
                }
                if (this.F == 0 && !this.G && (c = c(motionEvent)) != 0) {
                    m(c, motionEvent);
                }
                int i = this.F;
                if (i == 1) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setLocation(motionEvent.getRawX(), motionEvent.getRawY());
                    this.n.addMovement(obtain);
                    obtain.recycle();
                    k(motionEvent.getRawY() - this.E);
                    return true;
                }
                if (i == 2) {
                    frameLayout.setTranslationY(motionEvent.getRawY() - this.E);
                    return true;
                }
                if (i == 3 && motionEvent.getPointerCount() >= 2) {
                    float height = (!xv9Var.g() || textureView.getHeight() <= 0) ? 1.0f : xv9Var.b0 / textureView.getHeight();
                    float max = Math.max(0.5f * height, Math.min(height * 4.0f, ((float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0))) / this.J));
                    textureView.setScaleX(max);
                    textureView.setScaleY(max);
                    textureView.setTranslationX(((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f) - this.M);
                    textureView.setTranslationY(((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f) - this.N);
                }
            }
            boolean z = motionEvent.getActionMasked() == 1;
            int i2 = this.F;
            if (i2 == 1) {
                this.n.computeCurrentVelocity(1000);
                float yVelocity = this.n.getYVelocity();
                int height2 = getHeight() - xv9Var.e0;
                if (xv9Var.i0 < 0.0f) {
                    float f2 = f();
                    if (!z || Math.abs(yVelocity) < this.w) {
                        f = 0.0f;
                    } else {
                        f = Math.max(-r4, Math.min(this.x, yVelocity));
                    }
                    if (xv9Var.j0 < 0.0f) {
                        l(-f2, 0.0f, 380.0f);
                    } else {
                        b();
                        int round = Math.round(xv9Var.i0);
                        int round2 = Math.round(f);
                        float f3 = -f2;
                        int round3 = Math.round(f3);
                        OverScroller overScroller = this.r;
                        overScroller.fling(0, round, 0, round2, 0, 0, round3, 0);
                        if (overScroller.getFinalY() > f3) {
                            if (xv9Var.e0 + overScroller.getFinalY() < a.getCurrentActionBarHeight() + xv9Var.R.b) {
                                overScroller.abortAnimation();
                                l(f3, f, 180.0f);
                            }
                        }
                        postOnAnimation(this.s);
                    }
                } else if (!z || (yVelocity <= gl.M(700.0f) && (xv9Var.i0 <= height2 / 3.0f || yVelocity <= (-gl.M(300.0f))))) {
                    a(0.0f, 250L, null);
                } else {
                    xv9Var.dismiss();
                }
            } else if (i2 == 2) {
                if (!z || Math.abs(frameLayout.getTranslationY()) <= gl.M(120.0f)) {
                    frameLayout.animate().translationY(0.0f).setDuration(200L).setInterpolator(q53.f).start();
                } else {
                    xv9Var.m(false, true);
                    xv9Var.a.setRequestedOrientation(-1);
                }
            } else if (i2 == 3) {
                e();
            } else if (z && this.G && h(motionEvent.getY())) {
                xv9Var.dismiss();
            } else if (z && xv9Var.T) {
                xv9Var.k(!xv9Var.n0, true);
            }
            this.F = 0;
            return true;
        }
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        xv9 xv9Var = this.P;
        if (xv9Var.n != null) {
            xv9Var.v();
        }
    }
}
