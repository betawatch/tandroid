// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class x2c extends b3c {
    public int d;

    @Override // b3c
    public final int a(k3c k3cVar, d3c d3cVar, w2c w2cVar, int i, boolean z) {
        return Math.max(0, this.a - w2cVar.a(d3cVar, i));
    }

    @Override // b3c
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // b3c
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // b3c
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
