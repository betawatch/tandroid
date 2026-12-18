// default package

import android.view.Surface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class w6a implements c8a {
    public final x6a a;
    public final c8a b;

    public w6a(x6a x6aVar, c8a c8aVar) {
        this.a = x6aVar;
        this.b = c8aVar;
    }

    @Override // c8a
    public final void a(int i, int i2) {
        if (this.a.Z != i || this.a.a0 != i2) {
            this.a.Z = i;
            this.a.a0 = i2;
            cm.f3(new w0a(this, (byte) 9));
        }
        this.b.a(i, i2);
    }

    @Override // c8a
    public final boolean b() {
        return this.b.b();
    }

    @Override // c8a
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}
