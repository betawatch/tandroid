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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class yh3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final /* synthetic */ ai3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh3(ai3 ai3Var, Context context) {
        super(context);
        this.n = ai3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        AnimatorSet animatorSet;
        ai3 ai3Var = this.n;
        zh3[] zh3VarArr = ai3Var.f;
        if (!ai3Var.n) {
            return false;
        }
        if (!ai3Var.s) {
            if (Math.abs(zh3VarArr[1].getTranslationX()) < 1.0f) {
                zh3VarArr[0].setTranslationX(r1.getMeasuredWidth() * (ai3Var.r ? -1 : 1));
                zh3VarArr[1].setTranslationX(0.0f);
                animatorSet = ai3Var.h;
                if (animatorSet != null) {
                }
                ai3Var.n = false;
            }
            return ai3Var.n;
        }
        if (Math.abs(zh3VarArr[0].getTranslationX()) < 1.0f) {
            zh3VarArr[0].setTranslationX(0.0f);
            zh3VarArr[1].setTranslationX(zh3VarArr[0].getMeasuredWidth() * (ai3Var.r ? 1 : -1));
            animatorSet = ai3Var.h;
            if (animatorSet != null) {
                animatorSet.cancel();
                ai3Var.h = null;
            }
            ai3Var.n = false;
        }
        return ai3Var.n;
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        a aVar;
        ai3 ai3Var = this.n;
        zh3[] zh3VarArr = ai3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = ai3Var.e;
        int i = scrollSlidingTextTabStrip.P.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) ai3Var).actionBar;
        aVar.setEnabled(false);
        ai3Var.e.setEnabled(false);
        zh3 zh3Var = zh3VarArr[1];
        zh3Var.f = i;
        zh3Var.setVisibility(0);
        ai3Var.r = z;
        ai3Var.r0(true);
        if (z) {
            zh3VarArr[1].setTranslationX(zh3VarArr[0].getMeasuredWidth());
            return true;
        }
        zh3VarArr[1].setTranslationX(-zh3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        so5 so5Var;
        so5 so5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        ai3 ai3Var = this.n;
        so5Var = ((e) ai3Var).parentLayout;
        if (so5Var != null) {
            so5Var2 = ((e) ai3Var).parentLayout;
            aVar = ((e) ai3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) ai3Var).actionBar;
            ((ActionBarLayout) so5Var2).o(canvas, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        ai3 ai3Var = this.n;
        Paint paint = ai3Var.d;
        paint.setColor(wtb.w0(null, wtb.d6, false));
        aVar = ((e) ai3Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) ai3Var).actionBar;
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
        ai3 ai3Var = this.n;
        zh3[] zh3VarArr = ai3Var.f;
        aVar = ((e) ai3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) ai3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < zh3VarArr.length; i3++) {
            zh3 zh3Var = zh3VarArr[i3];
            if (zh3Var != null) {
                mc9 mc9Var = zh3Var.d;
                if (mc9Var != null) {
                    zh3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) mc9Var.getLayoutParams()).topMargin, 0, 0);
                }
                s1a s1aVar = zh3VarArr[i3].e;
                if (s1aVar != null) {
                    s1aVar.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        sl3 sl3Var = ai3Var.a;
        sl3Var.q4 = measuredHeight;
        sl3Var.c3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) ai3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        so5 so5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        ai3 ai3Var = this.n;
        zh3[] zh3VarArr = ai3Var.f;
        so5Var = ((e) ai3Var).parentLayout;
        if (((ActionBarLayout) so5Var).h() || a()) {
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
            if (this.b && (!ai3Var.r ? x < 0 : x > 0)) {
                if (!b(motionEvent, x < 0)) {
                    this.c = true;
                    this.b = false;
                    zh3VarArr[0].setTranslationX(0.0f);
                    zh3VarArr[1].setTranslationX(ai3Var.r ? zh3VarArr[0].getMeasuredWidth() : -zh3VarArr[0].getMeasuredWidth());
                    ai3Var.e.i(0.0f, zh3VarArr[1].f);
                }
            }
            if (!this.c || this.b) {
                if (this.b) {
                    zh3VarArr[0].setTranslationX(x);
                    if (ai3Var.r) {
                        zh3VarArr[1].setTranslationX(zh3VarArr[0].getMeasuredWidth() + x);
                    } else {
                        zh3VarArr[1].setTranslationX(x - zh3VarArr[0].getMeasuredWidth());
                    }
                    ai3Var.e.i(Math.abs(x) / zh3VarArr[0].getMeasuredWidth(), zh3VarArr[1].f);
                }
            } else if (Math.abs(x) >= pl.b1(true, 0.3f) && Math.abs(x) > abs) {
                b(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, ai3Var.w);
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
                float x2 = zh3VarArr[0].getX();
                ai3Var.h = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) zh3VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ai3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = ai3Var.r;
                    AnimatorSet animatorSet = ai3Var.h;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(zh3VarArr[0], (Property<zh3, Float>) property, 0.0f), ObjectAnimator.ofFloat(zh3VarArr[1], (Property<zh3, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(zh3VarArr[0], (Property<zh3, Float>) property, 0.0f), ObjectAnimator.ofFloat(zh3VarArr[1], (Property<zh3, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = zh3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = ai3Var.r;
                    AnimatorSet animatorSet2 = ai3Var.h;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(zh3VarArr[0], (Property<zh3, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(zh3VarArr[1], (Property<zh3, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(zh3VarArr[0], (Property<zh3, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(zh3VarArr[1], (Property<zh3, Float>) property, 0.0f));
                    }
                }
                ai3Var.h.setInterpolator(ai3.y);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (pl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                ai3Var.h.setDuration(Math.max(es7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                ai3Var.h.addListener(new fi2(this, (byte) 7));
                ai3Var.h.start();
                ai3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) ai3Var).actionBar;
                aVar.setEnabled(true);
                ai3Var.e.setEnabled(true);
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
