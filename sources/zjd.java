// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zjd extends hkd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ hkd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zjd(hkd hkdVar, int i, int i2) {
        super((byte) 2);
        this.w = hkdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        kjf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // zcd
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // zcd
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // zcd
    public final Object[] v() {
        return this.w.v();
    }

    @Override // hkd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final hkd subList(int i, int i2) {
        kjf.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
