// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yp3 extends FrameLayout {
    public static final /* synthetic */ int P = 0;
    public tn9 H;
    public boolean I;
    public po3 J;
    public kq3 K;
    public boolean L;
    public final zn3 M;
    public final zn3 N;
    public final /* synthetic */ zp3 O;
    public vp3 a;
    public jr b;
    public ao3 c;
    public eo3 d;
    public e76 e;
    public xp3 f;
    public int h;
    public do3 n;
    public j97 r;
    public int s;
    public byte w;
    public it4 x;
    public yn3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp3(zp3 zp3Var, Context context) {
        super(context);
        this.O = zp3Var;
        this.M = new zn3(this, (byte) 1);
        this.N = new zn3(this, (byte) 2);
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
        zn3 zn3Var = this.N;
        if (z) {
            an.r(zn3Var);
            this.a.setItemAnimator(this.y);
            zn3Var.run();
        } else {
            if (this.L) {
                return;
            }
            this.L = true;
            if (!this.y.k()) {
                this.a.setItemAnimator(null);
            }
            an.i3(zn3Var, 36L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((FrameLayout.LayoutParams) this.a.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        ea5 ea5Var;
        yp3 yp3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            zp3 zp3Var = this.O;
            if (zp3Var.m3 && (yp3Var = zp3Var.i0[0]) == this) {
                zp3Var.D0.j(Math.abs(yp3Var.getTranslationX()) / zp3Var.i0[0].getMeasuredWidth(), zp3Var.i0[1].h);
            }
            ea5Var = ((e) zp3Var).glassEngine;
            ea5Var.g();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        ea5 ea5Var;
        if (getTranslationY() != f) {
            ea5Var = ((e) this.O).glassEngine;
            ea5Var.g();
        }
        super.setTranslationY(f);
    }
}
