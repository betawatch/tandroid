// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class zoa extends FrameLayout implements ptb {
    public voa[] a;
    public u87[] b;
    public int[] c;
    public woa d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (pl.Q1()) {
            return (pl.M(490.0f) - (pl.M(2.0f) * (i - 1))) / i;
        }
        return (pl.q.x - (pl.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        voa voaVar = this.a[i];
        FrameLayout frameLayout = voaVar.f;
        ei2 ei2Var = voaVar.e;
        if (ei2Var.getVisibility() != 0) {
            ei2Var.setVisibility(0);
        }
        ei2Var.a(z, true);
        AnimatorSet animatorSet = voaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            voaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        voaVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        voaVar.h.setDuration(200L);
        voaVar.h.addListener(new rb9(voaVar, (byte) 16));
        voaVar.h.start();
    }

    public final void c(int i, int i2, u87 u87Var) {
        u87[] u87VarArr = this.b;
        u87VarArr[i] = u87Var;
        this.c[i] = i2;
        voa[] voaVarArr = this.a;
        if (u87Var != null) {
            voaVarArr[i].setVisibility(0);
            voaVarArr[i].setMessageObject(u87Var);
        } else {
            voaVarArr[i].clearAnimation();
            voaVarArr[i].setVisibility(4);
            u87VarArr[i] = null;
        }
    }

    public woa getDelegate() {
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
        int size = this.r ? (View.MeasureSpec.getSize(i) - (pl.M(2.0f) * (this.e - 1))) / this.e : a(this.e);
        this.h = true;
        for (int i3 = 0; i3 < this.e; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = this.f ? 0 : pl.M(2.0f);
            layoutParams.leftMargin = (pl.M(2.0f) + size) * i3;
            if (i3 != this.e - 1) {
                layoutParams.width = size;
            } else if (pl.Q1()) {
                layoutParams.width = pl.M(490.0f) - ((pl.M(2.0f) + size) * (this.e - 1));
            } else {
                layoutParams.width = pl.q.x - ((pl.M(2.0f) + size) * (this.e - 1));
            }
            layoutParams.height = size;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        this.h = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((this.f ? 0 : pl.M(2.0f)) + size, TLObject.FLAG_30));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(woa woaVar) {
        this.d = woaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        voa[] voaVarArr = this.a;
        int i2 = 0;
        while (i2 < voaVarArr.length) {
            voaVarArr[i2].clearAnimation();
            voaVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // ptb
    public final void updateColors() {
        try {
            this.n.setColor(wtb.w0(null, wtb.Ci, false));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
