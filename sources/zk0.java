// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zk0 extends yb3 {
    public Bitmap a;
    public final /* synthetic */ bl0 b;

    public zk0(bl0 bl0Var) {
        this.b = bl0Var;
    }

    @Override // yb3, a21
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // yb3
    public final void release() {
        this.b.o(this);
    }
}
