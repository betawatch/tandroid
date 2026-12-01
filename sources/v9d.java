// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class v9d extends w9d {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ w9d w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9d(w9d w9dVar, int i, int i2) {
        super((byte) 0);
        this.w = w9dVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        g9f.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // t9d
    public final int i() {
        return this.w.j() + this.r + this.s;
    }

    @Override // t9d
    public final int j() {
        return this.w.j() + this.r;
    }

    @Override // t9d
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // w9d, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final w9d subList(int i, int i2) {
        g9f.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
