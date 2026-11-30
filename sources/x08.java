// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class x08 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ sh5 c;
    public final /* synthetic */ e18 d;

    public x08(e18 e18Var, int i, int i2, sh5 sh5Var) {
        this.d = e18Var;
        this.a = i;
        this.b = i2;
        this.c = sh5Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        float f;
        int M;
        b6 b6Var;
        int[] iArr;
        double d;
        View view;
        AnimatorSet animatorSet;
        float f2;
        float f3;
        float f4;
        float f5;
        e18 e18Var = this.d;
        b6 b6Var2 = e18Var.e;
        ArrayList arrayList = e18Var.a0;
        int[] iArr2 = e18Var.i0;
        m49 m49Var = e18Var.N;
        e18Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (e18Var.Q || !e18Var.isAttachedToWindow()) {
            return;
        }
        e18Var.setAlpha(1.0f);
        byte b = 0;
        m49Var.getAnimatedDrawable().I(0, false, false);
        m49Var.getAnimatedDrawable().K(37);
        m49Var.d();
        e18Var.o(true);
        gl.e3(new vi7(this, (byte) 21), 350L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        e18Var.R = animatorSet2;
        ArrayList arrayList2 = new ArrayList();
        Point point = gl.q;
        int i = point.x;
        int i2 = point.y + gl.m;
        int i3 = this.a;
        int i4 = i - i3;
        int i5 = i4 * i4;
        int i6 = this.b;
        int i7 = i2 - i6;
        int i8 = i7 * i7;
        int i9 = i3 * i3;
        int i10 = 1;
        int i11 = i6 * i6;
        double max = Math.max(Math.max(Math.max(Math.sqrt(i8 + i5), Math.sqrt(i8 + i9)), Math.sqrt(i9 + i11)), Math.sqrt(i11 + i5));
        arrayList.clear();
        int childCount = b6Var2.getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = b6Var2.getChildAt(i12);
            childAt.setScaleX(0.7f);
            childAt.setScaleY(0.7f);
            childAt.setAlpha(0.0f);
            a18 a18Var = new a18();
            childAt.getLocationInWindow(iArr2);
            int measuredWidth = i3 - ((childAt.getMeasuredWidth() / 2) + iArr2[0]);
            int measuredHeight = i6 - ((childAt.getMeasuredHeight() / 2) + iArr2[i10]);
            a18Var.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - gl.M(40.0f);
            if (i12 != -1) {
                animatorSet = new AnimatorSet();
                Property property = View.SCALE_X;
                b6Var = b6Var2;
                float[] fArr = new float[i10];
                fArr[0] = 1.0f;
                view = childAt;
                iArr = iArr2;
                animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
                d = max;
                animatorSet.setDuration(140L);
                animatorSet.setInterpolator(new DecelerateInterpolator());
            } else {
                b6Var = b6Var2;
                iArr = iArr2;
                d = max;
                view = childAt;
                animatorSet = null;
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            a18Var.a = animatorSet3;
            Property property2 = View.SCALE_X;
            if (i12 == -1) {
                f2 = 1.0f;
                f3 = 0.9f;
            } else {
                f2 = 1.04f;
                f3 = 0.6f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, f3, f2);
            Property property3 = View.SCALE_Y;
            if (i12 == -1) {
                f4 = 1.0f;
                f5 = 0.9f;
            } else {
                f4 = 1.04f;
                f5 = 0.6f;
            }
            animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(view, (Property<View, Float>) property3, f5, f4), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f));
            a18Var.a.addListener(new yd5((Object) animatorSet, (byte) 24));
            a18Var.a.setDuration(i12 == -1 ? 232L : 200L);
            a18Var.a.setInterpolator(new DecelerateInterpolator());
            arrayList.add(a18Var);
            i12++;
            b6Var2 = b6Var;
            iArr2 = iArr;
            max = d;
            i10 = 1;
        }
        final double d2 = max;
        arrayList2.add(ObjectAnimator.ofFloat(e18Var.w, (Property<st, Float>) View.ALPHA, 0.0f, 1.0f));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        arrayList2.add(ofFloat2);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: v08
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                e18 e18Var2 = x08.this.d;
                double animatedFraction = d2 * valueAnimator.getAnimatedFraction();
                int i13 = 0;
                while (true) {
                    ArrayList arrayList3 = e18Var2.a0;
                    if (i13 >= arrayList3.size()) {
                        return;
                    }
                    a18 a18Var2 = (a18) arrayList3.get(i13);
                    if (a18Var2.b <= animatedFraction) {
                        a18Var2.a.start();
                        arrayList3.remove(i13);
                        i13--;
                    }
                    i13++;
                }
            }
        });
        t43 t43Var = t43.h;
        animatorSet2.setInterpolator(t43Var);
        animatorSet2.setDuration(500L);
        byte b2 = 1;
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(e18Var.b0, 1.0f);
        ofFloat3.addUpdateListener(new i08(this, b2));
        ofFloat3.addListener(new w08(this, b));
        ofFloat3.setDuration(420L);
        ofFloat3.setInterpolator(t43Var);
        arrayList2.add(ofFloat3);
        animatorSet2.playTogether(arrayList2);
        animatorSet2.addListener(new w08(this, b2));
        animatorSet2.start();
        AnimatorSet animatorSet4 = new AnimatorSet();
        e18Var.S = animatorSet4;
        animatorSet4.setDuration(332L);
        if (gl.P1() || e18Var.getContext().getResources().getConfiguration().orientation != 2) {
            f = i / 2.0f;
            M = gl.M(29.0f);
        } else {
            f = (kha.q == 0 ? i / 2.0f : i) / 2.0f;
            M = gl.M(30.0f);
        }
        animatorSet4.playTogether(ObjectAnimator.ofFloat(m49Var, (Property<m49, Float>) View.TRANSLATION_X, i3 - gl.M(29.0f), f - M), ObjectAnimator.ofFloat(m49Var, (Property<m49, Float>) View.TRANSLATION_Y, i6 - gl.M(29.0f), e18Var.M), ObjectAnimator.ofFloat(m49Var, (Property<m49, Float>) View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(m49Var, (Property<m49, Float>) View.SCALE_Y, 0.5f, 1.0f));
        animatorSet4.setInterpolator(t43.g);
        animatorSet4.start();
    }
}
