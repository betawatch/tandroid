// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class w0e extends d1e {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ d1e w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0e(d1e d1eVar, int i, int i2) {
        super((byte) 4);
        this.w = d1eVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ujf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // oid
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // oid
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // oid
    public final Object[] v() {
        return this.w.v();
    }

    @Override // d1e, java.util.List
    /* renamed from: z */
    public final d1e subList(int i, int i2) {
        ujf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
