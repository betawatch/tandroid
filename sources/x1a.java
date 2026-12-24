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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class x1a extends FrameLayout {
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
    public final /* synthetic */ y1a P;
    public final Paint a;
    public final Paint b;
    public BlurMaskFilter c;
    public final RectF d;
    public final Rect e;
    public final Point f;
    public final int h;
    public VelocityTracker n;
    public final OverScroller r;
    public final w1a s;
    public final int w;
    public final int x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1a(y1a y1aVar, LaunchActivity launchActivity) {
        super(launchActivity);
        this.P = y1aVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.d = new RectF();
        this.e = new Rect();
        this.f = new Point();
        this.s = new w1a(this, (byte) 1);
        this.K = new Paint(1);
        setWillNotDraw(false);
        paint.setColor(-14933463);
        this.h = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
        this.r = new OverScroller(launchActivity);
        this.w = ViewConfiguration.get(launchActivity).getScaledMinimumFlingVelocity();
        this.x = ViewConfiguration.get(launchActivity).getScaledMaximumFlingVelocity();
    }

    public final void a(float f, long j, f1a f1aVar) {
        float max = Math.max(-f(), f);
        b();
        y1a y1aVar = this.P;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(y1aVar.i0 + y1aVar.j0, max);
        y1aVar.k0 = ofFloat;
        ofFloat.setDuration(j);
        y1aVar.k0.setInterpolator(a73.h);
        y1aVar.k0.addUpdateListener(new s39(this, (byte) 18));
        y1aVar.k0.addListener(new nx(this, f1aVar, (byte) 10));
        y1aVar.k0.start();
    }

    public final void b() {
        y1a y1aVar = this.P;
        l1b l1bVar = y1aVar.l0;
        if (l1bVar != null) {
            y1aVar.l0 = null;
            l1bVar.d();
        }
        OverScroller overScroller = this.r;
        if (!overScroller.isFinished()) {
            overScroller.abortAnimation();
            removeCallbacks(this.s);
        }
        ValueAnimator valueAnimator = y1aVar.k0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            y1aVar.k0 = null;
        }
    }

    public final int c(MotionEvent motionEvent) {
        y1a y1aVar = this.P;
        if (y1aVar.T && motionEvent.getPointerCount() >= 2) {
            return 3;
        }
        float rawY = motionEvent.getRawY() - this.E;
        if (Math.abs(rawY) <= this.h || Math.abs(rawY) <= Math.abs(motionEvent.getX() - this.y)) {
            return 0;
        }
        return y1aVar.T ? 2 : 1;
    }

    public final void d(Canvas canvas) {
        y1a y1aVar = this.P;
        float f = y1aVar.U;
        if (f < 1.0f) {
            float g = g();
            float min = Math.min(1.0f, g / Math.max(1, y1aVar.R.b)) * y1aVar.g0;
            float width = getWidth();
            float height = getHeight() + y1aVar.g0;
            RectF rectF = this.d;
            rectF.set(0.0f, g, width, height);
            canvas.drawRoundRect(rectF, min, min, this.a);
            if ((y1aVar.z0 != 0 || y1aVar.A0 != 0) && Build.VERSION.SDK_INT >= 28) {
                float f2 = y1aVar.j0 * 0.5f;
                Rect rect = this.e;
                rectF.set(rect.left, rect.top + f2, rect.right, rect.bottom + f2);
                BlurMaskFilter blurMaskFilter = this.c;
                Paint paint = this.b;
                if (blurMaskFilter == null) {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(bm.M(36.0f), BlurMaskFilter.Blur.NORMAL);
                    this.c = blurMaskFilter2;
                    paint.setMaskFilter(blurMaskFilter2);
                }
                paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, y1aVar.z0 | (-16777216), y1aVar.A0 | (-16777216), Shader.TileMode.CLAMP));
                paint.setAlpha((int) ((1.0f - f) * (Color.alpha(y1aVar.z0) / 255.0f) * 176.0f));
                canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
            }
        }
        if (f > 0.0f) {
            canvas.drawColor(fp2.p(-16777216, (int) (f * 255.0f)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        v1a v1aVar;
        y1a y1aVar = this.P;
        x1a x1aVar = y1aVar.f;
        if (Build.VERSION.SDK_INT >= 31 && (v1aVar = y1aVar.s) != null && x1aVar != null) {
            v1aVar.a(x1aVar.getWidth(), x1aVar.getHeight());
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        this.F = 0;
        y1a y1aVar = this.P;
        TextureView textureView = y1aVar.n;
        int height = textureView.getHeight();
        if (!y1aVar.g() || height <= 0 || y1aVar.c0 <= y1aVar.b0) {
            textureView.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(a73.f).start();
            y1aVar.j();
            return;
        }
        float scaleX = textureView.getScaleX();
        float f = height;
        float f2 = f * scaleX;
        boolean z = Math.abs(f2 - y1aVar.c0) < Math.abs(f2 - y1aVar.b0);
        float f3 = (z ? y1aVar.c0 : y1aVar.b0) / f;
        float width = textureView.getWidth() / 2.0f;
        float f4 = f / 2.0f;
        float f5 = 1.0f - scaleX;
        textureView.setTranslationX(((textureView.getPivotX() - width) * f5) + textureView.getTranslationX());
        textureView.setTranslationY(((textureView.getPivotY() - f4) * f5) + textureView.getTranslationY());
        textureView.setPivotX(width);
        textureView.setPivotY(f4);
        ValueAnimator valueAnimator = y1aVar.Y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            y1aVar.Y = null;
        }
        y1aVar.W = z;
        textureView.animate().scaleX(f3).scaleY(f3).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(a73.f).withEndAction(new n68((byte) 9, (Object) this, z)).start();
        y1aVar.j();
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
        y1a y1aVar = this.P;
        y1aVar.j0 = 0.0f;
        y1aVar.F.setTranslationY(0.0f);
        FrameLayout frameLayout = y1aVar.h;
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(0.0f);
        TextureView textureView = y1aVar.n;
        textureView.animate().cancel();
        textureView.setScaleX(1.0f);
        textureView.setScaleY(1.0f);
        textureView.setTranslationX(0.0f);
        textureView.setTranslationY(0.0f);
        this.L = false;
        if (y1aVar.Y == null) {
            float f = y1aVar.X;
            boolean z = y1aVar.W;
            if (f != (z ? 1.0f : 0.0f)) {
                y1aVar.X = z ? 1.0f : 0.0f;
                requestLayout();
            }
        }
    }

    public final void j(float f) {
        float max = Math.max(-f(), f);
        y1a y1aVar = this.P;
        float f2 = y1aVar.i0;
        if (f2 != max) {
            float max2 = Math.max(0.0f, Math.min(1.0f, (-f2) / f()));
            y1aVar.i0 = max;
            setTranslationY(Math.max(0.0f, max));
            y1aVar.u();
            if (max2 != Math.max(0.0f, Math.min(1.0f, (-y1aVar.i0) / f()))) {
                requestLayout();
                invalidate();
                y1aVar.t();
            }
        }
    }

    public final void k(float f) {
        float f2 = -f();
        float min = Math.min(0.0f, f - f2);
        j(Math.max(f2, f));
        y1a y1aVar = this.P;
        if (y1aVar.j0 != min) {
            y1aVar.j0 = min;
            if (y1aVar.T) {
                return;
            }
            float f3 = min * 0.5f;
            y1aVar.F.setTranslationY(f3);
            y1aVar.h.setTranslationY(f3);
            invalidate();
        }
    }

    public final void l(float f, float f2, float f3) {
        b();
        y1a y1aVar = this.P;
        l1b l1bVar = new l1b(new to4(y1aVar.i0 + y1aVar.j0));
        l1bVar.m = xr1.n(f, f3, 1.0f);
        l1bVar.a = f2;
        l1bVar.f(1.0f);
        l1bVar.b(new p20(this, (byte) 14));
        l1bVar.a(new l32(this, f, (byte) 1));
        y1aVar.l0 = l1bVar;
        l1bVar.h();
    }

    public final void m(int i, MotionEvent motionEvent) {
        y1a y1aVar = this.P;
        FrameLayout frameLayout = y1aVar.h;
        TextureView textureView = y1aVar.n;
        this.F = i;
        if (i == 1) {
            b();
            this.E = motionEvent.getRawY() - (y1aVar.i0 + y1aVar.j0);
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
            bm.r(y1aVar.q0);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        v1a v1aVar;
        super.onDescendantInvalidated(view, view2);
        y1a y1aVar = this.P;
        if (view2 == y1aVar.n) {
            if (y1aVar.F0 >= 0) {
                float min = Math.min(1.0f, (SystemClock.uptimeMillis() - y1aVar.F0) / 600.0f);
                float cos = ((float) (Math.cos((min + 1.0f) * 3.141592653589793d) / 2.0d)) + 0.5f;
                y1aVar.z0 = fp2.f(cos, y1aVar.B0, y1aVar.D0);
                y1aVar.A0 = fp2.f(cos, y1aVar.C0, y1aVar.E0);
                if (min >= 1.0f) {
                    y1aVar.F0 = -1L;
                }
                invalidate();
            }
            x1a x1aVar = y1aVar.f;
            if (Build.VERSION.SDK_INT < 31 || (v1aVar = y1aVar.s) == null || x1aVar == null) {
                return;
            }
            v1aVar.a(x1aVar.getWidth(), x1aVar.getHeight());
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        d(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int c;
        y1a y1aVar = this.P;
        if (!y1aVar.J0 && !y1aVar.K.I && y1aVar.V == null) {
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
        y1a y1aVar = this.P;
        LinearLayout linearLayout = y1aVar.G;
        dxa dxaVar = y1aVar.F;
        TextureView textureView = y1aVar.n;
        UndoView undoView = y1aVar.J;
        hx5 hx5Var = y1aVar.R;
        FrameLayout frameLayout = y1aVar.h;
        Rect rect = this.e;
        frameLayout.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.L) {
            this.L = false;
            textureView.setScaleX(1.0f);
            textureView.setScaleY(1.0f);
        }
        View view = y1aVar.y;
        view.layout(0, 0, i5, view.getMeasuredHeight());
        View view2 = y1aVar.E;
        view2.layout(0, i6 - view2.getMeasuredHeight(), i5, i6);
        int i7 = hx5Var.a;
        dxaVar.layout(i7, this.I, dxaVar.getMeasuredWidth() + i7, dxaVar.getMeasuredHeight() + this.I);
        int M = (i6 - hx5Var.d) - bm.M(8.0f);
        int measuredHeight = M - linearLayout.getMeasuredHeight();
        linearLayout.layout(i7, measuredHeight, linearLayout.getMeasuredWidth() + i7, M);
        int M2 = measuredHeight - bm.M(8.0f);
        undoView.layout(bm.M(8.0f) + i7, M2 - undoView.getMeasuredHeight(), undoView.getMeasuredWidth() + bm.M(8.0f) + i7, M2);
        y1aVar.K.layout(0, 0, i5, i6);
        frameLayout.invalidateOutline();
        if (this.O) {
            this.O = false;
            if (y1aVar.T) {
                setAlpha(0.0f);
                animate().alpha(1.0f).setDuration(180L).withEndAction(new f1a(y1aVar, (byte) 8)).start();
            } else {
                j(getHeight() - y1aVar.e0);
                a(0.0f, 350L, null);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        y1a y1aVar = this.P;
        FrameLayout frameLayout = y1aVar.h;
        mxa mxaVar = y1aVar.K;
        dxa dxaVar = y1aVar.F;
        Display defaultDisplay = y1aVar.a.getWindowManager().getDefaultDisplay();
        Point point = this.f;
        defaultDisplay.getRealSize(point);
        boolean z = point.x > point.y;
        if (y1aVar.S != z || !this.H) {
            boolean z2 = this.H;
            y1aVar.S = z;
            this.H = true;
            b();
            i();
            y1aVar.i0 = 0.0f;
            setTranslationY(0.0f);
            setAlpha(1.0f);
            mxaVar.a(false);
            if (z2 && !bm.S1() && y1aVar.S == y1aVar.h() && !y1aVar.T) {
                y1aVar.m(true, false);
            }
            if (!y1aVar.g()) {
                y1aVar.a0 = false;
                bm.r(y1aVar.Z);
                y1aVar.l(false, false);
            }
            y1aVar.k(true, false);
            y1aVar.r();
            y1aVar.t();
            invalidate();
        }
        hx5 hx5Var = y1aVar.R;
        int i3 = hx5Var.a;
        int i4 = hx5Var.d;
        int i5 = hx5Var.b;
        int i6 = (size - i3) - hx5Var.c;
        float f = y1aVar.U;
        dxaVar.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), 0);
        y1aVar.G.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(92.0f), TLObject.FLAG_30));
        y1aVar.J.measure(vu8.g(16.0f, i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
        mxaVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        y1aVar.y.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(64.0f) + dxaVar.getMeasuredHeight() + i5, TLObject.FLAG_30));
        y1aVar.E.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(164.0f) + i4, TLObject.FLAG_30));
        View backButton = dxaVar.getBackButton();
        if (backButton != null && backButton.getHeight() > 0) {
            int left = backButton.getLeft();
            int height = backButton.getHeight() / 2;
            int top = left - backButton.getTop();
            y1aVar.h0 = dxaVar.getMeasuredHeight() - backButton.getBottom();
            if (y1aVar.f0 != top || y1aVar.g0 != height + left) {
                y1aVar.f0 = top;
                y1aVar.g0 = height + left;
                invalidate();
            }
        } else if (y1aVar.g0 == 0) {
            y1aVar.g0 = bm.M(29.0f);
            post(new w1a(this, (byte) 0));
        }
        float M = i6 - (bm.M(7.0f) << 1);
        float f2 = y1aVar.t0;
        if (f2 <= 0.0f) {
            f2 = 1.7777778f;
        }
        y1aVar.e0 = Math.max(i5, size2 - ((bm.M(8.0f) + (bm.M(92.0f) + (bm.M(16.0f) + (((bm.M(7.0f) + (dxaVar.getMeasuredHeight() + y1aVar.f0)) - y1aVar.h0) + Math.min(Math.round(M / f2), (int) (size2 * 0.45f)))))) + i4));
        y1aVar.d0 = Math.max(g() + y1aVar.f0, i5);
        this.I = Math.round(bm.Y1(f, r10, i5));
        int M2 = bm.M(7.0f) + hx5Var.a;
        int M3 = (bm.M(7.0f) + (dxaVar.getMeasuredHeight() + y1aVar.d0)) - y1aVar.h0;
        int round = Math.round(bm.Y1(f, M2, 0));
        int round2 = Math.round(bm.Y1(f, M3, 0));
        int round3 = Math.round(bm.Y1(f, M2 + r8, size));
        int round4 = Math.round(bm.Y1(f, M3 + r9, size2));
        Rect rect = this.e;
        rect.set(round, round2, round3, round4);
        float f3 = y1aVar.t0;
        float f4 = f3 > 0.0f ? f3 : 1.7777778f;
        float min = Math.min(rect.width() / f4, rect.height());
        float max = Math.max(rect.width() / f4, rect.height());
        y1aVar.b0 = min;
        y1aVar.c0 = max;
        float V1 = bm.V1(min, max, y1aVar.X);
        int round5 = Math.round(V1);
        int round6 = Math.round(V1 * f4);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) y1aVar.n.getLayoutParams();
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
        y1a y1aVar = this.P;
        FrameLayout frameLayout = y1aVar.h;
        TextureView textureView = y1aVar.n;
        if (!y1aVar.J0) {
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
                    float height = (!y1aVar.g() || textureView.getHeight() <= 0) ? 1.0f : y1aVar.b0 / textureView.getHeight();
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
                int height2 = getHeight() - y1aVar.e0;
                if (y1aVar.i0 < 0.0f) {
                    float f2 = f();
                    if (!z || Math.abs(yVelocity) < this.w) {
                        f = 0.0f;
                    } else {
                        f = Math.max(-r4, Math.min(this.x, yVelocity));
                    }
                    if (y1aVar.j0 < 0.0f) {
                        l(-f2, 0.0f, 380.0f);
                    } else {
                        b();
                        int round = Math.round(y1aVar.i0);
                        int round2 = Math.round(f);
                        float f3 = -f2;
                        int round3 = Math.round(f3);
                        OverScroller overScroller = this.r;
                        overScroller.fling(0, round, 0, round2, 0, 0, round3, 0);
                        if (overScroller.getFinalY() > f3) {
                            if (y1aVar.e0 + overScroller.getFinalY() < a.getCurrentActionBarHeight() + y1aVar.R.b) {
                                overScroller.abortAnimation();
                                l(f3, f, 180.0f);
                            }
                        }
                        postOnAnimation(this.s);
                    }
                } else if (!z || (yVelocity <= bm.M(700.0f) && (y1aVar.i0 <= height2 / 3.0f || yVelocity <= (-bm.M(300.0f))))) {
                    a(0.0f, 250L, null);
                } else {
                    y1aVar.dismiss();
                }
            } else if (i2 == 2) {
                if (!z || Math.abs(frameLayout.getTranslationY()) <= bm.M(120.0f)) {
                    frameLayout.animate().translationY(0.0f).setDuration(200L).setInterpolator(a73.f).start();
                } else {
                    y1aVar.m(false, true);
                    y1aVar.a.setRequestedOrientation(-1);
                }
            } else if (i2 == 3) {
                e();
            } else if (z && this.G && h(motionEvent.getY())) {
                y1aVar.dismiss();
            } else if (z && y1aVar.T) {
                y1aVar.k(!y1aVar.n0, true);
            }
            this.F = 0;
            return true;
        }
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        y1a y1aVar = this.P;
        if (y1aVar.n != null) {
            y1aVar.v();
        }
    }
}
