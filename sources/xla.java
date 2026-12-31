// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xla extends FrameLayout implements tue {
    public ula[] a;
    public z77[] b;
    public int[] c;
    public vla d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (pm.S1()) {
            return (pm.M(490.0f) - (pm.M(2.0f) * (i - 1))) / i;
        }
        return (pm.q.x - (pm.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        ula ulaVar = this.a[i];
        FrameLayout frameLayout = ulaVar.f;
        xg2 xg2Var = ulaVar.e;
        if (xg2Var.getVisibility() != 0) {
            xg2Var.setVisibility(0);
        }
        xg2Var.a(z, true);
        AnimatorSet animatorSet = ulaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            ulaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        ulaVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        ulaVar.h.setDuration(200L);
        ulaVar.h.addListener(new bt8(ulaVar, (byte) 27));
        ulaVar.h.start();
    }

    public final void c(int i, int i2, z77 z77Var) {
        z77[] z77VarArr = this.b;
        z77VarArr[i] = z77Var;
        this.c[i] = i2;
        ula[] ulaVarArr = this.a;
        if (z77Var != null) {
            ulaVarArr[i].setVisibility(0);
            ulaVarArr[i].setMessageObject(z77Var);
        } else {
            ulaVarArr[i].clearAnimation();
            ulaVarArr[i].setVisibility(4);
            z77VarArr[i] = null;
        }
    }

    public vla getDelegate() {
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
        int size = this.r ? (View.MeasureSpec.getSize(i) - (pm.M(2.0f) * (this.e - 1))) / this.e : a(this.e);
        this.h = true;
        for (int i3 = 0; i3 < this.e; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = this.f ? 0 : pm.M(2.0f);
            layoutParams.leftMargin = (pm.M(2.0f) + size) * i3;
            if (i3 != this.e - 1) {
                layoutParams.width = size;
            } else if (pm.S1()) {
                layoutParams.width = pm.M(490.0f) - ((pm.M(2.0f) + size) * (this.e - 1));
            } else {
                layoutParams.width = pm.q.x - ((pm.M(2.0f) + size) * (this.e - 1));
            }
            layoutParams.height = size;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        this.h = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((this.f ? 0 : pm.M(2.0f)) + size, TLObject.FLAG_30));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(vla vlaVar) {
        this.d = vlaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        ula[] ulaVarArr = this.a;
        int i2 = 0;
        while (i2 < ulaVarArr.length) {
            ulaVarArr[i2].clearAnimation();
            ulaVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // tue
    public final void updateColors() {
        try {
            this.n.setColor(ave.v0(null, ave.ui, false));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
