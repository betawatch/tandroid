// default package

import android.view.Surface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class zx9 implements fz9 {
    public final ay9 a;
    public final fz9 b;

    public zx9(ay9 ay9Var, fz9 fz9Var) {
        this.a = ay9Var;
        this.b = fz9Var;
    }

    @Override // fz9
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            am.f3(new mw9(this, (byte) 4));
        }
        this.b.a(i, i2);
    }

    @Override // fz9
    public final boolean b() {
        return this.b.b();
    }

    @Override // fz9
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}
