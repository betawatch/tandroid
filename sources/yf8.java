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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yf8 extends bua {
    public int q0;
    public boolean r0;
    public boolean s0;
    public int t0;
    public int u0;
    public VelocityTracker v0;
    public boolean w0;
    public final /* synthetic */ ag8 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf8(ag8 ag8Var, Context context) {
        super(context, null);
        this.x0 = ag8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z() {
        AnimatorSet animatorSet;
        ag8 ag8Var = this.x0;
        zf8[] zf8VarArr = ag8Var.n;
        if (!ag8Var.s) {
            return false;
        }
        if (!ag8Var.x) {
            if (Math.abs(zf8VarArr[1].getTranslationX()) < 1.0f) {
                zf8VarArr[0].setTranslationX(r1.getMeasuredWidth() * (ag8Var.w ? -1 : 1));
                zf8VarArr[1].setTranslationX(0.0f);
                animatorSet = ag8Var.r;
                if (animatorSet != null) {
                }
                ag8Var.s = false;
            }
            return ag8Var.s;
        }
        if (Math.abs(zf8VarArr[0].getTranslationX()) < 1.0f) {
            zf8VarArr[0].setTranslationX(0.0f);
            zf8VarArr[1].setTranslationX(zf8VarArr[0].getMeasuredWidth() * (ag8Var.w ? 1 : -1));
            animatorSet = ag8Var.r;
            if (animatorSet != null) {
                animatorSet.cancel();
                ag8Var.r = null;
            }
            ag8Var.s = false;
        }
        return ag8Var.s;
    }

    public final boolean a0(MotionEvent motionEvent, boolean z) {
        a aVar;
        ag8 ag8Var = this.x0;
        zf8[] zf8VarArr = ag8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = ag8Var.h;
        int i = scrollSlidingTextTabStrip.P.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.s0 = false;
        this.r0 = true;
        this.t0 = (int) motionEvent.getX();
        aVar = ((e) ag8Var).actionBar;
        aVar.setEnabled(false);
        ag8Var.h.setEnabled(false);
        zf8 zf8Var = zf8VarArr[1];
        zf8Var.e = i;
        zf8Var.setVisibility(0);
        ag8Var.w = z;
        ag8Var.o0(true);
        if (z) {
            zf8VarArr[1].setTranslationX(zf8VarArr[0].getMeasuredWidth());
            return true;
        }
        zf8VarArr[1].setTranslationX(-zf8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // bua, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        ag8 ag8Var = this.x0;
        aVar = ((e) ag8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) ag8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, lvb.j0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        ag8 ag8Var = this.x0;
        Paint paint = ag8Var.f;
        paint.setColor(lvb.w0(null, lvb.a7, false));
        aVar = ((e) ag8Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) ag8Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + measuredHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return Z() || this.x0.h.I || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0091  */
    @Override // bua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        pw3 pw3Var;
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        int M = pl.M(20.0f);
        ag8 ag8Var = this.x0;
        int emojiPadding = (M < 0 || pl.E || pl.Q1()) ? 0 : ag8Var.d.getEmojiPadding();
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
                int i13 = i12 & rt7.w1;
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
                            i8 = tg4.f(i4, emojiPadding, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        pw3Var = ag8Var.d;
                        if (pw3Var != null && pw3Var.n(childAt)) {
                            if (pl.Q1()) {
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
                    pw3Var = ag8Var.d;
                    if (pw3Var != null) {
                        if (pl.Q1()) {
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
                pw3Var = ag8Var.d;
                if (pw3Var != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        S();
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
        zf8[] zf8VarArr;
        int childCount;
        int i5;
        a aVar3;
        td9 td9Var;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        ag8 ag8Var = this.x0;
        aVar = ((e) ag8Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        if (pl.M(20.0f) < 0) {
            this.w0 = true;
            ag8Var.d.k();
            this.w0 = false;
        } else if (!pl.E) {
            size2 -= ag8Var.d.getEmojiPadding();
            i3 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
            aVar2 = ((e) ag8Var).actionBar;
            int measuredHeight = aVar2.getMeasuredHeight();
            this.w0 = true;
            i4 = 0;
            while (true) {
                zf8VarArr = ag8Var.n;
                if (i4 < zf8VarArr.length) {
                    break;
                }
                zf8 zf8Var = zf8VarArr[i4];
                if (zf8Var != null && (td9Var = zf8Var.d) != null) {
                    td9Var.setPadding(pl.M(4.0f), pl.M(4.0f) + measuredHeight, pl.M(4.0f), pl.M(4.0f));
                }
                i4++;
            }
            this.w0 = false;
            childCount = getChildCount();
            for (i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt != null && childAt.getVisibility() != 8) {
                    aVar3 = ((e) ag8Var).actionBar;
                    if (childAt != aVar3) {
                        pw3 pw3Var = ag8Var.d;
                        if (pw3Var == null || !pw3Var.n(childAt)) {
                            measureChildWithMargins(childAt, i, 0, i3, 0);
                        } else if (!pl.E && !pl.Q1()) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                        } else if (pl.Q1()) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(pl.Q1() ? 200.0f : 320.0f), getPaddingTop() + (size2 - pl.m)), TLObject.FLAG_30));
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - pl.m), TLObject.FLAG_30));
                        }
                    }
                }
            }
        }
        i3 = i2;
        aVar2 = ((e) ag8Var).actionBar;
        int measuredHeight2 = aVar2.getMeasuredHeight();
        this.w0 = true;
        i4 = 0;
        while (true) {
            zf8VarArr = ag8Var.n;
            if (i4 < zf8VarArr.length) {
            }
            i4++;
        }
        this.w0 = false;
        childCount = getChildCount();
        while (i5 < childCount) {
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zo5 zo5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        ag8 ag8Var = this.x0;
        zf8[] zf8VarArr = ag8Var.n;
        zo5Var = ((e) ag8Var).parentLayout;
        if (((ActionBarLayout) zo5Var).h() || Z()) {
            return false;
        }
        if (motionEvent != null) {
            VelocityTracker velocityTracker = this.v0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.v0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !this.r0 && !this.s0) {
            this.q0 = motionEvent.getPointerId(0);
            this.s0 = true;
            this.t0 = (int) motionEvent.getX();
            this.u0 = (int) motionEvent.getY();
            this.v0.clear();
        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.q0) {
            int x = (int) (motionEvent.getX() - this.t0);
            int abs = Math.abs(((int) motionEvent.getY()) - this.u0);
            if (this.r0 && (!ag8Var.w ? x < 0 : x > 0)) {
                if (!a0(motionEvent, x < 0)) {
                    this.s0 = true;
                    this.r0 = false;
                    zf8VarArr[0].setTranslationX(0.0f);
                    zf8VarArr[1].setTranslationX(ag8Var.w ? zf8VarArr[0].getMeasuredWidth() : -zf8VarArr[0].getMeasuredWidth());
                    ag8Var.h.i(0.0f, zf8VarArr[1].e);
                }
            }
            if (!this.s0 || this.r0) {
                if (this.r0) {
                    zf8VarArr[0].setTranslationX(x);
                    if (ag8Var.w) {
                        zf8VarArr[1].setTranslationX(zf8VarArr[0].getMeasuredWidth() + x);
                    } else {
                        zf8VarArr[1].setTranslationX(x - zf8VarArr[0].getMeasuredWidth());
                    }
                    ag8Var.h.i(Math.abs(x) / zf8VarArr[0].getMeasuredWidth(), zf8VarArr[1].e);
                }
            } else if (Math.abs(x) >= pl.b1(true, 0.3f) && Math.abs(x) > abs) {
                a0(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.q0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.v0.computeCurrentVelocity(1000, ag8Var.y);
            if (motionEvent == null || motionEvent.getAction() == 3) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = this.v0.getXVelocity();
                f2 = this.v0.getYVelocity();
                if (!this.r0 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    a0(motionEvent, f < 0.0f);
                }
            }
            if (this.r0) {
                float x2 = zf8VarArr[0].getX();
                ag8Var.r = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) zf8VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ag8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = ag8Var.w;
                    AnimatorSet animatorSet = ag8Var.r;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(zf8VarArr[0], (Property<zf8, Float>) property, 0.0f), ObjectAnimator.ofFloat(zf8VarArr[1], (Property<zf8, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(zf8VarArr[0], (Property<zf8, Float>) property, 0.0f), ObjectAnimator.ofFloat(zf8VarArr[1], (Property<zf8, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = zf8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = ag8Var.w;
                    AnimatorSet animatorSet2 = ag8Var.r;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(zf8VarArr[0], (Property<zf8, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(zf8VarArr[1], (Property<zf8, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(zf8VarArr[0], (Property<zf8, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(zf8VarArr[1], (Property<zf8, Float>) property, 0.0f));
                    }
                }
                ag8Var.r.setInterpolator(ag8.E);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (pl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                ag8Var.r.setDuration(Math.max(rt7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                ag8Var.r.addListener(new e58(this, (byte) 8));
                ag8Var.r.start();
                ag8Var.s = true;
                this.r0 = false;
            } else {
                this.s0 = false;
                aVar = ((e) ag8Var).actionBar;
                aVar.setEnabled(true);
                ag8Var.h.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.v0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.v0 = null;
            }
        }
        return this.r0;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.w0) {
            return;
        }
        super.requestLayout();
    }
}
