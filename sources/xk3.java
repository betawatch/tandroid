// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class xk3 extends FrameLayout {
    public static final /* synthetic */ int M = 0;
    public ya9 E;
    public boolean F;
    public oj3 G;
    public jl3 H;
    public boolean I;
    public final yi3 J;
    public final yi3 K;
    public final /* synthetic */ yk3 L;
    public uk3 a;
    public jp b;
    public zi3 c;
    public dj3 d;
    public nx5 e;
    public wk3 f;
    public int h;
    public cj3 n;
    public kz6 r;
    public int s;
    public byte w;
    public rm4 x;
    public xi3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk3(yk3 yk3Var, Context context) {
        super(context);
        this.L = yk3Var;
        this.J = new yi3(this, (byte) 1);
        this.K = new yi3(this, (byte) 2);
    }

    public final boolean a() {
        int i = this.s;
        return i == 0 || i == 7 || i == 8;
    }

    public final void b(boolean z) {
        boolean z2;
        z2 = ((e) this.L).isPaused;
        if (z2) {
            return;
        }
        yi3 yi3Var = this.K;
        if (z) {
            gl.r(yi3Var);
            this.a.setItemAnimator(this.y);
            yi3Var.run();
        } else {
            if (this.I) {
                return;
            }
            this.I = true;
            if (!this.y.k()) {
                this.a.setItemAnimator(null);
            }
            gl.e3(yi3Var, 36L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((FrameLayout.LayoutParams) this.a.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        j15 j15Var;
        xk3 xk3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            yk3 yk3Var = this.L;
            if (yk3Var.j3 && (xk3Var = yk3Var.f0[0]) == this) {
                yk3Var.A0.j(Math.abs(xk3Var.getTranslationX()) / yk3Var.f0[0].getMeasuredWidth(), yk3Var.f0[1].h);
            }
            j15Var = ((e) yk3Var).glassEngine;
            j15Var.g();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        j15 j15Var;
        if (getTranslationY() != f) {
            j15Var = ((e) this.L).glassEngine;
            j15Var.g();
        }
        super.setTranslationY(f);
    }
}
