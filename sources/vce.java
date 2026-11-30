// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vce extends bde {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ bde w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vce(bde bdeVar, int i, int i2) {
        super((byte) 5);
        this.w = bdeVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        yaf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // q8d
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // q8d
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // q8d
    public final Object[] x() {
        return this.w.x();
    }

    @Override // bde, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final bde subList(int i, int i2) {
        yaf.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
