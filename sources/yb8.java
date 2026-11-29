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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yb8 extends rpa {
    public int m0;
    public boolean n0;
    public boolean o0;
    public int p0;
    public int q0;
    public VelocityTracker r0;
    public boolean s0;
    public final /* synthetic */ ac8 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb8(ac8 ac8Var, Context context) {
        super(context, null);
        this.t0 = ac8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean X() {
        AnimatorSet animatorSet;
        ac8 ac8Var = this.t0;
        zb8[] zb8VarArr = ac8Var.n;
        if (!ac8Var.s) {
            return false;
        }
        if (!ac8Var.x) {
            if (Math.abs(zb8VarArr[1].getTranslationX()) < 1.0f) {
                zb8VarArr[0].setTranslationX(r1.getMeasuredWidth() * (ac8Var.w ? -1 : 1));
                zb8VarArr[1].setTranslationX(0.0f);
                animatorSet = ac8Var.r;
                if (animatorSet != null) {
                }
                ac8Var.s = false;
            }
            return ac8Var.s;
        }
        if (Math.abs(zb8VarArr[0].getTranslationX()) < 1.0f) {
            zb8VarArr[0].setTranslationX(0.0f);
            zb8VarArr[1].setTranslationX(zb8VarArr[0].getMeasuredWidth() * (ac8Var.w ? 1 : -1));
            animatorSet = ac8Var.r;
            if (animatorSet != null) {
                animatorSet.cancel();
                ac8Var.r = null;
            }
            ac8Var.s = false;
        }
        return ac8Var.s;
    }

    public final boolean Y(MotionEvent motionEvent, boolean z) {
        a aVar;
        ac8 ac8Var = this.t0;
        zb8[] zb8VarArr = ac8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = ac8Var.h;
        int i = scrollSlidingTextTabStrip.P.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.o0 = false;
        this.n0 = true;
        this.p0 = (int) motionEvent.getX();
        aVar = ((e) ac8Var).actionBar;
        aVar.setEnabled(false);
        ac8Var.h.setEnabled(false);
        zb8 zb8Var = zb8VarArr[1];
        zb8Var.b = i;
        zb8Var.setVisibility(0);
        ac8Var.w = z;
        ac8Var.o0(true);
        if (z) {
            zb8VarArr[1].setTranslationX(zb8VarArr[0].getMeasuredWidth());
            return true;
        }
        zb8VarArr[1].setTranslationX(-zb8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        ac8 ac8Var = this.t0;
        aVar = ((e) ac8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) ac8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, brb.j0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        ac8 ac8Var = this.t0;
        Paint paint = ac8Var.f;
        paint.setColor(brb.w0(null, brb.a7, false));
        aVar = ((e) ac8Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) ac8Var).actionBar;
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
    @Override // rpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        qv3 qv3Var;
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        int L = hm.L(20.0f);
        ac8 ac8Var = this.t0;
        int emojiPadding = (L < 0 || hm.E || hm.O1()) ? 0 : ac8Var.d.getEmojiPadding();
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
                int i13 = i12 & op7.w1;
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
                            i8 = te4.f(i4, emojiPadding, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        qv3Var = ac8Var.d;
                        if (qv3Var != null && qv3Var.l(childAt)) {
                            if (hm.O1()) {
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
                    qv3Var = ac8Var.d;
                    if (qv3Var != null) {
                        if (hm.O1()) {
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
                qv3Var = ac8Var.d;
                if (qv3Var != null) {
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
        zb8[] zb8VarArr;
        int childCount;
        int i5;
        a aVar3;
        u99 u99Var;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        ac8 ac8Var = this.t0;
        aVar = ((e) ac8Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        if (hm.L(20.0f) < 0) {
            this.s0 = true;
            ac8Var.d.j();
            this.s0 = false;
        } else if (!hm.E) {
            size2 -= ac8Var.d.getEmojiPadding();
            i3 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
            aVar2 = ((e) ac8Var).actionBar;
            int measuredHeight = aVar2.getMeasuredHeight();
            this.s0 = true;
            i4 = 0;
            while (true) {
                zb8VarArr = ac8Var.n;
                if (i4 < zb8VarArr.length) {
                    break;
                }
                zb8 zb8Var = zb8VarArr[i4];
                if (zb8Var != null && (u99Var = (u99) zb8Var.f) != null) {
                    u99Var.setPadding(hm.L(4.0f), hm.L(4.0f) + measuredHeight, hm.L(4.0f), hm.L(4.0f));
                }
                i4++;
            }
            this.s0 = false;
            childCount = getChildCount();
            for (i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt != null && childAt.getVisibility() != 8) {
                    aVar3 = ((e) ac8Var).actionBar;
                    if (childAt != aVar3) {
                        qv3 qv3Var = ac8Var.d;
                        if (qv3Var == null || !qv3Var.l(childAt)) {
                            measureChildWithMargins(childAt, i, 0, i3, 0);
                        } else if (!hm.E && !hm.O1()) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                        } else if (hm.O1()) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(hm.L(hm.O1() ? 200.0f : 320.0f), getPaddingTop() + (size2 - hm.m)), TLObject.FLAG_30));
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - hm.m), TLObject.FLAG_30));
                        }
                    }
                }
            }
        }
        i3 = i2;
        aVar2 = ((e) ac8Var).actionBar;
        int measuredHeight2 = aVar2.getMeasuredHeight();
        this.s0 = true;
        i4 = 0;
        while (true) {
            zb8VarArr = ac8Var.n;
            if (i4 < zb8VarArr.length) {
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
        qm5 qm5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        ac8 ac8Var = this.t0;
        zb8[] zb8VarArr = ac8Var.n;
        qm5Var = ((e) ac8Var).parentLayout;
        if (((ActionBarLayout) qm5Var).h() || X()) {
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
            if (this.n0 && (!ac8Var.w ? x < 0 : x > 0)) {
                if (!Y(motionEvent, x < 0)) {
                    this.o0 = true;
                    this.n0 = false;
                    zb8VarArr[0].setTranslationX(0.0f);
                    zb8VarArr[1].setTranslationX(ac8Var.w ? zb8VarArr[0].getMeasuredWidth() : -zb8VarArr[0].getMeasuredWidth());
                    ac8Var.h.i(0.0f, zb8VarArr[1].b);
                }
            }
            if (!this.o0 || this.n0) {
                if (this.n0) {
                    zb8VarArr[0].setTranslationX(x);
                    if (ac8Var.w) {
                        zb8VarArr[1].setTranslationX(zb8VarArr[0].getMeasuredWidth() + x);
                    } else {
                        zb8VarArr[1].setTranslationX(x - zb8VarArr[0].getMeasuredWidth());
                    }
                    ac8Var.h.i(Math.abs(x) / zb8VarArr[0].getMeasuredWidth(), zb8VarArr[1].b);
                }
            } else if (Math.abs(x) >= hm.Z0(true, 0.3f) && Math.abs(x) > abs) {
                Y(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.m0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.r0.computeCurrentVelocity(1000, ac8Var.y);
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
                float x2 = zb8VarArr[0].getX();
                ac8Var.r = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) zb8VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ac8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = ac8Var.w;
                    AnimatorSet animatorSet = ac8Var.r;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(zb8VarArr[0], (Property<zb8, Float>) property, 0.0f), ObjectAnimator.ofFloat(zb8VarArr[1], (Property<zb8, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(zb8VarArr[0], (Property<zb8, Float>) property, 0.0f), ObjectAnimator.ofFloat(zb8VarArr[1], (Property<zb8, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = zb8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = ac8Var.w;
                    AnimatorSet animatorSet2 = ac8Var.r;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(zb8VarArr[0], (Property<zb8, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(zb8VarArr[1], (Property<zb8, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(zb8VarArr[0], (Property<zb8, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(zb8VarArr[1], (Property<zb8, Float>) property, 0.0f));
                    }
                }
                ac8Var.r.setInterpolator(ac8.E);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float I = (hm.I(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                ac8Var.r.setDuration(Math.max(op7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(I / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                ac8Var.r.addListener(new t88(this, (byte) 4));
                ac8Var.r.start();
                ac8Var.s = true;
                this.n0 = false;
            } else {
                this.o0 = false;
                aVar = ((e) ac8Var).actionBar;
                aVar.setEnabled(true);
                ac8Var.h.setEnabled(true);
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
