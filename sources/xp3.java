// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xp3 extends FrameLayout {
    public static final /* synthetic */ int P = 0;
    public um9 H;
    public boolean I;
    public oo3 J;
    public jq3 K;
    public boolean L;
    public final yn3 M;
    public final yn3 N;
    public final /* synthetic */ yp3 O;
    public up3 a;
    public jr b;
    public zn3 c;
    public do3 d;
    public c76 e;
    public wp3 f;
    public int h;
    public co3 n;
    public v87 r;
    public int s;
    public byte w;
    public ht4 x;
    public xn3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp3(yp3 yp3Var, Context context) {
        super(context);
        this.O = yp3Var;
        this.M = new yn3(this, (byte) 1);
        this.N = new yn3(this, (byte) 2);
    }

    public final boolean a() {
        int i = this.s;
        return i == 0 || i == 7 || i == 8;
    }

    public final void b(boolean z) {
        boolean z2;
        z2 = ((e) this.O).isPaused;
        if (z2) {
            return;
        }
        yn3 yn3Var = this.N;
        if (z) {
            an.r(yn3Var);
            this.a.setItemAnimator(this.y);
            yn3Var.run();
        } else {
            if (this.L) {
                return;
            }
            this.L = true;
            if (!this.y.k()) {
                this.a.setItemAnimator(null);
            }
            an.i3(yn3Var, 36L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((FrameLayout.LayoutParams) this.a.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        da5 da5Var;
        xp3 xp3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            yp3 yp3Var = this.O;
            if (yp3Var.m3 && (xp3Var = yp3Var.i0[0]) == this) {
                yp3Var.D0.j(Math.abs(xp3Var.getTranslationX()) / yp3Var.i0[0].getMeasuredWidth(), yp3Var.i0[1].h);
            }
            da5Var = ((e) yp3Var).glassEngine;
            da5Var.g();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        da5 da5Var;
        if (getTranslationY() != f) {
            da5Var = ((e) this.O).glassEngine;
            da5Var.g();
        }
        super.setTranslationY(f);
    }
}
