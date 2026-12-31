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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class z48 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ b36 c;
    public final /* synthetic */ g58 d;

    public z48(g58 g58Var, int i, int i2, b36 b36Var) {
        this.d = g58Var;
        this.a = i;
        this.b = i2;
        this.c = b36Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        float f;
        int M;
        c6 c6Var;
        int[] iArr;
        double d;
        View view;
        AnimatorSet animatorSet;
        float f2;
        float f3;
        float f4;
        float f5;
        g58 g58Var = this.d;
        c6 c6Var2 = g58Var.e;
        ArrayList arrayList = g58Var.d0;
        int[] iArr2 = g58Var.l0;
        d79 d79Var = g58Var.Q;
        g58Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (g58Var.T || !g58Var.isAttachedToWindow()) {
            return;
        }
        g58Var.setAlpha(1.0f);
        byte b = 0;
        d79Var.getAnimatedDrawable().J(0, false, false);
        d79Var.getAnimatedDrawable().L(37);
        d79Var.d();
        g58Var.o(true);
        pm.i3(new sr7(this, (byte) 13), 350L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        g58Var.U = animatorSet2;
        ArrayList arrayList2 = new ArrayList();
        Point point = pm.q;
        int i = point.x;
        int i2 = point.y + pm.m;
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
        int childCount = c6Var2.getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = c6Var2.getChildAt(i12);
            childAt.setScaleX(0.7f);
            childAt.setScaleY(0.7f);
            childAt.setAlpha(0.0f);
            c58 c58Var = new c58();
            childAt.getLocationInWindow(iArr2);
            int measuredWidth = i3 - ((childAt.getMeasuredWidth() / 2) + iArr2[0]);
            int measuredHeight = i6 - ((childAt.getMeasuredHeight() / 2) + iArr2[i10]);
            c58Var.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - pm.M(40.0f);
            if (i12 != -1) {
                animatorSet = new AnimatorSet();
                Property property = View.SCALE_X;
                c6Var = c6Var2;
                float[] fArr = new float[i10];
                fArr[0] = 1.0f;
                view = childAt;
                iArr = iArr2;
                animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
                d = max;
                animatorSet.setDuration(140L);
                animatorSet.setInterpolator(new DecelerateInterpolator());
            } else {
                c6Var = c6Var2;
                iArr = iArr2;
                d = max;
                view = childAt;
                animatorSet = null;
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            c58Var.a = animatorSet3;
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
            c58Var.a.addListener(new eu7(animatorSet, (byte) 6));
            c58Var.a.setDuration(i12 == -1 ? 232L : 200L);
            c58Var.a.setInterpolator(new DecelerateInterpolator());
            arrayList.add(c58Var);
            i12++;
            c6Var2 = c6Var;
            iArr2 = iArr;
            max = d;
            i10 = 1;
        }
        final double d2 = max;
        arrayList2.add(ObjectAnimator.ofFloat(g58Var.w, (Property<o2a, Float>) View.ALPHA, 0.0f, 1.0f));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        arrayList2.add(ofFloat2);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: x48
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                g58 g58Var2 = z48.this.d;
                double animatedFraction = d2 * valueAnimator.getAnimatedFraction();
                int i13 = 0;
                while (true) {
                    ArrayList arrayList3 = g58Var2.d0;
                    if (i13 >= arrayList3.size()) {
                        return;
                    }
                    c58 c58Var2 = (c58) arrayList3.get(i13);
                    if (c58Var2.b <= animatedFraction) {
                        c58Var2.a.start();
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
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(g58Var.e0, 1.0f);
        ofFloat3.addUpdateListener(new c76(this, (byte) 14));
        ofFloat3.addListener(new y48(this, b));
        ofFloat3.setDuration(420L);
        ofFloat3.setInterpolator(t43Var);
        arrayList2.add(ofFloat3);
        animatorSet2.playTogether(arrayList2);
        animatorSet2.addListener(new y48(this, (byte) 1));
        animatorSet2.start();
        AnimatorSet animatorSet4 = new AnimatorSet();
        g58Var.V = animatorSet4;
        animatorSet4.setDuration(332L);
        if (pm.S1() || g58Var.getContext().getResources().getConfiguration().orientation != 2) {
            f = i / 2.0f;
            M = pm.M(29.0f);
        } else {
            f = (oia.p == 0 ? i / 2.0f : i) / 2.0f;
            M = pm.M(30.0f);
        }
        animatorSet4.playTogether(ObjectAnimator.ofFloat(d79Var, (Property<d79, Float>) View.TRANSLATION_X, i3 - pm.M(29.0f), f - M), ObjectAnimator.ofFloat(d79Var, (Property<d79, Float>) View.TRANSLATION_Y, i6 - pm.M(29.0f), g58Var.P), ObjectAnimator.ofFloat(d79Var, (Property<d79, Float>) View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(d79Var, (Property<d79, Float>) View.SCALE_Y, 0.5f, 1.0f));
        animatorSet4.setInterpolator(t43.g);
        animatorSet4.start();
    }
}
