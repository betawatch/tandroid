// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yqa extends FrameLayout implements tie {
    public vqa[] a;
    public xa7[] b;
    public int[] c;
    public wqa d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (nm.S1()) {
            return (nm.M(490.0f) - (nm.M(2.0f) * (i - 1))) / i;
        }
        return (nm.q.x - (nm.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        vqa vqaVar = this.a[i];
        FrameLayout frameLayout = vqaVar.f;
        ji2 ji2Var = vqaVar.e;
        if (ji2Var.getVisibility() != 0) {
            ji2Var.setVisibility(0);
        }
        ji2Var.a(z, true);
        AnimatorSet animatorSet = vqaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            vqaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        vqaVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        vqaVar.h.setDuration(200L);
        vqaVar.h.addListener(new kw8(vqaVar, (byte) 27));
        vqaVar.h.start();
    }

    public final void c(int i, int i2, xa7 xa7Var) {
        xa7[] xa7VarArr = this.b;
        xa7VarArr[i] = xa7Var;
        this.c[i] = i2;
        vqa[] vqaVarArr = this.a;
        if (xa7Var != null) {
            vqaVarArr[i].setVisibility(0);
            vqaVarArr[i].setMessageObject(xa7Var);
        } else {
            vqaVarArr[i].clearAnimation();
            vqaVarArr[i].setVisibility(4);
            xa7VarArr[i] = null;
        }
    }

    public wqa getDelegate() {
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
        int size = this.r ? (View.MeasureSpec.getSize(i) - (nm.M(2.0f) * (this.e - 1))) / this.e : a(this.e);
        this.h = true;
        for (int i3 = 0; i3 < this.e; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = this.f ? 0 : nm.M(2.0f);
            layoutParams.leftMargin = (nm.M(2.0f) + size) * i3;
            if (i3 != this.e - 1) {
                layoutParams.width = size;
            } else if (nm.S1()) {
                layoutParams.width = nm.M(490.0f) - ((nm.M(2.0f) + size) * (this.e - 1));
            } else {
                layoutParams.width = nm.q.x - ((nm.M(2.0f) + size) * (this.e - 1));
            }
            layoutParams.height = size;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        this.h = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((this.f ? 0 : nm.M(2.0f)) + size, TLObject.FLAG_30));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(wqa wqaVar) {
        this.d = wqaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        vqa[] vqaVarArr = this.a;
        int i2 = 0;
        while (i2 < vqaVarArr.length) {
            vqaVarArr[i2].clearAnimation();
            vqaVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // tie
    public final void updateColors() {
        try {
            this.n.setColor(aje.v0(null, aje.ui, false));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
