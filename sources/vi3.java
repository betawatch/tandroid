// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Property;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vi3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final /* synthetic */ xi3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi3(xi3 xi3Var, Context context) {
        super(context);
        this.n = xi3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        AnimatorSet animatorSet;
        xi3 xi3Var = this.n;
        wi3[] wi3VarArr = xi3Var.f;
        if (!xi3Var.n) {
            return false;
        }
        if (!xi3Var.s) {
            if (Math.abs(wi3VarArr[1].getTranslationX()) < 1.0f) {
                wi3VarArr[0].setTranslationX(r1.getMeasuredWidth() * (xi3Var.r ? -1 : 1));
                wi3VarArr[1].setTranslationX(0.0f);
                animatorSet = xi3Var.h;
                if (animatorSet != null) {
                }
                xi3Var.n = false;
            }
            return xi3Var.n;
        }
        if (Math.abs(wi3VarArr[0].getTranslationX()) < 1.0f) {
            wi3VarArr[0].setTranslationX(0.0f);
            wi3VarArr[1].setTranslationX(wi3VarArr[0].getMeasuredWidth() * (xi3Var.r ? 1 : -1));
            animatorSet = xi3Var.h;
            if (animatorSet != null) {
                animatorSet.cancel();
                xi3Var.h = null;
            }
            xi3Var.n = false;
        }
        return xi3Var.n;
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        a aVar;
        xi3 xi3Var = this.n;
        wi3[] wi3VarArr = xi3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = xi3Var.e;
        int i = scrollSlidingTextTabStrip.P.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) xi3Var).actionBar;
        aVar.setEnabled(false);
        xi3Var.e.setEnabled(false);
        wi3 wi3Var = wi3VarArr[1];
        wi3Var.f = i;
        wi3Var.setVisibility(0);
        xi3Var.r = z;
        xi3Var.s0(true);
        if (z) {
            wi3VarArr[1].setTranslationX(wi3VarArr[0].getMeasuredWidth());
            return true;
        }
        wi3VarArr[1].setTranslationX(-wi3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gr5 gr5Var;
        gr5 gr5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        xi3 xi3Var = this.n;
        gr5Var = ((e) xi3Var).parentLayout;
        if (gr5Var != null) {
            gr5Var2 = ((e) xi3Var).parentLayout;
            aVar = ((e) xi3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) xi3Var).actionBar;
            ((ActionBarLayout) gr5Var2).n(canvas, sv7.d4, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        xi3 xi3Var = this.n;
        Paint paint = xi3Var.d;
        paint.setColor(eyb.v0(null, eyb.X5, false));
        aVar = ((e) xi3Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) xi3Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + measuredHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return a() || this.n.e.I || onTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        xi3 xi3Var = this.n;
        wi3[] wi3VarArr = xi3Var.f;
        aVar = ((e) xi3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) xi3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < wi3VarArr.length; i3++) {
            wi3 wi3Var = wi3VarArr[i3];
            if (wi3Var != null) {
                eg9 eg9Var = wi3Var.d;
                if (eg9Var != null) {
                    wi3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) eg9Var.getLayoutParams()).topMargin, 0, 0);
                }
                xc9 xc9Var = wi3VarArr[i3].e;
                if (xc9Var != null) {
                    xc9Var.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        om3 om3Var = xi3Var.a;
        om3Var.q4 = measuredHeight;
        om3Var.c3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) xi3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        gr5 gr5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        xi3 xi3Var = this.n;
        wi3[] wi3VarArr = xi3Var.f;
        gr5Var = ((e) xi3Var).parentLayout;
        if (((ActionBarLayout) gr5Var).h() || a()) {
            return false;
        }
        if (motionEvent != null) {
            VelocityTracker velocityTracker = this.f;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.f = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !this.b && !this.c) {
            this.a = motionEvent.getPointerId(0);
            this.c = true;
            this.d = (int) motionEvent.getX();
            this.e = (int) motionEvent.getY();
            this.f.clear();
        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.a) {
            int x = (int) (motionEvent.getX() - this.d);
            int abs = Math.abs(((int) motionEvent.getY()) - this.e);
            if (this.b && (!xi3Var.r ? x < 0 : x > 0)) {
                if (!b(motionEvent, x < 0)) {
                    this.c = true;
                    this.b = false;
                    wi3VarArr[0].setTranslationX(0.0f);
                    wi3VarArr[1].setTranslationX(xi3Var.r ? wi3VarArr[0].getMeasuredWidth() : -wi3VarArr[0].getMeasuredWidth());
                    xi3Var.e.j(0.0f, wi3VarArr[1].f);
                }
            }
            if (!this.c || this.b) {
                if (this.b) {
                    wi3VarArr[0].setTranslationX(x);
                    if (xi3Var.r) {
                        wi3VarArr[1].setTranslationX(wi3VarArr[0].getMeasuredWidth() + x);
                    } else {
                        wi3VarArr[1].setTranslationX(x - wi3VarArr[0].getMeasuredWidth());
                    }
                    xi3Var.e.j(Math.abs(x) / wi3VarArr[0].getMeasuredWidth(), wi3VarArr[1].f);
                }
            } else if (Math.abs(x) >= bm.c1(true, 0.3f) && Math.abs(x) > abs) {
                b(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, xi3Var.w);
            if (motionEvent == null || motionEvent.getAction() == 3) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = this.f.getXVelocity();
                f2 = this.f.getYVelocity();
                if (!this.b && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    b(motionEvent, f < 0.0f);
                }
            }
            if (this.b) {
                float x2 = wi3VarArr[0].getX();
                xi3Var.h = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) wi3VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                xi3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = xi3Var.r;
                    AnimatorSet animatorSet = xi3Var.h;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(wi3VarArr[0], (Property<wi3, Float>) property, 0.0f), ObjectAnimator.ofFloat(wi3VarArr[1], (Property<wi3, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(wi3VarArr[0], (Property<wi3, Float>) property, 0.0f), ObjectAnimator.ofFloat(wi3VarArr[1], (Property<wi3, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = wi3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = xi3Var.r;
                    AnimatorSet animatorSet2 = xi3Var.h;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(wi3VarArr[0], (Property<wi3, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(wi3VarArr[1], (Property<wi3, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(wi3VarArr[0], (Property<wi3, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(wi3VarArr[1], (Property<wi3, Float>) property, 0.0f));
                    }
                }
                xi3Var.h.setInterpolator(xi3.y);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (bm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                xi3Var.h.setDuration(Math.max(sv7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                xi3Var.h.addListener(new zi2(this, (byte) 7));
                xi3Var.h.start();
                xi3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) xi3Var).actionBar;
                aVar.setEnabled(true);
                xi3Var.e.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.f;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f = null;
            }
        }
        return this.b;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }
}
