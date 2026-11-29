// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wed extends cfd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ cfd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wed(cfd cfdVar, int i, int i2) {
        super((byte) 3);
        this.w = cfdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ecf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // k7d
    public final Object[] r() {
        return this.w.r();
    }

    @Override // k7d
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // k7d
    public final int t() {
        return this.w.s() + this.r + this.s;
    }

    @Override // cfd, java.util.List
    /* renamed from: z */
    public final cfd subList(int i, int i2) {
        ecf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
