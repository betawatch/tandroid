// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wee extends cfe {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ cfe w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wee(cfe cfeVar, int i, int i2) {
        super((byte) 5);
        this.w = cfeVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        cdf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // sad
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // sad
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // sad
    public final Object[] x() {
        return this.w.x();
    }

    @Override // cfe, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final cfe subList(int i, int i2) {
        cdf.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
