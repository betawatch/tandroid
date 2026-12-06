// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wl3 extends FrameLayout {
    public static final /* synthetic */ int M = 0;
    public gd9 E;
    public boolean F;
    public nk3 G;
    public im3 H;
    public boolean I;
    public final xj3 J;
    public final xj3 K;
    public final /* synthetic */ xl3 L;
    public tl3 a;
    public cq b;
    public yj3 c;
    public ck3 d;
    public yy5 e;
    public vl3 f;
    public int h;
    public bk3 n;
    public v07 r;
    public int s;
    public byte w;
    public wn4 x;
    public wj3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wl3(xl3 xl3Var, Context context) {
        super(context);
        this.L = xl3Var;
        this.J = new xj3(this, (byte) 1);
        this.K = new xj3(this, (byte) 2);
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
        xj3 xj3Var = this.K;
        if (z) {
            ul.r(xj3Var);
            this.a.setItemAnimator(this.y);
            xj3Var.run();
        } else {
            if (this.I) {
                return;
            }
            this.I = true;
            if (!this.y.k()) {
                this.a.setItemAnimator(null);
            }
            ul.f3(xj3Var, 36L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((FrameLayout.LayoutParams) this.a.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        t25 t25Var;
        wl3 wl3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            xl3 xl3Var = this.L;
            if (xl3Var.j3 && (wl3Var = xl3Var.f0[0]) == this) {
                xl3Var.A0.j(Math.abs(wl3Var.getTranslationX()) / xl3Var.f0[0].getMeasuredWidth(), xl3Var.f0[1].h);
            }
            t25Var = ((e) xl3Var).glassEngine;
            t25Var.g();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        t25 t25Var;
        if (getTranslationY() != f) {
            t25Var = ((e) this.L).glassEngine;
            t25Var.g();
        }
        super.setTranslationY(f);
    }
}
