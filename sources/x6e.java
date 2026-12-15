// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class x6e extends e7e {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ e7e e;

    public x6e(e7e e7eVar, int i, int i2) {
        this.e = e7eVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        hhf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // r6e
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // r6e
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // r6e
    public final Object[] l() {
        return this.e.l();
    }

    @Override // e7e, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final e7e subList(int i, int i2) {
        hhf.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
