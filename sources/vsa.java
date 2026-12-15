// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vsa extends FrameLayout implements xxb {
    public ssa[] a;
    public bb7[] b;
    public int[] c;
    public tsa d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (bm.R1()) {
            return (bm.M(490.0f) - (bm.M(2.0f) * (i - 1))) / i;
        }
        return (bm.q.x - (bm.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        ssa ssaVar = this.a[i];
        FrameLayout frameLayout = ssaVar.f;
        yi2 yi2Var = ssaVar.e;
        if (yi2Var.getVisibility() != 0) {
            yi2Var.setVisibility(0);
        }
        yi2Var.a(z, true);
        AnimatorSet animatorSet = ssaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            ssaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        ssaVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        ssaVar.h.setDuration(200L);
        ssaVar.h.addListener(new a19(ssaVar, (byte) 23));
        ssaVar.h.start();
    }

    public final void c(int i, int i2, bb7 bb7Var) {
        bb7[] bb7VarArr = this.b;
        bb7VarArr[i] = bb7Var;
        this.c[i] = i2;
        ssa[] ssaVarArr = this.a;
        if (bb7Var != null) {
            ssaVarArr[i].setVisibility(0);
            ssaVarArr[i].setMessageObject(bb7Var);
        } else {
            ssaVarArr[i].clearAnimation();
            ssaVarArr[i].setVisibility(4);
            bb7VarArr[i] = null;
        }
    }

    public tsa getDelegate() {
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
        int size = this.r ? (View.MeasureSpec.getSize(i) - (bm.M(2.0f) * (this.e - 1))) / this.e : a(this.e);
        this.h = true;
        for (int i3 = 0; i3 < this.e; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = this.f ? 0 : bm.M(2.0f);
            layoutParams.leftMargin = (bm.M(2.0f) + size) * i3;
            if (i3 != this.e - 1) {
                layoutParams.width = size;
            } else if (bm.R1()) {
                layoutParams.width = bm.M(490.0f) - ((bm.M(2.0f) + size) * (this.e - 1));
            } else {
                layoutParams.width = bm.q.x - ((bm.M(2.0f) + size) * (this.e - 1));
            }
            layoutParams.height = size;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        this.h = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((this.f ? 0 : bm.M(2.0f)) + size, TLObject.FLAG_30));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(tsa tsaVar) {
        this.d = tsaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        ssa[] ssaVarArr = this.a;
        int i2 = 0;
        while (i2 < ssaVarArr.length) {
            ssaVarArr[i2].clearAnimation();
            ssaVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // xxb
    public final void updateColors() {
        try {
            this.n.setColor(eyb.v0(null, eyb.ui, false));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
