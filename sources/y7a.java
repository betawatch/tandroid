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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y7a extends FrameLayout {
    public float H;
    public int I;
    public boolean J;
    public boolean K;
    public int L;
    public float M;
    public final Paint N;
    public boolean O;
    public float P;
    public float Q;
    public boolean R;
    public final /* synthetic */ z7a S;
    public final Paint a;
    public final Paint b;
    public BlurMaskFilter c;
    public final RectF d;
    public final Rect e;
    public final Point f;
    public final int h;
    public VelocityTracker n;
    public final OverScroller r;
    public final x7a s;
    public final int w;
    public final int x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7a(z7a z7aVar, LaunchActivity launchActivity) {
        super(launchActivity);
        this.S = z7aVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.d = new RectF();
        this.e = new Rect();
        this.f = new Point();
        this.s = new x7a(this, (byte) 1);
        this.N = new Paint(1);
        setWillNotDraw(false);
        paint.setColor(-14933463);
        this.h = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
        this.r = new OverScroller(launchActivity);
        this.w = ViewConfiguration.get(launchActivity).getScaledMinimumFlingVelocity();
        this.x = ViewConfiguration.get(launchActivity).getScaledMaximumFlingVelocity();
    }

    public final void a(float f, long j, g7a g7aVar) {
        float max = Math.max(-f(), f);
        b();
        z7a z7aVar = this.S;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(z7aVar.l0 + z7aVar.m0, max);
        z7aVar.n0 = ofFloat;
        ofFloat.setDuration(j);
        z7aVar.n0.setInterpolator(c93.h);
        z7aVar.n0.addUpdateListener(new e69(this, (byte) 21));
        z7aVar.n0.addListener(new oy(this, g7aVar, (byte) 10));
        z7aVar.n0.start();
    }

    public final void b() {
        z7a z7aVar = this.S;
        a8b a8bVar = z7aVar.o0;
        if (a8bVar != null) {
            z7aVar.o0 = null;
            a8bVar.d();
        }
        OverScroller overScroller = this.r;
        if (!overScroller.isFinished()) {
            overScroller.abortAnimation();
            removeCallbacks(this.s);
        }
        ValueAnimator valueAnimator = z7aVar.n0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            z7aVar.n0 = null;
        }
    }

    public final int c(MotionEvent motionEvent) {
        z7a z7aVar = this.S;
        if (z7aVar.W && motionEvent.getPointerCount() >= 2) {
            return 3;
        }
        float rawY = motionEvent.getRawY() - this.H;
        if (Math.abs(rawY) <= this.h || Math.abs(rawY) <= Math.abs(motionEvent.getX() - this.y)) {
            return 0;
        }
        return z7aVar.W ? 2 : 1;
    }

    public final void d(Canvas canvas) {
        z7a z7aVar = this.S;
        float f = z7aVar.X;
        if (f < 1.0f) {
            float g = g();
            float min = Math.min(1.0f, g / Math.max(1, z7aVar.U.b)) * z7aVar.j0;
            float width = getWidth();
            float height = getHeight() + z7aVar.j0;
            RectF rectF = this.d;
            rectF.set(0.0f, g, width, height);
            canvas.drawRoundRect(rectF, min, min, this.a);
            if ((z7aVar.C0 != 0 || z7aVar.D0 != 0) && Build.VERSION.SDK_INT >= 28) {
                float f2 = z7aVar.m0 * 0.5f;
                Rect rect = this.e;
                rectF.set(rect.left, rect.top + f2, rect.right, rect.bottom + f2);
                BlurMaskFilter blurMaskFilter = this.c;
                Paint paint = this.b;
                if (blurMaskFilter == null) {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(an.M(36.0f), BlurMaskFilter.Blur.NORMAL);
                    this.c = blurMaskFilter2;
                    paint.setMaskFilter(blurMaskFilter2);
                }
                paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, z7aVar.C0 | (-16777216), z7aVar.D0 | (-16777216), Shader.TileMode.CLAMP));
                paint.setAlpha((int) ((1.0f - f) * (Color.alpha(z7aVar.C0) / 255.0f) * 176.0f));
                canvas.drawRoundRect(rectF, an.M(12.0f), an.M(12.0f), paint);
            }
        }
        if (f > 0.0f) {
            canvas.drawColor(fr2.p(-16777216, (int) (f * 255.0f)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        w7a w7aVar;
        z7a z7aVar = this.S;
        y7a y7aVar = z7aVar.f;
        if (Build.VERSION.SDK_INT >= 31 && (w7aVar = z7aVar.s) != null && y7aVar != null) {
            w7aVar.a(y7aVar.getWidth(), y7aVar.getHeight());
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        this.I = 0;
        z7a z7aVar = this.S;
        TextureView textureView = z7aVar.n;
        int height = textureView.getHeight();
        if (!z7aVar.g() || height <= 0 || z7aVar.f0 <= z7aVar.e0) {
            textureView.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(c93.f).start();
            z7aVar.j();
            return;
        }
        float scaleX = textureView.getScaleX();
        float f = height;
        float f2 = f * scaleX;
        boolean z = Math.abs(f2 - z7aVar.f0) < Math.abs(f2 - z7aVar.e0);
        float f3 = (z ? z7aVar.f0 : z7aVar.e0) / f;
        float width = textureView.getWidth() / 2.0f;
        float f4 = f / 2.0f;
        float f5 = 1.0f - scaleX;
        textureView.setTranslationX(((textureView.getPivotX() - width) * f5) + textureView.getTranslationX());
        textureView.setTranslationY(((textureView.getPivotY() - f4) * f5) + textureView.getTranslationY());
        textureView.setPivotX(width);
        textureView.setPivotY(f4);
        ValueAnimator valueAnimator = z7aVar.b0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            z7aVar.b0 = null;
        }
        z7aVar.Z = z;
        textureView.animate().scaleX(f3).scaleY(f3).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(c93.f).withEndAction(new hj8((byte) 7, (Object) this, z)).start();
        z7aVar.j();
    }

    public final float f() {
        return Math.max(1, this.S.h0);
    }

    public final int g() {
        return Math.max(0, Math.round(Math.min(0.0f, this.S.l0) + r2.h0));
    }

    public final boolean h(float f) {
        return !this.S.W && f < ((float) g());
    }

    public final void i() {
        this.I = 0;
        z7a z7aVar = this.S;
        z7aVar.m0 = 0.0f;
        z7aVar.I.setTranslationY(0.0f);
        FrameLayout frameLayout = z7aVar.h;
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(0.0f);
        TextureView textureView = z7aVar.n;
        textureView.animate().cancel();
        textureView.setScaleX(1.0f);
        textureView.setScaleY(1.0f);
        textureView.setTranslationX(0.0f);
        textureView.setTranslationY(0.0f);
        this.O = false;
        if (z7aVar.b0 == null) {
            float f = z7aVar.a0;
            boolean z = z7aVar.Z;
            if (f != (z ? 1.0f : 0.0f)) {
                z7aVar.a0 = z ? 1.0f : 0.0f;
                requestLayout();
            }
        }
    }

    public final void j(float f) {
        float max = Math.max(-f(), f);
        z7a z7aVar = this.S;
        float f2 = z7aVar.l0;
        if (f2 != max) {
            float max2 = Math.max(0.0f, Math.min(1.0f, (-f2) / f()));
            z7aVar.l0 = max;
            setTranslationY(Math.max(0.0f, max));
            z7aVar.u();
            if (max2 != Math.max(0.0f, Math.min(1.0f, (-z7aVar.l0) / f()))) {
                requestLayout();
                invalidate();
                z7aVar.t();
            }
        }
    }

    public final void k(float f) {
        float f2 = -f();
        float min = Math.min(0.0f, f - f2);
        j(Math.max(f2, f));
        z7a z7aVar = this.S;
        if (z7aVar.m0 != min) {
            z7aVar.m0 = min;
            if (z7aVar.W) {
                return;
            }
            float f3 = min * 0.5f;
            z7aVar.I.setTranslationY(f3);
            z7aVar.h.setTranslationY(f3);
            invalidate();
        }
    }

    public final void l(float f, float f2, float f3) {
        b();
        z7a z7aVar = this.S;
        a8b a8bVar = new a8b(new lt4(z7aVar.l0 + z7aVar.m0));
        a8bVar.m = wr1.k(f, f3, 1.0f);
        a8bVar.a = f2;
        a8bVar.f(1.0f);
        a8bVar.b(new y30(this, (byte) 14));
        a8bVar.a(new i52(this, f, (byte) 1));
        z7aVar.o0 = a8bVar;
        a8bVar.h();
    }

    public final void m(int i, MotionEvent motionEvent) {
        z7a z7aVar = this.S;
        FrameLayout frameLayout = z7aVar.h;
        TextureView textureView = z7aVar.n;
        this.I = i;
        if (i == 1) {
            b();
            this.H = motionEvent.getRawY() - (z7aVar.l0 + z7aVar.m0);
            VelocityTracker velocityTracker = this.n;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.n = velocityTracker;
            }
            velocityTracker.clear();
            return;
        }
        if (i == 2) {
            this.H = motionEvent.getRawY();
            return;
        }
        if (i == 3) {
            this.M = Math.max(1.0f, (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0)));
            this.P = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
            this.Q = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
            textureView.animate().cancel();
            textureView.setPivotX((this.P - frameLayout.getLeft()) - textureView.getLeft());
            textureView.setPivotY((this.Q - frameLayout.getTop()) - textureView.getTop());
            frameLayout.setTranslationY(0.0f);
            an.r(z7aVar.t0);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        w7a w7aVar;
        super.onDescendantInvalidated(view, view2);
        z7a z7aVar = this.S;
        if (view2 == z7aVar.n) {
            if (z7aVar.I0 >= 0) {
                float min = Math.min(1.0f, (SystemClock.uptimeMillis() - z7aVar.I0) / 600.0f);
                float cos = ((float) (Math.cos((min + 1.0f) * 3.141592653589793d) / 2.0d)) + 0.5f;
                z7aVar.C0 = fr2.f(cos, z7aVar.E0, z7aVar.G0);
                z7aVar.D0 = fr2.f(cos, z7aVar.F0, z7aVar.H0);
                if (min >= 1.0f) {
                    z7aVar.I0 = -1L;
                }
                invalidate();
            }
            y7a y7aVar = z7aVar.f;
            if (Build.VERSION.SDK_INT < 31 || (w7aVar = z7aVar.s) == null || y7aVar == null) {
                return;
            }
            w7aVar.a(y7aVar.getWidth(), y7aVar.getHeight());
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        d(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int c;
        z7a z7aVar = this.S;
        if (!z7aVar.M0 && !z7aVar.N.L && z7aVar.Y == null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.y = motionEvent.getX();
                this.H = motionEvent.getRawY();
                this.I = 0;
                this.J = h(motionEvent.getY());
                if (!this.r.isFinished()) {
                    b();
                    m(1, motionEvent);
                    return true;
                }
                if (this.J) {
                    return true;
                }
            } else if ((actionMasked == 2 || actionMasked == 5) && this.I == 0 && (c = c(motionEvent)) != 0) {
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
        z7a z7aVar = this.S;
        LinearLayout linearLayout = z7aVar.J;
        o3b o3bVar = z7aVar.I;
        TextureView textureView = z7aVar.n;
        UndoView undoView = z7aVar.M;
        r26 r26Var = z7aVar.U;
        FrameLayout frameLayout = z7aVar.h;
        Rect rect = this.e;
        frameLayout.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.O) {
            this.O = false;
            textureView.setScaleX(1.0f);
            textureView.setScaleY(1.0f);
        }
        View view = z7aVar.y;
        view.layout(0, 0, i5, view.getMeasuredHeight());
        View view2 = z7aVar.H;
        view2.layout(0, i6 - view2.getMeasuredHeight(), i5, i6);
        int i7 = r26Var.a;
        o3bVar.layout(i7, this.L, o3bVar.getMeasuredWidth() + i7, o3bVar.getMeasuredHeight() + this.L);
        int M = (i6 - r26Var.d) - an.M(8.0f);
        int measuredHeight = M - linearLayout.getMeasuredHeight();
        linearLayout.layout(i7, measuredHeight, linearLayout.getMeasuredWidth() + i7, M);
        int M2 = measuredHeight - an.M(8.0f);
        undoView.layout(an.M(8.0f) + i7, M2 - undoView.getMeasuredHeight(), undoView.getMeasuredWidth() + an.M(8.0f) + i7, M2);
        z7aVar.N.layout(0, 0, i5, i6);
        frameLayout.invalidateOutline();
        if (this.R) {
            this.R = false;
            if (z7aVar.W) {
                setAlpha(0.0f);
                animate().alpha(1.0f).setDuration(180L).withEndAction(new g7a(z7aVar, (byte) 8)).start();
            } else {
                j(getHeight() - z7aVar.h0);
                a(0.0f, 350L, null);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        z7a z7aVar = this.S;
        FrameLayout frameLayout = z7aVar.h;
        x3b x3bVar = z7aVar.N;
        o3b o3bVar = z7aVar.I;
        Display defaultDisplay = z7aVar.a.getWindowManager().getDefaultDisplay();
        Point point = this.f;
        defaultDisplay.getRealSize(point);
        boolean z = point.x > point.y;
        if (z7aVar.V != z || !this.K) {
            boolean z2 = this.K;
            z7aVar.V = z;
            this.K = true;
            b();
            i();
            z7aVar.l0 = 0.0f;
            setTranslationY(0.0f);
            setAlpha(1.0f);
            x3bVar.a(false);
            if (z2 && !an.S1() && z7aVar.V == z7aVar.h() && !z7aVar.W) {
                z7aVar.m(true, false);
            }
            if (!z7aVar.g()) {
                z7aVar.d0 = false;
                an.r(z7aVar.c0);
                z7aVar.l(false, false);
            }
            z7aVar.k(true, false);
            z7aVar.r();
            z7aVar.t();
            invalidate();
        }
        r26 r26Var = z7aVar.U;
        int i3 = r26Var.a;
        int i4 = r26Var.d;
        int i5 = r26Var.b;
        int i6 = (size - i3) - r26Var.c;
        float f = z7aVar.X;
        o3bVar.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), 0);
        z7aVar.J.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(92.0f), TLObject.FLAG_30));
        z7aVar.M.measure(g09.g(16.0f, i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
        x3bVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        z7aVar.y.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(64.0f) + o3bVar.getMeasuredHeight() + i5, TLObject.FLAG_30));
        z7aVar.H.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(164.0f) + i4, TLObject.FLAG_30));
        View backButton = o3bVar.getBackButton();
        if (backButton != null && backButton.getHeight() > 0) {
            int left = backButton.getLeft();
            int height = backButton.getHeight() / 2;
            int top = left - backButton.getTop();
            z7aVar.k0 = o3bVar.getMeasuredHeight() - backButton.getBottom();
            if (z7aVar.i0 != top || z7aVar.j0 != height + left) {
                z7aVar.i0 = top;
                z7aVar.j0 = height + left;
                invalidate();
            }
        } else if (z7aVar.j0 == 0) {
            z7aVar.j0 = an.M(29.0f);
            post(new x7a(this, (byte) 0));
        }
        float M = i6 - (an.M(7.0f) << 1);
        float f2 = z7aVar.w0;
        if (f2 <= 0.0f) {
            f2 = 1.7777778f;
        }
        z7aVar.h0 = Math.max(i5, size2 - ((an.M(8.0f) + (an.M(92.0f) + (an.M(16.0f) + (((an.M(7.0f) + (o3bVar.getMeasuredHeight() + z7aVar.i0)) - z7aVar.k0) + Math.min(Math.round(M / f2), (int) (size2 * 0.45f)))))) + i4));
        z7aVar.g0 = Math.max(g() + z7aVar.i0, i5);
        this.L = Math.round(an.Y1(f, r10, i5));
        int M2 = an.M(7.0f) + r26Var.a;
        int M3 = (an.M(7.0f) + (o3bVar.getMeasuredHeight() + z7aVar.g0)) - z7aVar.k0;
        int round = Math.round(an.Y1(f, M2, 0));
        int round2 = Math.round(an.Y1(f, M3, 0));
        int round3 = Math.round(an.Y1(f, M2 + r8, size));
        int round4 = Math.round(an.Y1(f, M3 + r9, size2));
        Rect rect = this.e;
        rect.set(round, round2, round3, round4);
        float f3 = z7aVar.w0;
        float f4 = f3 > 0.0f ? f3 : 1.7777778f;
        float min = Math.min(rect.width() / f4, rect.height());
        float max = Math.max(rect.width() / f4, rect.height());
        z7aVar.e0 = min;
        z7aVar.f0 = max;
        float V1 = an.V1(min, max, z7aVar.a0);
        int round5 = Math.round(V1);
        int round6 = Math.round(V1 * f4);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) z7aVar.n.getLayoutParams();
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
        z7a z7aVar = this.S;
        FrameLayout frameLayout = z7aVar.h;
        TextureView textureView = z7aVar.n;
        if (!z7aVar.M0) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.y = motionEvent.getX();
                this.H = motionEvent.getRawY();
                this.I = 0;
                this.J = h(motionEvent.getY());
                return true;
            }
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6 && this.I == 3) {
                                e();
                                return true;
                            }
                        }
                    }
                }
                if (this.I == 0 && !this.J && (c = c(motionEvent)) != 0) {
                    m(c, motionEvent);
                }
                int i = this.I;
                if (i == 1) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setLocation(motionEvent.getRawX(), motionEvent.getRawY());
                    this.n.addMovement(obtain);
                    obtain.recycle();
                    k(motionEvent.getRawY() - this.H);
                    return true;
                }
                if (i == 2) {
                    frameLayout.setTranslationY(motionEvent.getRawY() - this.H);
                    return true;
                }
                if (i == 3 && motionEvent.getPointerCount() >= 2) {
                    float height = (!z7aVar.g() || textureView.getHeight() <= 0) ? 1.0f : z7aVar.e0 / textureView.getHeight();
                    float max = Math.max(0.5f * height, Math.min(height * 4.0f, ((float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0))) / this.M));
                    textureView.setScaleX(max);
                    textureView.setScaleY(max);
                    textureView.setTranslationX(((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f) - this.P);
                    textureView.setTranslationY(((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f) - this.Q);
                }
            }
            boolean z = motionEvent.getActionMasked() == 1;
            int i2 = this.I;
            if (i2 == 1) {
                this.n.computeCurrentVelocity(1000);
                float yVelocity = this.n.getYVelocity();
                int height2 = getHeight() - z7aVar.h0;
                if (z7aVar.l0 < 0.0f) {
                    float f2 = f();
                    if (!z || Math.abs(yVelocity) < this.w) {
                        f = 0.0f;
                    } else {
                        f = Math.max(-r4, Math.min(this.x, yVelocity));
                    }
                    if (z7aVar.m0 < 0.0f) {
                        l(-f2, 0.0f, 380.0f);
                    } else {
                        b();
                        int round = Math.round(z7aVar.l0);
                        int round2 = Math.round(f);
                        float f3 = -f2;
                        int round3 = Math.round(f3);
                        OverScroller overScroller = this.r;
                        overScroller.fling(0, round, 0, round2, 0, 0, round3, 0);
                        if (overScroller.getFinalY() > f3) {
                            if (z7aVar.h0 + overScroller.getFinalY() < a.getCurrentActionBarHeight() + z7aVar.U.b) {
                                overScroller.abortAnimation();
                                l(f3, f, 180.0f);
                            }
                        }
                        postOnAnimation(this.s);
                    }
                } else if (!z || (yVelocity <= an.M(700.0f) && (z7aVar.l0 <= height2 / 3.0f || yVelocity <= (-an.M(300.0f))))) {
                    a(0.0f, 250L, null);
                } else {
                    z7aVar.dismiss();
                }
            } else if (i2 == 2) {
                if (!z || Math.abs(frameLayout.getTranslationY()) <= an.M(120.0f)) {
                    frameLayout.animate().translationY(0.0f).setDuration(200L).setInterpolator(c93.f).start();
                } else {
                    z7aVar.m(false, true);
                    z7aVar.a.setRequestedOrientation(-1);
                }
            } else if (i2 == 3) {
                e();
            } else if (z && this.J && h(motionEvent.getY())) {
                z7aVar.dismiss();
            } else if (z && z7aVar.W) {
                z7aVar.k(!z7aVar.q0, true);
            }
            this.I = 0;
            return true;
        }
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        z7a z7aVar = this.S;
        if (z7aVar.n != null) {
            z7aVar.v();
        }
    }
}
