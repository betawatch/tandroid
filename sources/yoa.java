// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yoa extends FrameLayout implements otb {
    public uoa[] a;
    public s87[] b;
    public int[] c;
    public voa d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (ol.P1()) {
            return (ol.M(490.0f) - (ol.M(2.0f) * (i - 1))) / i;
        }
        return (ol.q.x - (ol.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        uoa uoaVar = this.a[i];
        FrameLayout frameLayout = uoaVar.f;
        di2 di2Var = uoaVar.e;
        if (di2Var.getVisibility() != 0) {
            di2Var.setVisibility(0);
        }
        di2Var.a(z, true);
        AnimatorSet animatorSet = uoaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            uoaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        uoaVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        uoaVar.h.setDuration(200L);
        uoaVar.h.addListener(new qb9(uoaVar, (byte) 16));
        uoaVar.h.start();
    }

    public final void c(int i, int i2, s87 s87Var) {
        s87[] s87VarArr = this.b;
        s87VarArr[i] = s87Var;
        this.c[i] = i2;
        uoa[] uoaVarArr = this.a;
        if (s87Var != null) {
            uoaVarArr[i].setVisibility(0);
            uoaVarArr[i].setMessageObject(s87Var);
        } else {
            uoaVarArr[i].clearAnimation();
            uoaVarArr[i].setVisibility(4);
            s87VarArr[i] = null;
        }
    }

    public voa getDelegate() {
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
        int size = this.r ? (View.MeasureSpec.getSize(i) - (ol.M(2.0f) * (this.e - 1))) / this.e : a(this.e);
        this.h = true;
        for (int i3 = 0; i3 < this.e; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = this.f ? 0 : ol.M(2.0f);
            layoutParams.leftMargin = (ol.M(2.0f) + size) * i3;
            if (i3 != this.e - 1) {
                layoutParams.width = size;
            } else if (ol.P1()) {
                layoutParams.width = ol.M(490.0f) - ((ol.M(2.0f) + size) * (this.e - 1));
            } else {
                layoutParams.width = ol.q.x - ((ol.M(2.0f) + size) * (this.e - 1));
            }
            layoutParams.height = size;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        this.h = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((this.f ? 0 : ol.M(2.0f)) + size, TLObject.FLAG_30));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(voa voaVar) {
        this.d = voaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        uoa[] uoaVarArr = this.a;
        int i2 = 0;
        while (i2 < uoaVarArr.length) {
            uoaVarArr[i2].clearAnimation();
            uoaVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // otb
    public final void updateColors() {
        try {
            this.n.setColor(wtb.w0(null, wtb.Ci, false));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
