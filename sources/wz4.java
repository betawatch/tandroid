// default package

import android.graphics.Color;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wz4 implements um0 {
    public float a = 1.0f;
    public Object b;

    public wz4(hn0 hn0Var) {
        this.b = hn0Var;
    }

    @Override // um0
    public final int C0() {
        hn0 hn0Var = (hn0) this.b;
        return hn0Var.a(hn0Var.d);
    }

    @Override // um0
    public final float D0() {
        return ((hn0) this.b).r;
    }

    @Override // um0
    public final float H0() {
        return ((hn0) this.b).n;
    }

    @Override // um0
    public final int a0() {
        hn0 hn0Var = (hn0) this.b;
        return hn0Var.a(hn0Var.c);
    }

    @Override // um0
    public final float c1() {
        return 0.0f;
    }

    @Override // um0
    public final int f1() {
        return 0;
    }

    @Override // um0
    public final int j() {
        hn0 hn0Var = (hn0) this.b;
        return hn0Var.a(hn0Var.e);
    }

    @Override // um0
    public final int o1() {
        hn0 hn0Var = (hn0) this.b;
        int a = hn0Var.a(hn0Var.b);
        if (this.a >= 1.0f) {
            return a;
        }
        return en2.p(a, Math.round(Math.max(0.0f, this.a) * Color.alpha(a)));
    }

    @Override // um0
    public final int y0() {
        return 0;
    }
}
