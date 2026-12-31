// default package

import android.view.Surface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xu9 implements pv9 {
    public final /* synthetic */ ev9 a;

    public xu9(ev9 ev9Var) {
        this.a = ev9Var;
    }

    @Override // pv9
    public final void a(int i, int i2) {
        pm.h3(new tu(this, i / i2, (byte) 5));
    }

    @Override // pv9
    public final boolean b() {
        return true;
    }

    @Override // pv9
    public final Surface getSurface() {
        return this.a.u0;
    }
}
