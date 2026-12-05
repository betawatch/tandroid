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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xh3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final /* synthetic */ zh3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh3(zh3 zh3Var, Context context) {
        super(context);
        this.n = zh3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        AnimatorSet animatorSet;
        zh3 zh3Var = this.n;
        yh3[] yh3VarArr = zh3Var.f;
        if (!zh3Var.n) {
            return false;
        }
        if (!zh3Var.s) {
            if (Math.abs(yh3VarArr[1].getTranslationX()) < 1.0f) {
                yh3VarArr[0].setTranslationX(r1.getMeasuredWidth() * (zh3Var.r ? -1 : 1));
                yh3VarArr[1].setTranslationX(0.0f);
                animatorSet = zh3Var.h;
                if (animatorSet != null) {
                }
                zh3Var.n = false;
            }
            return zh3Var.n;
        }
        if (Math.abs(yh3VarArr[0].getTranslationX()) < 1.0f) {
            yh3VarArr[0].setTranslationX(0.0f);
            yh3VarArr[1].setTranslationX(yh3VarArr[0].getMeasuredWidth() * (zh3Var.r ? 1 : -1));
            animatorSet = zh3Var.h;
            if (animatorSet != null) {
                animatorSet.cancel();
                zh3Var.h = null;
            }
            zh3Var.n = false;
        }
        return zh3Var.n;
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        a aVar;
        zh3 zh3Var = this.n;
        yh3[] yh3VarArr = zh3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = zh3Var.e;
        int i = scrollSlidingTextTabStrip.P.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) zh3Var).actionBar;
        aVar.setEnabled(false);
        zh3Var.e.setEnabled(false);
        yh3 yh3Var = yh3VarArr[1];
        yh3Var.f = i;
        yh3Var.setVisibility(0);
        zh3Var.r = z;
        zh3Var.r0(true);
        if (z) {
            yh3VarArr[1].setTranslationX(yh3VarArr[0].getMeasuredWidth());
            return true;
        }
        yh3VarArr[1].setTranslationX(-yh3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zo5 zo5Var;
        zo5 zo5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        zh3 zh3Var = this.n;
        zo5Var = ((e) zh3Var).parentLayout;
        if (zo5Var != null) {
            zo5Var2 = ((e) zh3Var).parentLayout;
            aVar = ((e) zh3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) zh3Var).actionBar;
            ((ActionBarLayout) zo5Var2).o(canvas, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        zh3 zh3Var = this.n;
        Paint paint = zh3Var.d;
        paint.setColor(lvb.w0(null, lvb.d6, false));
        aVar = ((e) zh3Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) zh3Var).actionBar;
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
        zh3 zh3Var = this.n;
        yh3[] yh3VarArr = zh3Var.f;
        aVar = ((e) zh3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) zh3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < yh3VarArr.length; i3++) {
            yh3 yh3Var = yh3VarArr[i3];
            if (yh3Var != null) {
                td9 td9Var = yh3Var.d;
                if (td9Var != null) {
                    yh3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) td9Var.getLayoutParams()).topMargin, 0, 0);
                }
                y2a y2aVar = yh3VarArr[i3].e;
                if (y2aVar != null) {
                    y2aVar.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        rl3 rl3Var = zh3Var.a;
        rl3Var.q4 = measuredHeight;
        rl3Var.c3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) zh3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zo5 zo5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        zh3 zh3Var = this.n;
        yh3[] yh3VarArr = zh3Var.f;
        zo5Var = ((e) zh3Var).parentLayout;
        if (((ActionBarLayout) zo5Var).h() || a()) {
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
            if (this.b && (!zh3Var.r ? x < 0 : x > 0)) {
                if (!b(motionEvent, x < 0)) {
                    this.c = true;
                    this.b = false;
                    yh3VarArr[0].setTranslationX(0.0f);
                    yh3VarArr[1].setTranslationX(zh3Var.r ? yh3VarArr[0].getMeasuredWidth() : -yh3VarArr[0].getMeasuredWidth());
                    zh3Var.e.i(0.0f, yh3VarArr[1].f);
                }
            }
            if (!this.c || this.b) {
                if (this.b) {
                    yh3VarArr[0].setTranslationX(x);
                    if (zh3Var.r) {
                        yh3VarArr[1].setTranslationX(yh3VarArr[0].getMeasuredWidth() + x);
                    } else {
                        yh3VarArr[1].setTranslationX(x - yh3VarArr[0].getMeasuredWidth());
                    }
                    zh3Var.e.i(Math.abs(x) / yh3VarArr[0].getMeasuredWidth(), yh3VarArr[1].f);
                }
            } else if (Math.abs(x) >= pl.b1(true, 0.3f) && Math.abs(x) > abs) {
                b(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, zh3Var.w);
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
                float x2 = yh3VarArr[0].getX();
                zh3Var.h = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) yh3VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                zh3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = zh3Var.r;
                    AnimatorSet animatorSet = zh3Var.h;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(yh3VarArr[0], (Property<yh3, Float>) property, 0.0f), ObjectAnimator.ofFloat(yh3VarArr[1], (Property<yh3, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(yh3VarArr[0], (Property<yh3, Float>) property, 0.0f), ObjectAnimator.ofFloat(yh3VarArr[1], (Property<yh3, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = yh3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = zh3Var.r;
                    AnimatorSet animatorSet2 = zh3Var.h;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(yh3VarArr[0], (Property<yh3, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(yh3VarArr[1], (Property<yh3, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(yh3VarArr[0], (Property<yh3, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(yh3VarArr[1], (Property<yh3, Float>) property, 0.0f));
                    }
                }
                zh3Var.h.setInterpolator(zh3.y);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (pl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                zh3Var.h.setDuration(Math.max(rt7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                zh3Var.h.addListener(new ei2(this, (byte) 7));
                zh3Var.h.start();
                zh3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) zh3Var).actionBar;
                aVar.setEnabled(true);
                zh3Var.e.setEnabled(true);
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
