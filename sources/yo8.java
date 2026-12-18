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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yo8 extends l4b {
    public int a0;
    public boolean b0;
    public boolean c0;
    public int d0;
    public int e0;
    public VelocityTracker f0;
    public boolean g0;
    public final /* synthetic */ ap8 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo8(ap8 ap8Var, Context context) {
        super(context, null);
        this.h0 = ap8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R() {
        AnimatorSet animatorSet;
        ap8 ap8Var = this.h0;
        zo8[] zo8VarArr = ap8Var.n;
        if (!ap8Var.s) {
            return false;
        }
        if (!ap8Var.x) {
            if (Math.abs(zo8VarArr[1].getTranslationX()) < 1.0f) {
                zo8VarArr[0].setTranslationX(r1.getMeasuredWidth() * (ap8Var.w ? -1 : 1));
                zo8VarArr[1].setTranslationX(0.0f);
                animatorSet = ap8Var.r;
                if (animatorSet != null) {
                }
                ap8Var.s = false;
            }
            return ap8Var.s;
        }
        if (Math.abs(zo8VarArr[0].getTranslationX()) < 1.0f) {
            zo8VarArr[0].setTranslationX(0.0f);
            zo8VarArr[1].setTranslationX(zo8VarArr[0].getMeasuredWidth() * (ap8Var.w ? 1 : -1));
            animatorSet = ap8Var.r;
            if (animatorSet != null) {
                animatorSet.cancel();
                ap8Var.r = null;
            }
            ap8Var.s = false;
        }
        return ap8Var.s;
    }

    public final boolean S(MotionEvent motionEvent, boolean z) {
        a aVar;
        ap8 ap8Var = this.h0;
        zo8[] zo8VarArr = ap8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = ap8Var.h;
        int i = scrollSlidingTextTabStrip.S.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c0 = false;
        this.b0 = true;
        this.d0 = (int) motionEvent.getX();
        aVar = ((e) ap8Var).actionBar;
        aVar.setEnabled(false);
        ap8Var.h.setEnabled(false);
        zo8 zo8Var = zo8VarArr[1];
        zo8Var.e = i;
        zo8Var.setVisibility(0);
        ap8Var.w = z;
        ap8Var.v0(true);
        if (z) {
            zo8VarArr[1].setTranslationX(zo8VarArr[0].getMeasuredWidth());
            return true;
        }
        zo8VarArr[1].setTranslationX(-zo8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        ap8 ap8Var = this.h0;
        aVar = ((e) ap8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) ap8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, j6c.h0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        ap8 ap8Var = this.h0;
        Paint paint = ap8Var.f;
        paint.setColor(j6c.v0(null, j6c.U6, false));
        aVar = ((e) ap8Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) ap8Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + measuredHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return R() || this.h0.h.L || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0091  */
    @Override // l4b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        yz3 yz3Var;
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        int M = cm.M(20.0f);
        ap8 ap8Var = this.h0;
        int emojiPadding = (M < 0 || cm.E || cm.R1()) ? 0 : ap8Var.d.getEmojiPadding();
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
                int i13 = i12 & v18.w1;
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
                            i8 = ((i4 - emojiPadding) - i2) - measuredHeight3;
                            i9 = layoutParams.bottomMargin;
                        }
                        yz3Var = ap8Var.d;
                        if (yz3Var != null && yz3Var.n(childAt)) {
                            if (cm.R1()) {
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
                    yz3Var = ap8Var.d;
                    if (yz3Var != null) {
                        if (cm.R1()) {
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
                yz3Var = ap8Var.d;
                if (yz3Var != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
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
        zo8[] zo8VarArr;
        int childCount;
        int i5;
        a aVar3;
        bn9 bn9Var;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        ap8 ap8Var = this.h0;
        aVar = ((e) ap8Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        if (cm.M(20.0f) < 0) {
            this.g0 = true;
            ap8Var.d.k();
            this.g0 = false;
        } else if (!cm.E) {
            size2 -= ap8Var.d.getEmojiPadding();
            i3 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
            aVar2 = ((e) ap8Var).actionBar;
            int measuredHeight = aVar2.getMeasuredHeight();
            this.g0 = true;
            i4 = 0;
            while (true) {
                zo8VarArr = ap8Var.n;
                if (i4 < zo8VarArr.length) {
                    break;
                }
                zo8 zo8Var = zo8VarArr[i4];
                if (zo8Var != null && (bn9Var = zo8Var.d) != null) {
                    bn9Var.setPadding(cm.M(4.0f), cm.M(4.0f) + measuredHeight, cm.M(4.0f), cm.M(4.0f));
                }
                i4++;
            }
            this.g0 = false;
            childCount = getChildCount();
            for (i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt != null && childAt.getVisibility() != 8) {
                    aVar3 = ((e) ap8Var).actionBar;
                    if (childAt != aVar3) {
                        yz3 yz3Var = ap8Var.d;
                        if (yz3Var == null || !yz3Var.n(childAt)) {
                            measureChildWithMargins(childAt, i, 0, i3, 0);
                        } else if (!cm.E && !cm.R1()) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                        } else if (cm.R1()) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(cm.R1() ? 200.0f : 320.0f), getPaddingTop() + (size2 - cm.m)), TLObject.FLAG_30));
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - cm.m), TLObject.FLAG_30));
                        }
                    }
                }
            }
        }
        i3 = i2;
        aVar2 = ((e) ap8Var).actionBar;
        int measuredHeight2 = aVar2.getMeasuredHeight();
        this.g0 = true;
        i4 = 0;
        while (true) {
            zo8VarArr = ap8Var.n;
            if (i4 < zo8VarArr.length) {
            }
            i4++;
        }
        this.g0 = false;
        childCount = getChildCount();
        while (i5 < childCount) {
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        aw5 aw5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        ap8 ap8Var = this.h0;
        zo8[] zo8VarArr = ap8Var.n;
        aw5Var = ((e) ap8Var).parentLayout;
        if (((ActionBarLayout) aw5Var).h() || R()) {
            return false;
        }
        if (motionEvent != null) {
            VelocityTracker velocityTracker = this.f0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.f0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !this.b0 && !this.c0) {
            this.a0 = motionEvent.getPointerId(0);
            this.c0 = true;
            this.d0 = (int) motionEvent.getX();
            this.e0 = (int) motionEvent.getY();
            this.f0.clear();
        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.a0) {
            int x = (int) (motionEvent.getX() - this.d0);
            int abs = Math.abs(((int) motionEvent.getY()) - this.e0);
            if (this.b0 && (!ap8Var.w ? x < 0 : x > 0)) {
                if (!S(motionEvent, x < 0)) {
                    this.c0 = true;
                    this.b0 = false;
                    zo8VarArr[0].setTranslationX(0.0f);
                    zo8VarArr[1].setTranslationX(ap8Var.w ? zo8VarArr[0].getMeasuredWidth() : -zo8VarArr[0].getMeasuredWidth());
                    ap8Var.h.j(0.0f, zo8VarArr[1].e);
                }
            }
            if (!this.c0 || this.b0) {
                if (this.b0) {
                    zo8VarArr[0].setTranslationX(x);
                    if (ap8Var.w) {
                        zo8VarArr[1].setTranslationX(zo8VarArr[0].getMeasuredWidth() + x);
                    } else {
                        zo8VarArr[1].setTranslationX(x - zo8VarArr[0].getMeasuredWidth());
                    }
                    ap8Var.h.j(Math.abs(x) / zo8VarArr[0].getMeasuredWidth(), zo8VarArr[1].e);
                }
            } else if (Math.abs(x) >= cm.c1(true, 0.3f) && Math.abs(x) > abs) {
                S(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f0.computeCurrentVelocity(1000, ap8Var.y);
            if (motionEvent == null || motionEvent.getAction() == 3) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = this.f0.getXVelocity();
                f2 = this.f0.getYVelocity();
                if (!this.b0 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    S(motionEvent, f < 0.0f);
                }
            }
            if (this.b0) {
                float x2 = zo8VarArr[0].getX();
                ap8Var.r = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) zo8VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ap8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = ap8Var.w;
                    AnimatorSet animatorSet = ap8Var.r;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(zo8VarArr[0], (Property<zo8, Float>) property, 0.0f), ObjectAnimator.ofFloat(zo8VarArr[1], (Property<zo8, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(zo8VarArr[0], (Property<zo8, Float>) property, 0.0f), ObjectAnimator.ofFloat(zo8VarArr[1], (Property<zo8, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = zo8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = ap8Var.w;
                    AnimatorSet animatorSet2 = ap8Var.r;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(zo8VarArr[0], (Property<zo8, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(zo8VarArr[1], (Property<zo8, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(zo8VarArr[0], (Property<zo8, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(zo8VarArr[1], (Property<zo8, Float>) property, 0.0f));
                    }
                }
                ap8Var.r.setInterpolator(ap8.H);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (cm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                ap8Var.r.setDuration(Math.max(v18.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                ap8Var.r.addListener(new ra8(this, (byte) 11));
                ap8Var.r.start();
                ap8Var.s = true;
                this.b0 = false;
            } else {
                this.c0 = false;
                aVar = ((e) ap8Var).actionBar;
                aVar.setEnabled(true);
                ap8Var.h.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.f0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f0 = null;
            }
        }
        return this.b0;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g0) {
            return;
        }
        super.requestLayout();
    }
}
