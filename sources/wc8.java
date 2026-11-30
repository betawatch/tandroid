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
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wc8 extends rqa {
    public int m0;
    public boolean n0;
    public boolean o0;
    public int p0;
    public int q0;
    public VelocityTracker r0;
    public boolean s0;
    public final /* synthetic */ yc8 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc8(yc8 yc8Var, Context context) {
        super(context, null);
        this.t0 = yc8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean X() {
        AnimatorSet animatorSet;
        yc8 yc8Var = this.t0;
        xc8[] xc8VarArr = yc8Var.n;
        if (!yc8Var.s) {
            return false;
        }
        if (!yc8Var.x) {
            if (Math.abs(xc8VarArr[1].getTranslationX()) < 1.0f) {
                xc8VarArr[0].setTranslationX(r1.getMeasuredWidth() * (yc8Var.w ? -1 : 1));
                xc8VarArr[1].setTranslationX(0.0f);
                animatorSet = yc8Var.r;
                if (animatorSet != null) {
                }
                yc8Var.s = false;
            }
            return yc8Var.s;
        }
        if (Math.abs(xc8VarArr[0].getTranslationX()) < 1.0f) {
            xc8VarArr[0].setTranslationX(0.0f);
            xc8VarArr[1].setTranslationX(xc8VarArr[0].getMeasuredWidth() * (yc8Var.w ? 1 : -1));
            animatorSet = yc8Var.r;
            if (animatorSet != null) {
                animatorSet.cancel();
                yc8Var.r = null;
            }
            yc8Var.s = false;
        }
        return yc8Var.s;
    }

    public final boolean Y(MotionEvent motionEvent, boolean z) {
        a aVar;
        yc8 yc8Var = this.t0;
        xc8[] xc8VarArr = yc8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = yc8Var.h;
        int i = scrollSlidingTextTabStrip.P.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.o0 = false;
        this.n0 = true;
        this.p0 = (int) motionEvent.getX();
        aVar = ((e) yc8Var).actionBar;
        aVar.setEnabled(false);
        yc8Var.h.setEnabled(false);
        xc8 xc8Var = xc8VarArr[1];
        xc8Var.b = i;
        xc8Var.setVisibility(0);
        yc8Var.w = z;
        yc8Var.n0(true);
        if (z) {
            xc8VarArr[1].setTranslationX(xc8VarArr[0].getMeasuredWidth());
            return true;
        }
        xc8VarArr[1].setTranslationX(-xc8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        yc8 yc8Var = this.t0;
        aVar = ((e) yc8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) yc8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, xrb.j0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        yc8 yc8Var = this.t0;
        Paint paint = yc8Var.f;
        paint.setColor(xrb.w0(null, xrb.a7, false));
        aVar = ((e) yc8Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) yc8Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + measuredHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return X() || this.t0.h.I || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0091  */
    @Override // rqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        vu3 vu3Var;
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        int M = hl.M(20.0f);
        yc8 yc8Var = this.t0;
        int emojiPadding = (M < 0 || hl.E || hl.P1()) ? 0 : yc8Var.d.getEmojiPadding();
        setBottomClip(emojiPadding);
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight3 = childAt.getMeasuredHeight();
                int i12 = layoutParams.gravity;
                if (i12 == -1) {
                    i12 = 51;
                }
                int i13 = i12 & lq7.w1;
                int i14 = i12 & 7;
                if (i14 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i14 != 5) {
                    i7 = getPaddingLeft() + layoutParams.leftMargin;
                    if (i13 == 16) {
                        if (i13 == 48) {
                            i10 = layoutParams.topMargin + getPaddingTop();
                        } else if (i13 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = se4.f(i4, emojiPadding, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        vu3Var = yc8Var.d;
                        if (vu3Var != null && vu3Var.l(childAt)) {
                            if (hl.P1()) {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - emojiPadding) - i2) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    vu3Var = yc8Var.d;
                    if (vu3Var != null) {
                        if (hl.P1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = ((i3 - i) - measuredWidth) - layoutParams.rightMargin;
                    i6 = getPaddingRight();
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                vu3Var = yc8Var.d;
                if (vu3Var != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        R();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0075 A[EDGE_INSN: B:18:0x0075->B:19:0x0075 BREAK  A[LOOP:0: B:7:0x004d->B:15:0x0072], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0052  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        a aVar;
        int i3;
        a aVar2;
        int i4;
        xc8[] xc8VarArr;
        int childCount;
        int i5;
        a aVar3;
        ra9 ra9Var;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        yc8 yc8Var = this.t0;
        aVar = ((e) yc8Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        if (hl.M(20.0f) < 0) {
            this.s0 = true;
            yc8Var.d.j();
            this.s0 = false;
        } else if (!hl.E) {
            size2 -= yc8Var.d.getEmojiPadding();
            i3 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
            aVar2 = ((e) yc8Var).actionBar;
            int measuredHeight = aVar2.getMeasuredHeight();
            this.s0 = true;
            i4 = 0;
            while (true) {
                xc8VarArr = yc8Var.n;
                if (i4 < xc8VarArr.length) {
                    break;
                }
                xc8 xc8Var = xc8VarArr[i4];
                if (xc8Var != null && (ra9Var = (ra9) xc8Var.f) != null) {
                    ra9Var.setPadding(hl.M(4.0f), hl.M(4.0f) + measuredHeight, hl.M(4.0f), hl.M(4.0f));
                }
                i4++;
            }
            this.s0 = false;
            childCount = getChildCount();
            for (i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt != null && childAt.getVisibility() != 8) {
                    aVar3 = ((e) yc8Var).actionBar;
                    if (childAt != aVar3) {
                        vu3 vu3Var = yc8Var.d;
                        if (vu3Var == null || !vu3Var.l(childAt)) {
                            measureChildWithMargins(childAt, i, 0, i3, 0);
                        } else if (!hl.E && !hl.P1()) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                        } else if (hl.P1()) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(hl.M(hl.P1() ? 200.0f : 320.0f), getPaddingTop() + (size2 - hl.m)), TLObject.FLAG_30));
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - hl.m), TLObject.FLAG_30));
                        }
                    }
                }
            }
        }
        i3 = i2;
        aVar2 = ((e) yc8Var).actionBar;
        int measuredHeight2 = aVar2.getMeasuredHeight();
        this.s0 = true;
        i4 = 0;
        while (true) {
            xc8VarArr = yc8Var.n;
            if (i4 < xc8VarArr.length) {
            }
            i4++;
        }
        this.s0 = false;
        childCount = getChildCount();
        while (i5 < childCount) {
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zm5 zm5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        yc8 yc8Var = this.t0;
        xc8[] xc8VarArr = yc8Var.n;
        zm5Var = ((e) yc8Var).parentLayout;
        if (((ActionBarLayout) zm5Var).h() || X()) {
            return false;
        }
        if (motionEvent != null) {
            VelocityTracker velocityTracker = this.r0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.r0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !this.n0 && !this.o0) {
            this.m0 = motionEvent.getPointerId(0);
            this.o0 = true;
            this.p0 = (int) motionEvent.getX();
            this.q0 = (int) motionEvent.getY();
            this.r0.clear();
        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.m0) {
            int x = (int) (motionEvent.getX() - this.p0);
            int abs = Math.abs(((int) motionEvent.getY()) - this.q0);
            if (this.n0 && (!yc8Var.w ? x < 0 : x > 0)) {
                if (!Y(motionEvent, x < 0)) {
                    this.o0 = true;
                    this.n0 = false;
                    xc8VarArr[0].setTranslationX(0.0f);
                    xc8VarArr[1].setTranslationX(yc8Var.w ? xc8VarArr[0].getMeasuredWidth() : -xc8VarArr[0].getMeasuredWidth());
                    yc8Var.h.i(0.0f, xc8VarArr[1].b);
                }
            }
            if (!this.o0 || this.n0) {
                if (this.n0) {
                    xc8VarArr[0].setTranslationX(x);
                    if (yc8Var.w) {
                        xc8VarArr[1].setTranslationX(xc8VarArr[0].getMeasuredWidth() + x);
                    } else {
                        xc8VarArr[1].setTranslationX(x - xc8VarArr[0].getMeasuredWidth());
                    }
                    yc8Var.h.i(Math.abs(x) / xc8VarArr[0].getMeasuredWidth(), xc8VarArr[1].b);
                }
            } else if (Math.abs(x) >= hl.a1(true, 0.3f) && Math.abs(x) > abs) {
                Y(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.m0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.r0.computeCurrentVelocity(1000, yc8Var.y);
            if (motionEvent == null || motionEvent.getAction() == 3) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = this.r0.getXVelocity();
                f2 = this.r0.getYVelocity();
                if (!this.n0 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    Y(motionEvent, f < 0.0f);
                }
            }
            if (this.n0) {
                float x2 = xc8VarArr[0].getX();
                yc8Var.r = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) xc8VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                yc8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = yc8Var.w;
                    AnimatorSet animatorSet = yc8Var.r;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(xc8VarArr[0], (Property<xc8, Float>) property, 0.0f), ObjectAnimator.ofFloat(xc8VarArr[1], (Property<xc8, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(xc8VarArr[0], (Property<xc8, Float>) property, 0.0f), ObjectAnimator.ofFloat(xc8VarArr[1], (Property<xc8, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = xc8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = yc8Var.w;
                    AnimatorSet animatorSet2 = yc8Var.r;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(xc8VarArr[0], (Property<xc8, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(xc8VarArr[1], (Property<xc8, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(xc8VarArr[0], (Property<xc8, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(xc8VarArr[1], (Property<xc8, Float>) property, 0.0f));
                    }
                }
                yc8Var.r.setInterpolator(yc8.E);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (hl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                yc8Var.r.setDuration(Math.max(lq7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                yc8Var.r.addListener(new sb8(this, (byte) 2));
                yc8Var.r.start();
                yc8Var.s = true;
                this.n0 = false;
            } else {
                this.o0 = false;
                aVar = ((e) yc8Var).actionBar;
                aVar.setEnabled(true);
                yc8Var.h.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.r0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.r0 = null;
            }
        }
        return this.n0;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.s0) {
            return;
        }
        super.requestLayout();
    }
}
