// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public abstract class vn9 extends FrameLayout {
    public wl0 a;
    public final gf1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;

    public vn9(Context context) {
        super(context);
        gf1 gf1Var = new gf1();
        gf1Var.b = Long.MIN_VALUE;
        gf1Var.a = -1;
        this.b = gf1Var;
    }

    public final void c(wl0 wl0Var) {
        this.b.a(wl0Var, new un9(this, (byte) 0));
    }

    public int d() {
        return 0;
    }

    public void e(int i) {
        int i2;
        int d = e9f.d(this.a);
        int i3 = 0;
        int d2 = (i > 0 || d > 0) ? d() : 0;
        wl0 wl0Var = this.a;
        if (wl0Var == null || !wl0Var.n) {
            i2 = this.e;
        } else {
            i2 = wl0Var.l <= 0 ? 0 : bm.M(((r3 - 1) << 4) + 10);
        }
        wl0 wl0Var2 = this.a;
        if (wl0Var2 == null || !wl0Var2.o) {
            i3 = this.h;
        } else {
            if (wl0Var2.m > 0) {
                i3 = bm.M(((r4 - 1) << 4) + 10);
            }
        }
        int i4 = i + d2;
        int i5 = d + d2;
        int i6 = this.d;
        int i7 = this.f;
        if (ii6.a0) {
            setPadding(i6 + i5, i2, i7 + i4, i3);
        } else {
            setPadding(i6 + i4, i2, i7 + i5, i3);
        }
    }

    public final void f(int i, int i2, int i3, int i4) {
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.h = i4;
        int i5 = this.c;
        if (ii6.a0) {
            setPadding(i, i2, i3 + i5, i4);
        } else {
            setPadding(i + i5, i2, i3, i4);
        }
    }
}
