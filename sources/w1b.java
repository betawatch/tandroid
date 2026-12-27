// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w1b extends FrameLayout implements hrd {
    public t1b[] a;
    public vh7[] b;
    public int[] c;
    public u1b d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (an.S1()) {
            return (an.M(490.0f) - (an.M(2.0f) * (i - 1))) / i;
        }
        return (an.q.x - (an.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        t1b t1bVar = this.a[i];
        FrameLayout frameLayout = t1bVar.f;
        wk2 wk2Var = t1bVar.e;
        if (wk2Var.getVisibility() != 0) {
            wk2Var.setVisibility(0);
        }
        wk2Var.a(z, true);
        AnimatorSet animatorSet = t1bVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            t1bVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        t1bVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        t1bVar.h.setDuration(200L);
        t1bVar.h.addListener(new e59(t1bVar, (byte) 26));
        t1bVar.h.start();
    }

    public final void c(int i, int i2, vh7 vh7Var) {
        vh7[] vh7VarArr = this.b;
        vh7VarArr[i] = vh7Var;
        this.c[i] = i2;
        t1b[] t1bVarArr = this.a;
        if (vh7Var != null) {
            t1bVarArr[i].setVisibility(0);
            t1bVarArr[i].setMessageObject(vh7Var);
        } else {
            t1bVarArr[i].clearAnimation();
            t1bVarArr[i].setVisibility(4);
            vh7VarArr[i] = null;
        }
    }

    public u1b getDelegate() {
        return this.d;
    }

    @Override // android.view.View
    public final void invalidate() {
        for (int i = 0; i < 6; i++) {
            this.a[i].invalidate();
        }
        super.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View[] viewArr = this.a;
        int size = this.r ? (View.MeasureSpec.getSize(i) - (an.M(2.0f) * (this.e - 1))) / this.e : a(this.e);
        this.h = true;
        for (int i3 = 0; i3 < this.e; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = this.f ? 0 : an.M(2.0f);
            layoutParams.leftMargin = (an.M(2.0f) + size) * i3;
            if (i3 != this.e - 1) {
                layoutParams.width = size;
            } else if (an.S1()) {
                layoutParams.width = an.M(490.0f) - ((an.M(2.0f) + size) * (this.e - 1));
            } else {
                layoutParams.width = an.q.x - ((an.M(2.0f) + size) * (this.e - 1));
            }
            layoutParams.height = size;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        this.h = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((this.f ? 0 : an.M(2.0f)) + size, TLObject.FLAG_30));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(u1b u1bVar) {
        this.d = u1bVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        t1b[] t1bVarArr = this.a;
        int i2 = 0;
        while (i2 < t1bVarArr.length) {
            t1bVarArr[i2].clearAnimation();
            t1bVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // hrd
    public final void updateColors() {
        try {
            this.n.setColor(ord.v0(null, ord.ui, false));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
