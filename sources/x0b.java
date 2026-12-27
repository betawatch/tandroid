// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x0b extends FrameLayout implements ypd {
    public u0b[] a;
    public hh7[] b;
    public int[] c;
    public v0b d;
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
        u0b u0bVar = this.a[i];
        FrameLayout frameLayout = u0bVar.f;
        vk2 vk2Var = u0bVar.e;
        if (vk2Var.getVisibility() != 0) {
            vk2Var.setVisibility(0);
        }
        vk2Var.a(z, true);
        AnimatorSet animatorSet = u0bVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            u0bVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        u0bVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        u0bVar.h.setDuration(200L);
        u0bVar.h.addListener(new f49(u0bVar, (byte) 26));
        u0bVar.h.start();
    }

    public final void c(int i, int i2, hh7 hh7Var) {
        hh7[] hh7VarArr = this.b;
        hh7VarArr[i] = hh7Var;
        this.c[i] = i2;
        u0b[] u0bVarArr = this.a;
        if (hh7Var != null) {
            u0bVarArr[i].setVisibility(0);
            u0bVarArr[i].setMessageObject(hh7Var);
        } else {
            u0bVarArr[i].clearAnimation();
            u0bVarArr[i].setVisibility(4);
            hh7VarArr[i] = null;
        }
    }

    public v0b getDelegate() {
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

    public void setDelegate(v0b v0bVar) {
        this.d = v0bVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        u0b[] u0bVarArr = this.a;
        int i2 = 0;
        while (i2 < u0bVarArr.length) {
            u0bVarArr[i2].clearAnimation();
            u0bVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.n.setColor(fqd.v0(null, fqd.ui, false));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
