// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wla extends FrameLayout implements hqb {
    public tla[] a;
    public y57[] b;
    public int[] c;
    public ula d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (gl.P1()) {
            return (gl.M(490.0f) - (gl.M(2.0f) * (i - 1))) / i;
        }
        return (gl.q.x - (gl.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        tla tlaVar = this.a[i];
        FrameLayout frameLayout = tlaVar.f;
        xg2 xg2Var = tlaVar.e;
        if (xg2Var.getVisibility() != 0) {
            xg2Var.setVisibility(0);
        }
        xg2Var.a(z, true);
        AnimatorSet animatorSet = tlaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            tlaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        tlaVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        tlaVar.h.setDuration(200L);
        tlaVar.h.addListener(new zq9(tlaVar, (byte) 14));
        tlaVar.h.start();
    }

    public final void c(int i, int i2, y57 y57Var) {
        y57[] y57VarArr = this.b;
        y57VarArr[i] = y57Var;
        this.c[i] = i2;
        tla[] tlaVarArr = this.a;
        if (y57Var != null) {
            tlaVarArr[i].setVisibility(0);
            tlaVarArr[i].setMessageObject(y57Var);
        } else {
            tlaVarArr[i].clearAnimation();
            tlaVarArr[i].setVisibility(4);
            y57VarArr[i] = null;
        }
    }

    public ula getDelegate() {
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
        int size = this.r ? (View.MeasureSpec.getSize(i) - (gl.M(2.0f) * (this.e - 1))) / this.e : a(this.e);
        this.h = true;
        for (int i3 = 0; i3 < this.e; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = this.f ? 0 : gl.M(2.0f);
            layoutParams.leftMargin = (gl.M(2.0f) + size) * i3;
            if (i3 != this.e - 1) {
                layoutParams.width = size;
            } else if (gl.P1()) {
                layoutParams.width = gl.M(490.0f) - ((gl.M(2.0f) + size) * (this.e - 1));
            } else {
                layoutParams.width = gl.q.x - ((gl.M(2.0f) + size) * (this.e - 1));
            }
            layoutParams.height = size;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        this.h = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((this.f ? 0 : gl.M(2.0f)) + size, TLObject.FLAG_30));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(ula ulaVar) {
        this.d = ulaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        tla[] tlaVarArr = this.a;
        int i2 = 0;
        while (i2 < tlaVarArr.length) {
            tlaVarArr[i2].clearAnimation();
            tlaVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // hqb
    public final void updateColors() {
        try {
            this.n.setColor(pqb.w0(null, pqb.Ci, false));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
