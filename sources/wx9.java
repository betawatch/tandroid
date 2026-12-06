// default package

import android.view.Surface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wx9 implements ty9 {
    public final /* synthetic */ hy9 a;

    public wx9(hy9 hy9Var) {
        this.a = hy9Var;
    }

    @Override // ty9
    public final void a(int i, int i2) {
        ul.e3(new au(this, i / i2, (byte) 4));
    }

    @Override // ty9
    public final boolean b() {
        return true;
    }

    @Override // ty9
    public final Surface getSurface() {
        return this.a.r0;
    }
}
