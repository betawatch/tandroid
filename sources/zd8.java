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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zd8 extends vra {
    public int m0;
    public boolean n0;
    public boolean o0;
    public int p0;
    public int q0;
    public VelocityTracker r0;
    public boolean s0;
    public final /* synthetic */ be8 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd8(be8 be8Var, Context context) {
        super(context, null);
        this.t0 = be8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean X() {
        AnimatorSet animatorSet;
        be8 be8Var = this.t0;
        ae8[] ae8VarArr = be8Var.n;
        if (!be8Var.s) {
            return false;
        }
        if (!be8Var.x) {
            if (Math.abs(ae8VarArr[1].getTranslationX()) < 1.0f) {
                ae8VarArr[0].setTranslationX(r1.getMeasuredWidth() * (be8Var.w ? -1 : 1));
                ae8VarArr[1].setTranslationX(0.0f);
                animatorSet = be8Var.r;
                if (animatorSet != null) {
                }
                be8Var.s = false;
            }
            return be8Var.s;
        }
        if (Math.abs(ae8VarArr[0].getTranslationX()) < 1.0f) {
            ae8VarArr[0].setTranslationX(0.0f);
            ae8VarArr[1].setTranslationX(ae8VarArr[0].getMeasuredWidth() * (be8Var.w ? 1 : -1));
            animatorSet = be8Var.r;
            if (animatorSet != null) {
                animatorSet.cancel();
                be8Var.r = null;
            }
            be8Var.s = false;
        }
        return be8Var.s;
    }

    public final boolean Y(MotionEvent motionEvent, boolean z) {
        a aVar;
        be8 be8Var = this.t0;
        ae8[] ae8VarArr = be8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = be8Var.h;
        int i = scrollSlidingTextTabStrip.P.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.o0 = false;
        this.n0 = true;
        this.p0 = (int) motionEvent.getX();
        aVar = ((e) be8Var).actionBar;
        aVar.setEnabled(false);
        be8Var.h.setEnabled(false);
        ae8 ae8Var = ae8VarArr[1];
        ae8Var.e = i;
        ae8Var.setVisibility(0);
        be8Var.w = z;
        be8Var.n0(true);
        if (z) {
            ae8VarArr[1].setTranslationX(ae8VarArr[0].getMeasuredWidth());
            return true;
        }
        ae8VarArr[1].setTranslationX(-ae8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // vra, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        be8 be8Var = this.t0;
        aVar = ((e) be8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) be8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, ctb.j0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        be8 be8Var = this.t0;
        Paint paint = be8Var.f;
        paint.setColor(ctb.w0(null, ctb.a7, false));
        aVar = ((e) be8Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) be8Var).actionBar;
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
    @Override // vra, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        uv3 uv3Var;
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        int M = gl.M(20.0f);
        be8 be8Var = this.t0;
        int emojiPadding = (M < 0 || gl.E || gl.P1()) ? 0 : be8Var.d.getEmojiPadding();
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
                int i13 = i12 & nr7.w1;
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
                            i8 = of4.f(i4, emojiPadding, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        uv3Var = be8Var.d;
                        if (uv3Var != null && uv3Var.n(childAt)) {
                            if (gl.P1()) {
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
                    uv3Var = be8Var.d;
                    if (uv3Var != null) {
                        if (gl.P1()) {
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
                uv3Var = be8Var.d;
                if (uv3Var != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        R();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0073 A[EDGE_INSN: B:18:0x0073->B:19:0x0073 BREAK  A[LOOP:0: B:7:0x004d->B:15:0x0070], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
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
        ae8[] ae8VarArr;
        int childCount;
        int i5;
        a aVar3;
        tb9 tb9Var;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        be8 be8Var = this.t0;
        aVar = ((e) be8Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        if (gl.M(20.0f) < 0) {
            this.s0 = true;
            be8Var.d.k();
            this.s0 = false;
        } else if (!gl.E) {
            size2 -= be8Var.d.getEmojiPadding();
            i3 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
            aVar2 = ((e) be8Var).actionBar;
            int measuredHeight = aVar2.getMeasuredHeight();
            this.s0 = true;
            i4 = 0;
            while (true) {
                ae8VarArr = be8Var.n;
                if (i4 < ae8VarArr.length) {
                    break;
                }
                ae8 ae8Var = ae8VarArr[i4];
                if (ae8Var != null && (tb9Var = ae8Var.d) != null) {
                    tb9Var.setPadding(gl.M(4.0f), gl.M(4.0f) + measuredHeight, gl.M(4.0f), gl.M(4.0f));
                }
                i4++;
            }
            this.s0 = false;
            childCount = getChildCount();
            for (i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt != null && childAt.getVisibility() != 8) {
                    aVar3 = ((e) be8Var).actionBar;
                    if (childAt != aVar3) {
                        uv3 uv3Var = be8Var.d;
                        if (uv3Var == null || !uv3Var.n(childAt)) {
                            measureChildWithMargins(childAt, i, 0, i3, 0);
                        } else if (!gl.E && !gl.P1()) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                        } else if (gl.P1()) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(gl.P1() ? 200.0f : 320.0f), getPaddingTop() + (size2 - gl.m)), TLObject.FLAG_30));
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - gl.m), TLObject.FLAG_30));
                        }
                    }
                }
            }
        }
        i3 = i2;
        aVar2 = ((e) be8Var).actionBar;
        int measuredHeight2 = aVar2.getMeasuredHeight();
        this.s0 = true;
        i4 = 0;
        while (true) {
            ae8VarArr = be8Var.n;
            if (i4 < ae8VarArr.length) {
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
        xn5 xn5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        be8 be8Var = this.t0;
        ae8[] ae8VarArr = be8Var.n;
        xn5Var = ((e) be8Var).parentLayout;
        if (((ActionBarLayout) xn5Var).h() || X()) {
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
            if (this.n0 && (!be8Var.w ? x < 0 : x > 0)) {
                if (!Y(motionEvent, x < 0)) {
                    this.o0 = true;
                    this.n0 = false;
                    ae8VarArr[0].setTranslationX(0.0f);
                    ae8VarArr[1].setTranslationX(be8Var.w ? ae8VarArr[0].getMeasuredWidth() : -ae8VarArr[0].getMeasuredWidth());
                    be8Var.h.i(0.0f, ae8VarArr[1].e);
                }
            }
            if (!this.o0 || this.n0) {
                if (this.n0) {
                    ae8VarArr[0].setTranslationX(x);
                    if (be8Var.w) {
                        ae8VarArr[1].setTranslationX(ae8VarArr[0].getMeasuredWidth() + x);
                    } else {
                        ae8VarArr[1].setTranslationX(x - ae8VarArr[0].getMeasuredWidth());
                    }
                    be8Var.h.i(Math.abs(x) / ae8VarArr[0].getMeasuredWidth(), ae8VarArr[1].e);
                }
            } else if (Math.abs(x) >= gl.a1(true, 0.3f) && Math.abs(x) > abs) {
                Y(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.m0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.r0.computeCurrentVelocity(1000, be8Var.y);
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
                float x2 = ae8VarArr[0].getX();
                be8Var.r = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) ae8VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                be8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = be8Var.w;
                    AnimatorSet animatorSet = be8Var.r;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ae8VarArr[0], (Property<ae8, Float>) property, 0.0f), ObjectAnimator.ofFloat(ae8VarArr[1], (Property<ae8, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ae8VarArr[0], (Property<ae8, Float>) property, 0.0f), ObjectAnimator.ofFloat(ae8VarArr[1], (Property<ae8, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = ae8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = be8Var.w;
                    AnimatorSet animatorSet2 = be8Var.r;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ae8VarArr[0], (Property<ae8, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(ae8VarArr[1], (Property<ae8, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ae8VarArr[0], (Property<ae8, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(ae8VarArr[1], (Property<ae8, Float>) property, 0.0f));
                    }
                }
                be8Var.r.setInterpolator(be8.E);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (gl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                be8Var.r.setDuration(Math.max(nr7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                be8Var.r.addListener(new ta8(this, (byte) 4));
                be8Var.r.start();
                be8Var.s = true;
                this.n0 = false;
            } else {
                this.o0 = false;
                aVar = ((e) be8Var).actionBar;
                aVar.setEnabled(true);
                be8Var.h.setEnabled(true);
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
