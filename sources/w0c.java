// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class w0c extends a1c {
    public int d;

    @Override // a1c
    public final int a(j1c j1cVar, c1c c1cVar, v0c v0cVar, int i, boolean z) {
        return Math.max(0, this.a - v0cVar.a(c1cVar, i));
    }

    @Override // a1c
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // a1c
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // a1c
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
