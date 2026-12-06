// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zjd extends fkd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ fkd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zjd(fkd fkdVar, int i, int i2) {
        super((byte) 3);
        this.w = fkdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        phf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // ncd
    public final Object[] r() {
        return this.w.r();
    }

    @Override // ncd
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // ncd
    public final int t() {
        return this.w.s() + this.r + this.s;
    }

    @Override // fkd, java.util.List
    /* renamed from: z */
    public final fkd subList(int i, int i2) {
        phf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
