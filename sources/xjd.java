// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xjd extends yjd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ yjd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xjd(yjd yjdVar, int i, int i2) {
        super((byte) 1);
        this.w = yjdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        fff.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // cfd
    public final int m() {
        return this.w.n() + this.r + this.s;
    }

    @Override // cfd
    public final int n() {
        return this.w.n() + this.r;
    }

    @Override // cfd
    public final Object[] o() {
        return this.w.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // yjd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final yjd subList(int i, int i2) {
        fff.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
