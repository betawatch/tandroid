// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.widget.NestedScrollView;
import java.lang.reflect.Field;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public class v9b extends NestedScrollView implements vx5 {
    public final jte c0;
    public final ata d0;
    public final u9b e0;
    public boolean f0;
    public float g0;
    public float h0;
    public float i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public final OverScroller n0;
    public boolean o0;
    public int p0;
    public int q0;
    public int r0;
    public int s0;
    public int t0;
    public final FrameLayout u0;
    public boolean v0;
    public boolean w0;
    public int x0;
    public boolean y0;
    public boolean z0;

    public v9b(Context context, j63 j63Var) {
        super(context);
        Paint paint = new Paint(1);
        this.t0 = -1;
        new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, en2.p(-16777216, 51)});
        FrameLayout frameLayout = new FrameLayout(context);
        this.u0 = frameLayout;
        setClipChildren(false);
        setOverScrollMode(2);
        ws7.i(this);
        u9b u9bVar = new u9b(this, getContext());
        this.e0 = u9bVar;
        jte jteVar = new jte(u9bVar, j63Var);
        this.c0 = jteVar;
        jteVar.h0 = false;
        frameLayout.addView(u9bVar, -1, -2);
        addView(frameLayout, new ViewGroup.LayoutParams(-1, -2));
        paint.setColor(-16777216);
        setFadingEdgeLength(pm.M(12.0f));
        setVerticalFadingEdgeEnabled(true);
        setWillNotDraw(false);
        ata ataVar = new ata((Object) u9bVar, (bn4) ata.p, 0.0f);
        this.d0 = ataVar;
        ataVar.m.b(100.0f);
        ataVar.f(1.0f);
        ataVar.b(new e30(this, (byte) 17));
        ataVar.m.a(1.0f);
        try {
            NestedScrollView.class.getDeclaredMethod("a", null).setAccessible(true);
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            Field declaredField = NestedScrollView.class.getDeclaredField("d");
            declaredField.setAccessible(true);
            this.n0 = (OverScroller) declaredField.get(this);
        } catch (Exception e2) {
            this.n0 = null;
            qe4.g(e2, true);
        }
    }

    @Override // androidx.core.widget.NestedScrollView
    public final boolean A(int i, int i2) {
        if (i2 == 0) {
            this.d0.d();
            this.f0 = true;
            this.g0 = this.e0.getTranslationY();
        }
        return true;
    }

    @Override // androidx.core.widget.NestedScrollView
    public final void C(int i) {
        OverScroller overScroller;
        if (this.f0 && i == 0) {
            this.f0 = false;
            if (this.g0 == 0.0f || (overScroller = this.n0) == null || !overScroller.isFinished()) {
                return;
            }
            K(this.i0);
        }
    }

    public final void D() {
        if (this.y0) {
            this.y0 = false;
            float scrollY = getScrollY();
            float f = this.e0.x;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new o9b(this, scrollY, f, (byte) 0));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(t43.f);
            ofFloat.start();
        }
    }

    public final void E(boolean z) {
        if (!this.y0 || z) {
            this.y0 = true;
            float scrollY = getScrollY();
            float f = this.e0.x;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new o9b(this, scrollY, f, (byte) 1));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(t43.f);
            ofFloat.start();
        }
    }

    public final void J() {
        scrollTo(0, 0);
        this.y0 = false;
        u9b u9bVar = this.e0;
        u9bVar.x = 0.0f;
        u9bVar.invalidate();
    }

    public final void K(float f) {
        ata ataVar = this.d0;
        if (!ataVar.f) {
            ataVar.a = f;
            ataVar.h();
        }
        if (getScrollY() < pm.M(2.0f)) {
            D();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L(int i, int i2) {
        int i3;
        SpannableStringBuilder spannableStringBuilder;
        String str;
        if (i != 0 && i2 != 0) {
            u9b u9bVar = this.e0;
            t9b t9bVar = u9bVar.r[0];
            CharSequence charSequence = t9bVar.n;
            q9b q9bVar = t9bVar.o;
            if (q9bVar != null) {
                spannableStringBuilder = q9bVar.k;
                str = q9bVar.l;
            } else {
                spannableStringBuilder = null;
                str = null;
            }
            int hashCode = charSequence.hashCode();
            int hashCode2 = spannableStringBuilder != null ? spannableStringBuilder.hashCode() : 0;
            int hashCode3 = str != null ? str.hashCode() : 0;
            Point point = pm.q;
            boolean z = point.x > point.y;
            if (this.p0 != hashCode || this.q0 != hashCode2 || this.r0 != hashCode3 || this.o0 != z || this.s0 != i2 || u9bVar.M) {
                this.p0 = hashCode;
                this.q0 = hashCode2;
                this.r0 = hashCode3;
                this.o0 = z;
                this.s0 = i2;
                u9bVar.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
                t9b[] t9bVarArr = u9bVar.r;
                int a = t9bVarArr[0].a(i2);
                t9b t9bVar2 = t9bVarArr[1];
                i3 = pm.Y1(u9bVar.L, a, t9bVar2 != null ? t9bVar2.a(i2) : 0);
                if (i3 < 0) {
                    ((ViewGroup.MarginLayoutParams) this.u0.getLayoutParams()).topMargin = i3;
                    this.t0 = -1;
                    return;
                }
                return;
            }
        }
        i3 = -1;
        if (i3 < 0) {
        }
    }

    @Override // vx5
    public final void c(RectF rectF) {
        t9b t9bVar;
        u9b u9bVar = this.e0;
        t9b[] t9bVarArr = u9bVar.r;
        if (t9bVarArr == null || (t9bVar = t9bVarArr[0]) == null || t9bVar.p == null) {
            return;
        }
        float f = u9bVar.J;
        float Y1 = (pm.Y1(u9bVar.x, t9bVar.m, t9bVar.l) + u9bVar.K) - u9bVar.r[0].p.b();
        float width = getWidth() - u9bVar.J;
        int i = u9bVar.K;
        t9b t9bVar2 = u9bVar.r[0];
        rectF.set(f, Y1, width, pm.Y1(u9bVar.x, t9bVar2.m, t9bVar2.l) + i);
        float x = u9bVar.getX() - getScrollX();
        FrameLayout frameLayout = this.u0;
        rectF.offset(frameLayout.getX() + x, frameLayout.getY() + (u9bVar.getY() - getScrollY()));
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void computeScroll() {
        OverScroller overScroller;
        super.computeScroll();
        if (this.f0 || this.g0 == 0.0f || (overScroller = this.n0) == null || !overScroller.isFinished()) {
            return;
        }
        K(0.0f);
    }

    @Override // vx5
    public final void d(Canvas canvas, float f) {
        t9b t9bVar;
        u9b u9bVar = this.e0;
        t9b[] t9bVarArr = u9bVar.r;
        t9b[] t9bVarArr2 = u9bVar.r;
        if (t9bVarArr == null || (t9bVar = t9bVarArr[0]) == null || t9bVar.p == null) {
            draw(canvas);
            return;
        }
        canvas.save();
        float x = u9bVar.getX() - getScrollX();
        FrameLayout frameLayout = this.u0;
        float x2 = frameLayout.getX() + x + u9bVar.J;
        float y = frameLayout.getY() + (u9bVar.getY() - getScrollY()) + u9bVar.K;
        t9b t9bVar2 = t9bVarArr2[0];
        canvas.translate(x2, (y + pm.Y1(u9bVar.x, t9bVar2.m, t9bVar2.l)) - t9bVarArr2[0].p.b());
        q9b q9bVar = t9bVarArr2[0].p;
        int width = getWidth();
        int i = u9bVar.J;
        q9bVar.a(canvas, (width - i) - i);
        canvas.restore();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void draw(Canvas canvas) {
        if (this.w0) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        int scrollY = getScrollY();
        int save = canvas.save();
        int i = height + scrollY;
        canvas.clipRect(0, scrollY, width, this.x0 + i);
        canvas.clipRect(0, scrollY, width, i);
        super.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // androidx.core.widget.NestedScrollView
    public final boolean f(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        iArr[1] = 0;
        if (this.f0) {
            float f = this.g0;
            float f2 = 0.0f;
            if ((f > 0.0f && i2 > 0) || (f < 0.0f && i2 < 0)) {
                float f3 = i2;
                float f4 = f - f3;
                if (f > 0.0f) {
                    if (f4 < 0.0f) {
                        this.g0 = 0.0f;
                        iArr[1] = (int) (f3 + f4 + 0.0f);
                    } else {
                        this.g0 = f4;
                        iArr[1] = i2;
                        f2 = f4;
                    }
                } else if (f4 > 0.0f) {
                    this.g0 = 0.0f;
                    iArr[1] = (int) (f3 + f4 + 0.0f);
                } else {
                    this.g0 = f4;
                    iArr[1] = i2;
                    f2 = f4;
                }
                this.e0.setTranslationY(f2);
                this.c0.v();
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView
    public final void g(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        float f;
        if (i4 != 0) {
            int round = Math.round((1.0f - Math.abs((-this.g0) / this.u0.getTop())) * i4);
            if (round != 0) {
                boolean z = this.f0;
                u9b u9bVar = this.e0;
                if (z) {
                    float f2 = this.g0 - round;
                    this.g0 = f2;
                    u9bVar.setTranslationY(f2);
                } else if (!this.d0.f) {
                    OverScroller overScroller = this.n0;
                    float currVelocity = overScroller != null ? overScroller.getCurrVelocity() : Float.NaN;
                    if (Float.isNaN(currVelocity)) {
                        f = 0.0f;
                    } else {
                        Point point = pm.q;
                        float min = Math.min(point.x > point.y ? 3000.0f : 5000.0f, currVelocity);
                        round = (int) ((round * min) / currVelocity);
                        f = min * (-this.h0);
                    }
                    if (round != 0) {
                        float f3 = this.g0 - round;
                        this.g0 = f3;
                        u9bVar.setTranslationY(f3);
                    }
                    K(f);
                }
            }
        }
        this.c0.v();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public float getBottomFadingEdgeStrength() {
        return 1.0f;
    }

    public float getMaxTop() {
        FrameLayout frameLayout = this.u0;
        return frameLayout.getTop() - (frameLayout.getBottom() - getMeasuredHeight());
    }

    public int getPendingMarginTopDiff() {
        int i = this.t0;
        if (i >= 0) {
            return i - ((ViewGroup.MarginLayoutParams) this.u0.getLayoutParams()).topMargin;
        }
        return 0;
    }

    public float getProgressToBlackout() {
        return Utilities.i((getScrollY() - this.e0.getTranslationY()) / Math.min(this.s0, pm.M(40.0f)), 1.0f, 0.0f);
    }

    public float getTextTop() {
        return (this.e0.getTranslationY() + this.u0.getTop()) - getScrollY();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public float getTopFadingEdgeStrength() {
        return 1.0f;
    }

    @Override // androidx.core.widget.NestedScrollView
    public final void i(int i) {
        super.i(i);
        this.h0 = Math.signum(i);
        this.i0 = 0.0f;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
        this.c0.v();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
    
        if (r6.getY() >= (r0.getTranslationY() + (r5.u0.getTop() - getScrollY()))) goto L10;
     */
    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        u9b u9bVar = this.e0;
        if (u9bVar.x == 1.0f && !this.v0) {
            if (motionEvent.getAction() == 0) {
            }
            if (motionEvent.getAction() == 0) {
                this.z0 = true;
                invalidate();
            } else if (this.z0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
                this.z0 = false;
                invalidate();
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (this.z0) {
            this.z0 = false;
            invalidate();
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        L(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
    
        if (r6.getY() >= (r0.getTranslationY() + (r5.u0.getTop() - getScrollY()))) goto L10;
     */
    @Override // androidx.core.widget.NestedScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        u9b u9bVar = this.e0;
        if (u9bVar.x == 1.0f && !this.v0) {
            if (motionEvent.getAction() == 0) {
            }
            if (motionEvent.getAction() == 0) {
                this.z0 = true;
                invalidate();
            } else if (this.z0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
                this.z0 = false;
                invalidate();
            }
            return super.onTouchEvent(motionEvent);
        }
        if (this.z0) {
            this.z0 = false;
            invalidate();
        }
        return false;
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        super.scrollBy(i, i2);
        invalidate();
    }

    @Override // vx5
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        of4.a(this, z);
    }

    public void F(pn pnVar) {
    }

    public void I(q9b q9bVar) {
    }

    public void G(CharacterStyle characterStyle, View view) {
    }

    public void H(URLSpan uRLSpan, View view, jva jvaVar) {
    }
}
