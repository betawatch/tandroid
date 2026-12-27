// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wgf extends ehf {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ ehf w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wgf(ehf ehfVar, int i, int i2) {
        super((byte) 2);
        this.w = ehfVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        bhh.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // v9f
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // v9f
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // v9f
    public final Object[] v() {
        return this.w.v();
    }

    @Override // ehf, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final ehf subList(int i, int i2) {
        bhh.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
