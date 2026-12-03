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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class x38 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ pk5 c;
    public final /* synthetic */ e48 d;

    public x38(e48 e48Var, int i, int i2, pk5 pk5Var) {
        this.d = e48Var;
        this.a = i;
        this.b = i2;
        this.c = pk5Var;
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
        e48 e48Var = this.d;
        b6 b6Var2 = e48Var.e;
        ArrayList arrayList = e48Var.a0;
        int[] iArr2 = e48Var.i0;
        o79 o79Var = e48Var.N;
        e48Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (e48Var.Q || !e48Var.isAttachedToWindow()) {
            return;
        }
        e48Var.setAlpha(1.0f);
        byte b = 0;
        o79Var.getAnimatedDrawable().J(0, false, false);
        o79Var.getAnimatedDrawable().L(37);
        o79Var.d();
        e48Var.o(true);
        pl.f3(new pf7(this, (byte) 25), 350L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        e48Var.R = animatorSet2;
        ArrayList arrayList2 = new ArrayList();
        Point point = pl.q;
        int i = point.x;
        int i2 = point.y + pl.m;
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
            a48 a48Var = new a48();
            childAt.getLocationInWindow(iArr2);
            int measuredWidth = i3 - ((childAt.getMeasuredWidth() / 2) + iArr2[0]);
            int measuredHeight = i6 - ((childAt.getMeasuredHeight() / 2) + iArr2[i10]);
            a48Var.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - pl.M(40.0f);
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
            a48Var.a = animatorSet3;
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
            a48Var.a.addListener(new be5((Object) animatorSet, (byte) 26));
            a48Var.a.setDuration(i12 == -1 ? 232L : 200L);
            a48Var.a.setInterpolator(new DecelerateInterpolator());
            arrayList.add(a48Var);
            i12++;
            b6Var2 = b6Var;
            iArr2 = iArr;
            max = d;
            i10 = 1;
        }
        final double d2 = max;
        arrayList2.add(ObjectAnimator.ofFloat(e48Var.w, (Property<fu, Float>) View.ALPHA, 0.0f, 1.0f));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        arrayList2.add(ofFloat2);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: v38
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                e48 e48Var2 = x38.this.d;
                double animatedFraction = d2 * valueAnimator.getAnimatedFraction();
                int i13 = 0;
                while (true) {
                    ArrayList arrayList3 = e48Var2.a0;
                    if (i13 >= arrayList3.size()) {
                        return;
                    }
                    a48 a48Var2 = (a48) arrayList3.get(i13);
                    if (a48Var2.b <= animatedFraction) {
                        a48Var2.a.start();
                        arrayList3.remove(i13);
                        i13--;
                    }
                    i13++;
                }
            }
        });
        k63 k63Var = k63.h;
        animatorSet2.setInterpolator(k63Var);
        animatorSet2.setDuration(500L);
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(e48Var.b0, 1.0f);
        ofFloat3.addUpdateListener(new mt7(this, (byte) 4));
        ofFloat3.addListener(new w38(this, b));
        ofFloat3.setDuration(420L);
        ofFloat3.setInterpolator(k63Var);
        arrayList2.add(ofFloat3);
        animatorSet2.playTogether(arrayList2);
        animatorSet2.addListener(new w38(this, (byte) 1));
        animatorSet2.start();
        AnimatorSet animatorSet4 = new AnimatorSet();
        e48Var.S = animatorSet4;
        animatorSet4.setDuration(332L);
        if (pl.Q1() || e48Var.getContext().getResources().getConfiguration().orientation != 2) {
            f = i / 2.0f;
            M = pl.M(29.0f);
        } else {
            f = (mka.p == 0 ? i / 2.0f : i) / 2.0f;
            M = pl.M(30.0f);
        }
        animatorSet4.playTogether(ObjectAnimator.ofFloat(o79Var, (Property<o79, Float>) View.TRANSLATION_X, i3 - pl.M(29.0f), f - M), ObjectAnimator.ofFloat(o79Var, (Property<o79, Float>) View.TRANSLATION_Y, i6 - pl.M(29.0f), e48Var.M), ObjectAnimator.ofFloat(o79Var, (Property<o79, Float>) View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(o79Var, (Property<o79, Float>) View.SCALE_Y, 0.5f, 1.0f));
        animatorSet4.setInterpolator(k63.g);
        animatorSet4.start();
    }
}
