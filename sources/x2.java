// default package

import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class x2 extends y2 implements RandomAccess {
    public final y2 a;
    public final int b;
    public final int c;

    public x2(y2 y2Var, int i, int i2) {
        this.a = y2Var;
        this.b = i;
        fee.a(i, i2, y2Var.c());
        this.c = i2 - i;
    }

    @Override // y2
    public final int c() {
        return this.c;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.c;
        if (i < 0 || i >= i2) {
            hv3.e(y50.h(i, i2, "index: ", ", size: "));
            return null;
        }
        return this.a.get(this.b + i);
    }

    @Override // y2, java.util.List
    public final List subList(int i, int i2) {
        fee.a(i, i2, this.c);
        int i3 = this.b;
        return new x2(this.a, i + i3, i3 + i2);
    }
}
