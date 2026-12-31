// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zn0 implements ka4 {
    public final int a;
    public final ka4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public la4 h;

    public zn0(int i, ka4 ka4Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = ka4Var;
        this.c = interpolator;
        this.d = j;
        this.f = z;
        this.e = z ? 1.0f : 0.0f;
    }

    @Override // ka4
    public final void G0(float f, int i) {
        this.b.G0(f, this.a);
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.Q(this.a, f, -1.0f, null);
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.f == z && z2) {
            return;
        }
        this.f = z;
        float f = z ? 1.0f : 0.0f;
        la4 la4Var = this.h;
        if (z2) {
            if (la4Var == null) {
                la4 la4Var2 = new la4(0, this, this.c, this.d, this.e);
                this.h = la4Var2;
                la4Var = la4Var2;
            }
            la4Var.a(f);
            return;
        }
        if (la4Var != null) {
            la4Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            ka4 ka4Var = this.b;
            if (f2 != f) {
                this.e = f;
                ka4Var.Q(i, f, -1.0f, null);
            }
            ka4Var.G0(f, i);
        }
    }

    public zn0(int i, ka4 ka4Var, t43 t43Var, long j) {
        this(i, ka4Var, t43Var, j, false);
    }

    public zn0(long j, View view, Interpolator interpolator) {
        this(0, new yn0(view), interpolator, j, false);
    }
}
