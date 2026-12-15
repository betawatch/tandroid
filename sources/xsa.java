// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xsa extends FrameLayout implements zxb {
    public usa[] a;
    public db7[] b;
    public int[] c;
    public vsa d;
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
        usa usaVar = this.a[i];
        FrameLayout frameLayout = usaVar.f;
        yi2 yi2Var = usaVar.e;
        if (yi2Var.getVisibility() != 0) {
            yi2Var.setVisibility(0);
        }
        yi2Var.a(z, true);
        AnimatorSet animatorSet = usaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            usaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        usaVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        usaVar.h.setDuration(200L);
        usaVar.h.addListener(new c19(usaVar, (byte) 23));
        usaVar.h.start();
    }

    public final void c(int i, int i2, db7 db7Var) {
        db7[] db7VarArr = this.b;
        db7VarArr[i] = db7Var;
        this.c[i] = i2;
        usa[] usaVarArr = this.a;
        if (db7Var != null) {
            usaVarArr[i].setVisibility(0);
            usaVarArr[i].setMessageObject(db7Var);
        } else {
            usaVarArr[i].clearAnimation();
            usaVarArr[i].setVisibility(4);
            db7VarArr[i] = null;
        }
    }

    public vsa getDelegate() {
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

    public void setDelegate(vsa vsaVar) {
        this.d = vsaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        usa[] usaVarArr = this.a;
        int i2 = 0;
        while (i2 < usaVarArr.length) {
            usaVarArr[i2].clearAnimation();
            usaVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // zxb
    public final void updateColors() {
        try {
            this.n.setColor(gyb.v0(null, gyb.ui, false));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
