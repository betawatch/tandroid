// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class zpd extends fqd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ fqd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zpd(fqd fqdVar, int i, int i2) {
        super((byte) 3);
        this.w = fqdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        pnf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // oid
    public final Object[] r() {
        return this.w.r();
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
    public final int t() {
        return this.w.s() + this.r + this.s;
    }

    @Override // fqd, java.util.List
    /* renamed from: z */
    public final fqd subList(int i, int i2) {
        pnf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
